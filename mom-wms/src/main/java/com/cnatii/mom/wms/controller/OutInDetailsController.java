package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.OutInDetailsBiz;
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInDetailsModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInDetailsQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.cnatii.mom.wms.entity.OutInDetails;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.OutInDetailsMapper;
import com.cnatii.mom.wms.service.OutInDetailsService;
import com.cnatii.mom.wms.vo.input.OutInDetailsPostVo;
import com.cnatii.mom.wms.vo.input.OutInDetailsPutVo;
import com.cnatii.mom.wms.vo.output.OutInDetailsGetVo;
import com.cnatii.mom.wms.vo.query.OutInDetailsQueryVo;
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

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 出入库明细 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/out-in-details")
@Tag(name = "出入库明细")
public class OutInDetailsController {

    private final OutInDetailsBiz biz;

    private final OutInDetailsService service;

    @Autowired(required = false)
    public OutInDetailsController(OutInDetailsBiz biz, OutInDetailsService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成出入库明细
     *
     * @param postOutInDetailsVo 生成出入库明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增出入库明细")
    public RestResult<String> add(@RequestBody @Valid OutInDetailsPostVo postOutInDetailsVo) {

        // 1、新增处理
        OutInDetailsAddDto addDto = OutInDetailsMapper.INSTANCE.postVo2Dto(postOutInDetailsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新出入库明细
     *
     * @param putOutInDetailsVo 更新出入库明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新出入库明细")
    public RestResult<String> update(@RequestBody @Valid OutInDetailsPutVo putOutInDetailsVo) {

        // 1、更新处理
        OutInDetailsModifyDto modifyDto = OutInDetailsMapper.INSTANCE.putVo2Dto(putOutInDetailsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除出入库明细
     *
     * @param id 出入库明细Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除出入库明细")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询出入库明细列表
     *
     * @param queryOutInDetailsVo 查询出入库明细vo
     * @return 出入库明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询出入库明细列表")
    public RestResult<List<OutInDetailsGetVo>> queryPage(@RequestBody @Valid OutInDetailsQueryVo queryOutInDetailsVo) {

        //1、信息转换处理
        OutInDetailsQueryDto queryOutInDetailsDto = OutInDetailsMapper.INSTANCE.queryVo2Dto(queryOutInDetailsVo);

        //2、查询处理
        PageInfo<OutInDetailsViewDto> pageInfo = biz.queryOutInDetailsPage(queryOutInDetailsDto);

        List<OutInDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutInDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询出入库明细列表（不分页）
     *
     * @param queryOutInDetailsVo 查询出入库明细vo
     * @return 出入库明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询出入库明细列表")
    public RestResult<List<OutInDetailsGetVo>> queryList(@RequestBody @Valid OutInDetailsQueryVo queryOutInDetailsVo) {

        //1、信息转换处理
        OutInDetailsQueryDto queryOutInDetailsDto = OutInDetailsMapper.INSTANCE.queryVo2Dto(queryOutInDetailsVo);

        //2、查询处理
        List<OutInDetails> viewDtoList = biz.queryList(queryOutInDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutInDetailsGetVo> getVoList = OutInDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询出入库明细详情
     *
     * @param id 出入库明细ID
     * @return 出入库明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据出入库明细ID查询出入库明细详情")
    public RestResult<OutInDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OutInDetails viewOutInDetailsDto = biz.queryById(id);
        if (viewOutInDetailsDto == null) {
            return RestResult.success(null);
        }

        OutInDetailsGetVo getOutInDetailsVo = OutInDetailsMapper.INSTANCE.entity2Vo(viewOutInDetailsDto);
        return RestResult.success(getOutInDetailsVo);
    }

    /**
     * 分页查询入库明细列表
     *
     * @param queryOutInDetailsVo 查询入库明细vo
     * @return 出入库明细列表
     */
    @PostMapping("/inPage")
    @Operation(summary = "根据条件分页查询入库明细列表")
    public RestResult<List<OutInDetailsGetVo>> queryInPage(@RequestBody @Valid OutInDetailsQueryVo queryOutInDetailsVo) {

        //1、信息转换处理
        OutInDetailsQueryDto queryOutInDetailsDto = OutInDetailsMapper.INSTANCE.queryVo2Dto(queryOutInDetailsVo);

        //2、查询处理
        PageInfo<OutInDetailsViewDto> pageInfo = service.queryInPage(queryOutInDetailsDto);

        List<OutInDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutInDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 分页查询出库明细列表
     *
     * @param queryOutInDetailsVo 查询出库明细vo
     * @return 出库明细列表
     */
    @PostMapping("/outPage")
    @Operation(summary = "根据条件分页查出库明细列表")
    public RestResult<List<OutInDetailsGetVo>> queryOutPage(@RequestBody @Valid OutInDetailsQueryVo queryOutInDetailsVo) {

        //1、信息转换处理
        OutInDetailsQueryDto queryOutInDetailsDto = OutInDetailsMapper.INSTANCE.queryVo2Dto(queryOutInDetailsVo);

        //2、查询处理
        PageInfo<OutInDetailsViewDto> pageInfo = service.queryOutPage(queryOutInDetailsDto);

        List<OutInDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutInDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出出库明细数据库汇总数据
     *
     * @param param 查询vo
     * @return 导出出入库汇总数据
     */
    @PostMapping("/outExport")
    @Operation(summary = "导出出库明细数据")
    public void outExport(@RequestBody @Valid OutInDetailsQueryVo param, HttpServletResponse response) {
        service.outExport(OutInDetailsMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 导出入库明细数据库汇总数据
     *
     * @param param 查询vo
     * @return 导出出入库汇总数据
     */
    @PostMapping("/inExport")
    @Operation(summary = "导出入库明细数据")
    public void inExport(@RequestBody @Valid OutInDetailsQueryVo param, HttpServletResponse response) {
        service.inExport(OutInDetailsMapper.INSTANCE.queryVo2Dto(param), response);
    }

}
