package com.imcloud.imfile.controller;

import com.imcloud.imcommon.result.Result;
import com.imcloud.imfile.entity.FileInfo;
import com.imcloud.imfile.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public Result<FileInfo> upload(@RequestParam("file") MultipartFile file) throws IOException {
        return Result.success(fileService.uploadFile(file));
    }
}
