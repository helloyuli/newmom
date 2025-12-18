package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.add.ModelPackageInfoCopyDto;
import com.cnatii.mom.product.service.ModelPackageInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author hcy
 */
@RestController
@RequestMapping("/remote/productModelPackageInfo")
public class ModelPackageInfoRemote {

    @Resource
    private ModelPackageInfoService modelPackageInfoService;


    @PostMapping("/copyModelPackageInfo")
    boolean copyModelPackageInfo(@RequestBody ModelPackageInfoCopyDto packageInfoCopyDto) {
        modelPackageInfoService.copyModelPackageInfo(packageInfoCopyDto.getSourceModelId(), packageInfoCopyDto.getTargetModelId());
        return true;
    }
}
