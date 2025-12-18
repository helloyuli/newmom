package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.wms.biz.RelaxClothDetailBiz;
import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.RelaxClothDetailMapper;
import com.cnatii.mom.wms.mapper.RelaxClothMapper;
import com.cnatii.mom.wms.service.RelaxClothDetailService;
import com.cnatii.mom.wms.service.RelaxClothService;
import com.cnatii.mom.wms.vo.input.RelaxClothDetailPostVo;
import com.cnatii.mom.wms.vo.input.RelaxClothDetailPutVo;
import com.cnatii.mom.wms.vo.output.OutReceiptDetailGetVo;
import com.cnatii.mom.wms.vo.output.RelaxClothDetailGetVo;
import com.cnatii.mom.wms.vo.query.RelaxClothDetailQueryVo;
import com.cnatii.mom.wms.vo.query.RelaxClothQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS松布管理明细 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/relax-cloth-detail")
@Tag(name = "WMS松布管理明细")
public class RelaxClothDetailController {

    private final RelaxClothDetailBiz biz;

    private final RelaxClothDetailService relaxClothDetailService;

    @Autowired(required = false)
    public RelaxClothDetailController(RelaxClothDetailBiz biz, RelaxClothDetailService relaxClothDetailService) {
        this.biz = biz;
        this.relaxClothDetailService = relaxClothDetailService;
    }


    /**
     * 生成WMS松布管理明细
     *
     * @param postRelaxClothDetailVo 生成WMS松布管理明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS松布管理明细")
    public RestResult<String> add(@RequestBody @Valid RelaxClothDetailPostVo postRelaxClothDetailVo) {

        // 1、新增处理
        RelaxClothDetailAddDto addDto = RelaxClothDetailMapper.INSTANCE.postVo2Dto(postRelaxClothDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS松布管理明细
     *
     * @param putRelaxClothDetailVo 更新WMS松布管理明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS松布管理明细")
    public RestResult<String> update(@RequestBody @Valid RelaxClothDetailPutVo putRelaxClothDetailVo) {

        // 1、更新处理
        RelaxClothDetailModifyDto modifyDto = RelaxClothDetailMapper.INSTANCE.putVo2Dto(putRelaxClothDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS松布管理明细
     *
     * @param id WMS松布管理明细Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS松布管理明细")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS松布管理明细列表
     *
     * @param queryRelaxClothVo 查询WMS松布管理明细vo
     * @return WMS松布管理明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS松布管理明细列表")
    public RestResult<List<RelaxClothDetailGetVo>> queryPage(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo) {

        //1、信息转换处理
        RelaxClothQueryDto queryRelaxClothDto = RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo);

        //2、查询处理
        PageInfo<RelaxClothDetailViewDto> pageInfo = relaxClothDetailService.queryRelaxClothDetailPage(queryRelaxClothDto);

        List<RelaxClothDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RelaxClothDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        BigDecimal codeLengthTotal = getVoList.stream()
                .filter(r -> r.getCodeLength() != null)
                .map(RelaxClothDetailGetVo::getCodeLength)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("已松布码长合计")
                .number(String.valueOf(codeLengthTotal))
                .build());


        return RestResult.success(getVoList, page,totalList);
    }

    @PostMapping("/export")
    @Operation(summary = "导出WMS松布管理列表")
    public void export(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo, HttpServletResponse response) {
        relaxClothDetailService.export(RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo), response);
    }


    /**
     * 查询WMS松布管理明细列表（不分页）
     *
     * @param queryRelaxClothDetailVo 查询WMS松布管理明细vo
     * @return WMS松布管理明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS松布管理明细列表")
    public RestResult<List<RelaxClothDetailGetVo>> queryList(@RequestBody @Valid RelaxClothDetailQueryVo queryRelaxClothDetailVo) {

        //1、信息转换处理
        RelaxClothDetailQueryDto queryRelaxClothDetailDto = RelaxClothDetailMapper.INSTANCE.queryVo2Dto(queryRelaxClothDetailVo);

        //2、查询处理
        List<RelaxClothDetail> viewDtoList = biz.queryList(queryRelaxClothDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RelaxClothDetailGetVo> getVoList = RelaxClothDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        for (RelaxClothDetailGetVo relaxClothDetailGetVo : getVoList) {
            relaxClothDetailGetVo.setRelaxClothQuietTime(relaxClothDetailGetVo.getRelaxClothEndTime().plusDays(3));
        }
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS松布管理明细详情
     *
     * @param id WMS松布管理明细ID
     * @return WMS松布管理明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS松布管理明细ID查询WMS松布管理明细详情")
    public RestResult<RelaxClothDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RelaxClothDetail viewRelaxClothDetailDto = biz.queryById(id);
        if (viewRelaxClothDetailDto == null) {
            return RestResult.success(null);
        }

        RelaxClothDetailGetVo getRelaxClothDetailVo = RelaxClothDetailMapper.INSTANCE.entity2Vo(viewRelaxClothDetailDto);
        return RestResult.success(getRelaxClothDetailVo);
    }

}
