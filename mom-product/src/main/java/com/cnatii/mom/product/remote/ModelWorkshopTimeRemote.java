package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopTimeBiz;
import com.cnatii.mom.product.entity.ModelWorkshopTime;
import com.cnatii.mom.product.mapper.ModelWorkshopTimeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhuangwj
 */
@RestController
@RequestMapping("/remote/productModelWorkshopTime")
public class ModelWorkshopTimeRemote {

    private final ModelWorkshopTimeBiz modelWorkshopTimeBiz;

    @Autowired
    public ModelWorkshopTimeRemote(ModelWorkshopTimeBiz modelWorkshopTimeBiz) {
        this.modelWorkshopTimeBiz = modelWorkshopTimeBiz;
    }


    /**
     * 按照调剂查询裁片流向
     * @param queryDto 查询条件
     * @return 返回列表
     */
    @PostMapping(value = "/queryList")
    public List<ModelWorkshopTimeViewDto> queryList(@RequestBody ModelWorkshopTimeQueryDto queryDto) {
        List<ModelWorkshopTime> modelWorkshopCourses = modelWorkshopTimeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            return null;
        }

        return ModelWorkshopTimeMapper.INSTANCE.entityList2ViewDtoList(modelWorkshopCourses);
    }

}
