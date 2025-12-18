package com.cnatii.mom.product.controller;

import com.cnatii.mom.product.biz.ModelBomItemBiz;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 款式BOM-关联明细 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-bom-item")
@Tag(name = "款式BOM-关联明细")
public class ModelBomItemController {

    private final ModelBomItemBiz biz;

    @Autowired(required = false)
    public ModelBomItemController(ModelBomItemBiz biz) {
        this.biz = biz;
    }


}
