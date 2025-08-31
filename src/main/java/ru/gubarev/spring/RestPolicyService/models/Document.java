package ru.gubarev.spring.RestPolicyService.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Document {

    private String fileName;
    private String fileData;


    public Document() {}

    public Document(String fileName, String fileData) {
        this.fileName = fileName;
        this.fileData = fileData;
    }
}
