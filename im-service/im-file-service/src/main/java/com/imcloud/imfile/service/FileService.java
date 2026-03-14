package com.imcloud.imfile.service;

import com.imcloud.imfile.entity.FileInfo;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.errors.MinioException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Service
public class FileService {

    @Value("${minio.endpoint:http://localhost:9000}")
    private String endpoint;
    @Value("${minio.accessKey:minioadmin}")
    private String accessKey;
    @Value("${minio.secretKey:minioadmin}")
    private String secretKey;
    @Value("${minio.bucketName:im-files}")
    private String bucketName;

    private MinioClient getMinioClient() {
        return MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey)
                .build();
    }

    public FileInfo uploadFile(MultipartFile file) throws IOException {
        try {
            MinioClient minioClient = getMinioClient();
            
            // 创建bucket（如果不存在）
            boolean exists = minioClient.bucketExists(
                BucketExistsArgs.builder().bucket(bucketName).build());
            if (!exists) {
                minioClient.makeBucket(
                    MakeBucketArgs.builder().bucket(bucketName).build());
            }
            
            // 生成文件名
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String objectName = UUID.randomUUID().toString() + extension;
            
            // 上传文件
            minioClient.putObject(
                PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build()
            );
            
            // 构建访问URL
            String fileUrl = endpoint + "/" + bucketName + "/" + objectName;
            
            FileInfo fileInfo = new FileInfo();
            fileInfo.setFileName(originalFilename);
            fileInfo.setFileUrl(fileUrl);
            fileInfo.setFileSize(file.getSize());
            fileInfo.setContentType(file.getContentType());
            
            log.info("File uploaded to MinIO: {}", fileUrl);
            return fileInfo;
            
        } catch (MinioException e) {
            log.error("MinIO upload failed", e);
            throw new IOException("File upload failed: " + e.getMessage());
        }
    }

    public void deleteFile(String objectName) {
        try {
            MinioClient minioClient = getMinioClient();
            minioClient.removeObject(
                io.minio.RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .build()
            );
            log.info("File deleted from MinIO: {}", objectName);
        } catch (Exception e) {
            log.error("MinIO delete failed", e);
            throw new RuntimeException("File delete failed");
        }
    }
}
