package com.cnatii.mom.product.listener;

import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.constant.Constants;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.product.service.CropPlanService;
import com.cnatii.mom.product.vo.query.CropPlanInfoDto;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;
import org.redisson.api.listener.MessageListener;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName CropPlanMessageListener
 * @Description 裁剪计划订阅
 * @Author fyname
 * @Date 2023-11-12 15:28
 * @Version 1.0
 */
@Slf4j
@Configuration
public class CropPlanMessageListener {

    @Resource
    private RedissonClient redissonClient;

    @Resource
    private CropPlanService cropPlanService;

    @PostConstruct
    public void initListener(){

        String tp =  GlobalConstants.GLOBAL_REDIS_KEY+Constants.TOPIC_CROP_PLAN;
        RTopic rTopic = redissonClient.getTopic(tp);
        rTopic.addListenerAsync(CropPlanInfoDto.class, new MessageListener<CropPlanInfoDto>() {
            @Override
            public void onMessage(CharSequence channel, CropPlanInfoDto cropPlanInfoDto) {
                if (UpdateStatus.ADD.getValue().equals(cropPlanInfoDto.getUpdateStatus().getValue())) {

                    log.info("监听新增下发裁剪计划开始");
                    log.info("下发新增数据:{}", JSONUtil.toJsonStr(cropPlanInfoDto));
                    ProductCropPlanAddDto productCropPlanAddDto = ProductCropPlanAddDto.builder().tenantId(cropPlanInfoDto.getTenantId()).creator(cropPlanInfoDto.getCreator()).createName(cropPlanInfoDto.getCreateName()).createTime(cropPlanInfoDto.getCreateTime()).modelId(cropPlanInfoDto.getModelId()).instructFormId(cropPlanInfoDto.getInstructFormId()).build();
                    log.info("调用新增裁剪入参:{}",JSONUtil.toJsonStr(productCropPlanAddDto));
                    boolean fs = cropPlanService.createEmptyCropPlan(productCropPlanAddDto);
                    if (!fs) {
                        throw new ServiceException("生成裁剪计划失败");
                    }
                    log.info("监听新增下发裁剪计划完成");
                }

                if (UpdateStatus.UPDATE.getValue().equals(cropPlanInfoDto.getUpdateStatus().getValue())) {
                    log.info("监听修改下发裁剪计划开始");
                    log.info("下发修改数据:{}", JSONUtil.toJsonStr(cropPlanInfoDto));
                    ProductCropPlanModifyDto productCropPlanModifyDto =ProductCropPlanModifyDto.builder().updater(cropPlanInfoDto.getUpdater()).updateName(cropPlanInfoDto.getUpdateName()).updateTime(cropPlanInfoDto.getUpdateTime()).modelId(cropPlanInfoDto.getModelId()).instructFormId(cropPlanInfoDto.getInstructFormId()).build();
                    log.info("调用修改裁剪入参:{}",JSONUtil.toJsonStr(productCropPlanModifyDto));
                    boolean fs =cropPlanService.updateAutoCropPlan(productCropPlanModifyDto);
                    if (!fs) {
                        throw new ServiceException("生成裁剪计划失败");
                    }
                    log.info("监听修改下发裁剪计划完成");
                }
            }
        });
    }
}
