package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopCourseBiz;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.entity.ModelWorkshopCourse;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.mapper.ModelWorkshopCourseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @author hcy
 */
@RestController
@RequestMapping("/remote/productModelWorkshopCourse")
public class ModelWorkshopCourseRemote {

    private final ModelWorkshopCourseBiz modelWorkshopCourseBiz;

    @Autowired
    public ModelWorkshopCourseRemote(ModelWorkshopCourseBiz modelWorkshopCourseBiz) {
        this.modelWorkshopCourseBiz = modelWorkshopCourseBiz;
    }


    /**
     * 按照调剂查询裁片流向
     * @param queryDto 查询条件
     * @return 返回列表
     */
    @PostMapping(value = "/queryList")
    public List<ModelWorkshopCourseViewDto> queryList(@RequestBody ModelWorkshopCourseQueryDto queryDto) {
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            return null;
        }

        return ModelWorkshopCourseMapper.INSTANCE.entityList2ViewDtoList(modelWorkshopCourses);
    }

}
