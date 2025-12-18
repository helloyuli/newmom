package com.cnatii.mom.wms.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.mapper.FabricPickingDetailMapper;
import com.cnatii.mom.wms.service.FabricPickingDetailService;
import com.cnatii.mom.wms.vo.input.CropInfoPostVo;
import com.cnatii.mom.wms.vo.output.FabricPickingDetailGetVo;
import com.cnatii.mom.wms.vo.output.PickingDetailViewVo;
import com.cnatii.mom.wms.vo.query.FabricPickingDetailQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 领料单明细 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/fabric-picking-detail")
@Tag(name = "领料单明细")
public class FabricPickingDetailController {

    private final FabricPickingDetailBiz biz;

    private final FabricPickingDetailService fabricPickingDetailService;

    @Autowired(required = false)
    public FabricPickingDetailController(FabricPickingDetailBiz biz, FabricPickingDetailService fabricPickingDetailService) {
        this.biz = biz;
        this.fabricPickingDetailService = fabricPickingDetailService;
    }


    /**
     * 查询领料单明细列表（不分页）
     *
     * @param queryFabricPickingDetailVo 查询领料单明细vo
     * @return 领料单明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询领料单明细列表")
    public RestResult<List<FabricPickingDetailGetVo>> queryList(@RequestBody @Valid FabricPickingDetailQueryVo queryFabricPickingDetailVo) {
        log.info("FabricPickingDetailController#queryList,请求参数信息为queryFabricPickingDetailVo:{}", JsonUtils.toJsonString(queryFabricPickingDetailVo));

        //1、信息转换处理
        FabricPickingDetailQueryDto queryFabricPickingDetailDto = FabricPickingDetailMapper.INSTANCE.queryVo2Dto(queryFabricPickingDetailVo);

        //2、校验租户

        //3、查询处理
        List<FabricPickingDetail> viewDtoList = biz.queryList(queryFabricPickingDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<FabricPickingDetailGetVo> getVoList = FabricPickingDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 根据领料信息查询领料单明细详情
     *
     * @return 根据领料信息查询领料单明细详情
     * @paramcropInfoPostVo
     */
    @GetMapping("/queryByCropInfo/{id}")
    @Operation(summary = "根据领料领料单主键查询领料单明细详情")
    public RestResult<PickingDetailViewVo> queryFabricPicking(@PathVariable String id) {
        log.info("FabricPickingDetailController#queryFabricPicking,id:{}", id);

        //1、查询处理
        PickingDetailViewVo pickingDetailViewVo = fabricPickingDetailService.queryFabricPicking(id);
        return RestResult.success(pickingDetailViewVo);
    }

}
