package com.example.aimin.ai.service.impl;


import com.example.aimin.ai.config.oss.OssProperties;
import com.example.aimin.ai.service.FileUploadService;
import com.example.aimin.base.response.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.DocumentReader;
import org.springframework.ai.model.transformer.KeywordMetadataEnricher;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.milvus.MilvusVectorStore;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import cn.hutool.core.util.StrUtil;

import com.aliyun.oss.*;
import com.aliyun.oss.model.*;
import com.aliyun.oss.common.auth.*;
import com.aliyun.oss.common.comm.SignVersion;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {

    private final OssProperties ossProperties;
    private final MilvusVectorStore vectorStore;
    private final DeepSeekChatModel chatModel;

    @Override
    public void upload(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException("不能上传空文件");
        }
        String fileExtension = getFileExtension(file.getOriginalFilename());
        if (!isValidFileType(fileExtension)) {
            throw new BusinessException("仅支持pdf/word/txt");
        }
        try(InputStream ossInputStream = file.getInputStream()){

            boolean success=upload("rag",ossInputStream);
            if(!success){
                throw new BusinessException("文件上传失败");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


//        重新获取新的输入流用于文档处理
        try {
            InputStream docInputStream = file.getInputStream();
//        2. 读取文件内容并保存到向量存储
            List<Document> splitDocuments = readAndSplitDocument(docInputStream, fileExtension);

            if (splitDocuments.isEmpty()) {
                throw new BusinessException("文件内容解析失败");
            }

            // 生成关键字元数据
            KeywordMetadataEnricher enricher = new KeywordMetadataEnricher(chatModel, 2);
            List<Document> apply = enricher.apply(splitDocuments);
//         3. 保存到向量存储
            vectorStore.add(apply);

            log.info("文件已上传并保存到向量存储中,文件名: {},切分文档数: {}",
                    file.getOriginalFilename(),splitDocuments.size());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

//    分割文档内容
    public List<Document> readAndSplitDocument(InputStream inputStream, String fileType) throws IOException {
        // 将InputStream转换为可重复读取的字节数组
        byte[] fileBytes = inputStream.readAllBytes();
        List<Document> docs = getDocuments(fileType, fileBytes);

        if (docs.stream().allMatch(doc -> doc.getText().isBlank())) {
            throw new BusinessException("文档内容解析失败或为空");
        }

        // 3. 优化文本分割参数（增加元数据）
        return new TokenTextSplitter(
                300,    // 块大小：适合大多数embedding模型
                50,     // 重叠长度：保持上下文连贯性
                10,      // 最小块数：保证基本分割
                1000,    // 最大块数：防止内存溢出
                true     // 启用递归分割
        )
                .split(docs).stream()
//                增加对文档的描述
                .peek(doc -> doc.getMetadata().put("file_type", fileType))
                .toList();
    }

//    读取文档内容
    public List<Document> getDocuments(String fileType, byte[] fileBytes) {
        Resource resource = new InputStreamResource(new ByteArrayInputStream(fileBytes));

        // 1. 修正文档读取器初始化逻辑
        DocumentReader reader = switch (fileType.toLowerCase()) {
            case "pdf" -> new PagePdfDocumentReader(resource);
            case "doc", "docx" -> new TikaDocumentReader(resource);
            case "txt" -> new TextReader(resource);
            default -> throw new BusinessException("不支持的文档类型: " + fileType);
        };

        return reader.read();
    }

    //    简易版获取文件类型
    private String getFileExtension(String fileName) {
         if (fileName == null ||fileName.lastIndexOf(".") == -1) {
             return "";
         }
         return fileName.substring(fileName.lastIndexOf(".")+1);
    }

   private boolean isValidFileType(String fileType){
        if (fileType == null || fileType.isEmpty()) {
            return false;
        }

        String type=fileType.toLowerCase();
        return type.equals("pdf") || type.equals("doc") ||type.equals("docx") || type.equals("txt");
   }



    public boolean upload(String path, InputStream fileStream){
        OSS ossClient = createOssClient();
        boolean result = false;
        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(ossProperties.getBucketName(), path, fileStream);
            PutObjectResult putObjectResult = ossClient.putObject(putObjectRequest);

            if (StrUtil.isNotBlank(putObjectResult.getRequestId())) {
                result = true;
                log.info("文件上传成功，路径: {}, 请求ID: {}", path, putObjectResult.getRequestId());
            }
        } catch (OSSException oe) {
            log.error("OSS服务异常: ErrorMessage: {}, ErrorCode: {}, RequestId: {}, HostId: {}",
                    oe.getErrorMessage(), oe.getErrorCode(), oe.getRequestId(), oe.getHostId());
        } finally {
            ossClient.shutdown();
        }
        return result;
    }

    private OSS createOssClient() {
        System.out.println(ossProperties.getAccessKeyId());
        System.out.println(ossProperties.getSecretAccessKey());

        CredentialsProvider credentialsProvider = new DefaultCredentialProvider(ossProperties.getAccessKeyId(),
                ossProperties.getSecretAccessKey());

        // 创建 OSSClient 实例
        ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
        // 显式声明使用 V4 签名算法
        clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
        return OSSClientBuilder.create()
                .endpoint(ossProperties.getEndpoint())
                .credentialsProvider(credentialsProvider)
                .region(ossProperties.getRegion())
                .build();
    }
}
