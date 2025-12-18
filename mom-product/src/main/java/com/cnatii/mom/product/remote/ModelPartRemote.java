package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.mapper.ModelPartMapper;
import com.cnatii.mom.product.service.ModelPartService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName ModelPartRemote
 * @Description TODO
 * @Author fyname
 * @Date 2023-10-15 11:19
 * @Version 1.0
 */

@RestController
@RequestMapping("/remote/product_model_part")
public class ModelPartRemote {

    @Resource
    private ModelPartBiz modelPartBiz;

    @Resource
    private ModelPartService service;

    /**
     * 查询所有款式部位信息
     * @return
     */
    @GetMapping(value = "/queryALL")
    List<ModelPartViewDto> queryALL(){
        List<ModelPart> modelPartList =  modelPartBiz.list();

        return ModelPartMapper.INSTANCE.entityList2ViewDtoList(modelPartList);
    }

    @PostMapping(value = "/queryList")
    List<ModelPartViewDto> queryList(@RequestBody ModelPartQueryDto queryDto){
        List<ModelPart> modelPartList =  modelPartBiz.queryList(queryDto);

        return ModelPartMapper.INSTANCE.entityList2ViewDtoList(modelPartList);
    }

    /**
     *  查询打印状态的裁片数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    @PostMapping(value = "/queryPrintStatusPart")
    List<String> queryPrintStatusPart(@RequestBody ModelPartQueryDto queryDto){
        return service.queryPrintStatusPart(queryDto);
    }
}
