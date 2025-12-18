package com.cnatii.mom.resource.remote;

import com.cnatii.mom.resource.domain.vo.SysOssVo;
import com.cnatii.mom.resource.service.ISysOssService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/oss")
public class SysOssRemote {

    private final ISysOssService ossService;


    @PostMapping("/upload")
    public String remoteUploadFile(@RequestParam String fileName, @RequestParam String contentType,  @RequestBody byte[] bytes) {
        SysOssVo vo = ossService.upload(bytes, fileName, contentType);
        return vo.getUrl();
    }

    @PostMapping(value = "/upload/file")
    public String remoteUploadFile(@RequestParam("file") MultipartFile file) {
    //    int a = params.size();
        SysOssVo vo = ossService.upload(file);
        return vo.getUrl();
    }

    @PostMapping("/upload/fileName")
    public String remoteUploadFile(@RequestParam String fileName,@RequestParam String suffix, @RequestParam String contentType,  @RequestBody byte[] bytes) {
        SysOssVo vo = ossService.upload(bytes, fileName,suffix, contentType);
        return vo.getUrl();
    }

}
