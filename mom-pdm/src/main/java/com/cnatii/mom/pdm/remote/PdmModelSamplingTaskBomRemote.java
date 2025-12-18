package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBomBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskEmbroideryBiz;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


/**
 * 类名称：款式打样任务表
 * <p>
 * 描述：pdm模型采样任务远程
 * 创建人: lifuhao
 * 创建时间: 2024/09/23 10:48:04
 */
@RestController
@RequestMapping("/remote/pdm_model_sampling_task_bom")
@AllArgsConstructor
public class PdmModelSamplingTaskBomRemote {
    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;

    @Resource
    private ModelPrintEmbroideryBiz modelPrintEmbroideryBiz;

    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ModelSamplingTaskBomService modelSamplingTaskBomService;


    /**
     * 同步任务BOM
     * 1、新增款式有可能没有bom需要这里同步过来
     *
     * @param modifyDto
     * @return Boolean
     */
    @PostMapping("/syncTaskBom")
    public Boolean syncTaskBom(@RequestBody ModelSamplingTaskBomModifyDto modifyDto) {

       return modelSamplingTaskBomService.syncTaskBom(modifyDto);

    }
}
