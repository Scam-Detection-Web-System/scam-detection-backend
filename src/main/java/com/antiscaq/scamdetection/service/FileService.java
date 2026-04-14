package com.antiscaq.scamdetection.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {
    String uploadFile(MultipartFile file) throws IOException;
    String uploadImageChatbot(MultipartFile file) throws IOException;

}
