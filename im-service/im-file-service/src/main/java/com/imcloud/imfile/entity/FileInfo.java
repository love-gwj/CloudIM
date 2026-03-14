package com.imcloud.imfile.entity;

import lombok.Data;

@Data
public class FileInfo {
    private String fileName;
    private String fileUrl;
    private Long fileSize;
    private String contentType;
}
