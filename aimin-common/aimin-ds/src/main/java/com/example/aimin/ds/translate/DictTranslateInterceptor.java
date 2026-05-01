package com.example.aimin.ds.translate;

import com.example.aimin.ds.annotation.DictTranslate;
import com.example.aimin.ds.service.DictService;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.executor.resultset.ResultSetHandler;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.springframework.context.annotation.Lazy;

import java.lang.reflect.Field;
import java.sql.Statement;
import java.util.List;

@Intercepts(@Signature(
        type = ResultSetHandler.class,
        method = "handleResultSets",
        args = {Statement.class}
                          ))
@RequiredArgsConstructor(onConstructor_ = @__(@Lazy))
public class DictTranslateInterceptor implements Interceptor {

    private final DictService dictService;

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
//        1.查询出数据
//        2.遍历字段,是否有@DictTranslate注解
//        3.如果有,获取注解的valueTo key
//        4.dict表中查询出valueTo的值

//        查询出来的数据
        Object result = invocation.proceed();  //动态代理
        if (result instanceof List){
            for (Object object: (List<?>)result){
                Class<?> clazz = object.getClass();
                Field[] fields = clazz.getDeclaredFields();
                for (Field field : fields) {
//                    判断属性是否带有@DictTranslate注解
                    if (field.isAnnotationPresent(DictTranslate.class)) {
                        DictTranslate annotation = field.getAnnotation(DictTranslate.class);
                        String TargetField= annotation.valueTo();
                        field.setAccessible(true);
                        Object value = field.get(object);
                        Field declardedField = clazz.getDeclaredField(TargetField);
                        String dictName = dictService.getById((int) value).getDictName();
                        declardedField.setAccessible(true);
                        declardedField.set(object,dictName);
                    }
                }
            }
        }

        return result;
    }
}
