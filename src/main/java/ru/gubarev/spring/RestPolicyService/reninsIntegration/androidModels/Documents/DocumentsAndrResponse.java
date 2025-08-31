package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents;


import lombok.Getter;
import lombok.Setter;
import ru.gubarev.spring.RestPolicyService.models.Document;

@Getter
@Setter
public class DocumentsAndrResponse {

   private String fileName;
   private String fileData;


    public DocumentsAndrResponse() {
    }

    public DocumentsAndrResponse(String fileName, String fileData) {
        this.fileName = fileName;
        this.fileData = fileData;
    }
}
