package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.mapper.WarehouseAreaMapper;
import com.cnatii.mom.pdm.vo.output.WarehouseAreaGetVo;
import com.cnatii.mom.pdm.vo.query.WarehouseAreaQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 库区维护表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/warehouse-area")
@Tag(name = "库区维护表")
public class OutWarehouseAreaController {

    private final WarehouseAreaBiz biz;

    @Autowired(required = false)
    public OutWarehouseAreaController(WarehouseAreaBiz biz) {
        this.biz = biz;
    }

    /**
     * 分页查询列表
     *
     * @param queryWarehouseAreaVo 查询参数
     */
    @PostMapping("/queryList")
    @Operation(summary = "不分页查询列表")
    public RestResult<List<WarehouseAreaGetVo>> queryList(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {
        //1、信息转换处理
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //2、查询处理
        List<WarehouseArea> warehouseAreas = biz.queryList(queryWarehouseAreaDto);
        if (CollUtil.isEmpty(warehouseAreas)) {
            return null;
        }

        return RestResult.success(WarehouseAreaMapper.INSTANCE.entityList2VoList(warehouseAreas));
    }
}
