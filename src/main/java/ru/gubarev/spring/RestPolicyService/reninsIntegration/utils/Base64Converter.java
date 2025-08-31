package ru.gubarev.spring.RestPolicyService.reninsIntegration.utils;

import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;


@Component
public class Base64Converter {


    public void getBase64Pdf(String data, String path, String name) throws IOException {

        FileOutputStream fos = new FileOutputStream(path + name + ".pdf");
        byte[] pdfBytes = Base64.getDecoder().decode(data);
        fos.write(pdfBytes);
        System.out.println("File written to disk");


    }
}
