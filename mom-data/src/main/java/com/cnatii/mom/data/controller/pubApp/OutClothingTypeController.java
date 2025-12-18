package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.ClothingTypeBiz;
import com.cnatii.mom.data.entity.ClothingType;
import com.cnatii.mom.data.vo.output.Column;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * APP-针布类别
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/clothing-type")
@Tag(name = "APP-针布类别")
public class OutClothingTypeController {


    @Resource
    private ClothingTypeBiz biz;


    @PostMapping("/option")
    @Operation(summary = "下拉选项")
    public RestResult<List<Column>> option() {

        List<Column> columns = new ArrayList<>();
        //1、查询处理
        List<ClothingType> clothingTypes =  biz.list();

        if (CollectionUtil.isNotEmpty(clothingTypes)){
            clothingTypes.stream().forEach(clothingType -> {
                columns.add(Column.builder().code(clothingType.getCode()).name(clothingType.getName()).build());
            });
        }

        return RestResult.success(columns);
    }
}
