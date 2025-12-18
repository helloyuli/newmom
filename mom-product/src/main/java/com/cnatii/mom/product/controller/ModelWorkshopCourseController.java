package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ModelWorkshopCourseBiz;
import com.cnatii.mom.product.service.ModelWorkshopCourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-workshop-course")
@Tag(name = "新-款式-加工方案-裁片流向状态表")
public class ModelWorkshopCourseController {

    private final ModelWorkshopCourseBiz biz;
    private final ModelWorkshopCourseService service;

    @Autowired(required = false)
    public ModelWorkshopCourseController(ModelWorkshopCourseBiz biz, ModelWorkshopCourseService service) {
        this.biz = biz;
        this.service = service;
    }

    @GetMapping("/courseTemplateByModelId/{id}")
    @Operation(summary = "新-查询加工方案模板-根据款式id")
    public RestResult<Object> courseTemplateByModelId(@PathVariable String id) {
        log.info("ModelWorkSchemeCourseController#courseTemplateByModelId,请求参数信息为id:{}", id);


        return RestResult.success(service.courseTemplateByModelId(id));
    }
}
