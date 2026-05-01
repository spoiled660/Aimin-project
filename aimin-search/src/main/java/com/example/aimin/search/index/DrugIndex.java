package com.example.aimin.search.index;

import lombok.Data;
import org.springframework.data.elasticsearch.annotations.Document;

import java.io.Serializable;

@Data
@Document(indexName = "drug_index")
public class DrugIndex implements Serializable {

}
