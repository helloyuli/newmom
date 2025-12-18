package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.biz.ModelWorkSchemeBiz;
import com.cnatii.mom.product.biz.ModelWorkshopCourseBiz;
import com.cnatii.mom.product.biz.impl.ModelWorkSchemeBizImpl;
import com.cnatii.mom.product.entity.ModelWorkScheme;
import com.cnatii.mom.product.entity.ModelWorkshopCourse;
import com.cnatii.mom.product.mapper.ModelWorkSchemeMapper;
import com.cnatii.mom.product.mapper.ModelWorkshopCourseMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author hcy
 */
@RestController
@RequestMapping("/remote/productModelWorkScheme")
public class ModelWorkSchemeRemote {

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;

    @PostMapping(value = "/queryList")
    List<ModelWorkSchemeViewDto> queryList(@RequestBody ModelWorkSchemeQueryDto queryDto){

        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(queryDto);

        if (CollUtil.isEmpty(modelWorkSchemes)){
            return null;
        }
        return ModelWorkSchemeMapper.INSTANCE.entityList2ViewDtoList(modelWorkSchemes);

    }

}
