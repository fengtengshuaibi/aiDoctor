package com.ft.aidoctor;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;
import java.util.List;

@SpringBootTest
public class RAGTest {
    @Test
    public void testReadDocument() {
//使用FileSystemDocumentLoader读取指定目录下的知识库文档
//并使用默认的文档解析器TextDocumentParser对文档进行解析
        Document document = FileSystemDocumentLoader.loadDocument("D:/RAG知识库/测试.txt");
        System.out.println(document.text());
    }

    @Test
    public void testReadDocument2() {
        // 从一个目录中加载所有文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\RAG知识库\\北京协和医院", new
                ApacheTikaDocumentParser());
        for (Document document : documents) {
            System.out.println(document.text());
        }
    }
    @Test
    public void testReadPdf(){
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.pdf");
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\RAG知识库\\北京协和医院", pathMatcher);
        for (Document document : documents) {
            System.out.println(document.text());
        }
    }

}
