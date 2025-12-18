package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ProductionCapacityBiz;
import com.cnatii.mom.product.dto.modify.ProductionCapacityModifyDto;
import com.cnatii.mom.product.dto.query.ProductionCapacityQueryDto;
import com.cnatii.mom.product.dto.view.ProductionCapacityViewDto;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProductionCapacityMapper;
import com.cnatii.mom.product.vo.input.ProductionCapacityPutVo;
import com.cnatii.mom.product.vo.output.ProductionCapacityGetVo;
import com.cnatii.mom.product.vo.query.ProductionCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 生产产能表 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-capacity")
@Tag(name = "生产产能表")
public class ProductionCapacityController {

    @Resource
    private ProductionCapacityBiz biz;


    /**
     * 更新生产产能
     *
     * @param putProductionCapacityVo 更新生产产能表vo
     * @return 更新结果
     */
    @PutMapping("/update/capacity")
    @Operation(summary = "更新生产产能表")
    public RestResult<String> updateProductionCapacity(@RequestBody @Valid ProductionCapacityPutVo putProductionCapacityVo) {

        // 1、更新处理
        ProductionCapacityModifyDto modifyDto = ProductionCapacityMapper.INSTANCE.putVo2Dto(putProductionCapacityVo);

        Boolean updateFlg = biz.updateProductionCapacity(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 分页查询生产产能表列表
     *
     * @param queryProductionCapacityVo 查询生产产能表vo
     * @return 生产产能表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产产能表列表")
    public RestResult<List<ProductionCapacityGetVo>> queryPage(@RequestBody @Valid ProductionCapacityQueryVo queryProductionCapacityVo) {

        //1、信息转换处理
        ProductionCapacityQueryDto queryProductionCapacityDto = ProductionCapacityMapper.INSTANCE.queryVo2Dto(queryProductionCapacityVo);

        //2、查询处理
        PageInfo<ProductionCapacityViewDto> pageInfo = biz.queryProductionCapacityPage(queryProductionCapacityDto);

        List<ProductionCapacityGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProductionCapacityMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping(value = "/importExcel")
    @Operation(summary = "批量导入生产产能", description = "修改生产产能字段")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file) {
        biz.importExcel(file);
        return RestResult.success("导入成功");
    }

    @PostMapping(value = "/exportExcel")
    @Operation(summary = "批量导出生产产能")
    public void exportOrderExcel(HttpServletResponse response,
                                 @RequestBody ProductionCapacityQueryVo queryVo) {
        ProductionCapacityQueryDto queryProductionCapacityDto = ProductionCapacityMapper.INSTANCE.queryVo2Dto(queryVo);
        biz.exportExcel(response, queryProductionCapacityDto);
    }

}
