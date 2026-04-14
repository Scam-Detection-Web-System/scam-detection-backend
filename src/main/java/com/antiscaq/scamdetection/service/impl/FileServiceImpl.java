package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.service.FileService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class FileServiceImpl implements FileService {
    S3Client s3Client;

    @NonFinal
    @Value("${aws.bucket.name}")
    String bucketName;

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new AppException(ErrorCode.FILE_REQUIRED);
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new AppException(ErrorCode.FILE_TOO_LARGE);
        }

        String contentType = file.getContentType();
        if (contentType == null || (!contentType.equals("image/jpeg") && !contentType.equals("image/png") &&
                        !contentType.equals("image/webp") && !contentType.equals("image/jpg"))) {
            throw new AppException(ErrorCode.INVALID_FILE_TYPE);
        }
    }

    @Override
    public String uploadFile(MultipartFile file) {
        validateFile(file);
        try {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            s3Client.putObject(PutObjectRequest.builder()
                            .bucket(bucketName)
                            .key(fileName)
                            .contentType(file.getContentType())
                            .build(),
                    RequestBody.fromBytes(file.getBytes()));
            return "https://" + bucketName + ".s3.amazonaws.com/" + fileName;
        } catch (Exception e){
            log.error(e.getMessage());
            throw new AppException(ErrorCode.UPLOAD_FAILED);
        }
    }

    @Override
    public String uploadImageChatbot(MultipartFile file) throws IOException {
        validateFile(file);
        try {
            String fileName = "chatbot-image/" + UUID.randomUUID() + "_" + file.getOriginalFilename();

            s3Client.putObject(PutObjectRequest.builder()
                            .bucket(bucketName)
                            .key(fileName)
                            .contentType(file.getContentType())
                            .build(),
                    RequestBody.fromBytes(file.getBytes()));
            return fileName;
        } catch (Exception e){
            log.error(e.getMessage());
            throw new AppException(ErrorCode.UPLOAD_FAILED);
        }
    }
}
