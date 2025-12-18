package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SizeGroupDetailBiz;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailViewDto;
import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SizeGroupDetailMapper;
import com.cnatii.mom.pdm.service.SizeGroupDetailService;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailPostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupDetailPutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupDetailGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupDetailQueryVo;

import com.cnatii.mom.pdm.vo.query.SizeGroupQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式尺寸库详情表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/size-group-detail")
@Tag(name = "款式尺寸库详情表")
public class SizeGroupDetailController {

    private final SizeGroupDetailService service;

    @Autowired(required = false)
    public SizeGroupDetailController(SizeGroupDetailService service) {
        this.service = service;
    }



    @PostMapping("/queryDetailBySizeGroupId")
    @Operation(summary = "根据尺寸库id查询尺寸库详情")
    public RestResult<Object> queryDetailBySizeGroupId(@RequestBody @Valid SizeGroupQueryVo querySizeGroupVo) {

        if (StrUtil.isBlank(querySizeGroupVo.getId())){
            throw new ServiceException("尺寸表主键未传:sizeGroupId");
        }
        SizeGroupDetailQueryDto detailQueryDto = SizeGroupDetailQueryDto.builder().detailNo(querySizeGroupVo.getDetailNo()).partName(querySizeGroupVo.getPartName()).sizeGroupId(querySizeGroupVo.getId()).build();
        return RestResult.success(service.queryDetailByModel(detailQueryDto,Boolean.FALSE));
    }

    @PostMapping("/modelSelect/queryDetailBySizeGroupId")
    @Operation(summary = "款式选择查询款式尺寸表数据")
    public RestResult<Object> modelQueryDetail(@RequestBody @Valid SizeGroupQueryVo querySizeGroupVo) {

        if (StrUtil.isBlank(querySizeGroupVo.getId())){
            throw new ServiceException("尺寸表主键未传");
        }
        SizeGroupDetailQueryDto detailQueryDto = SizeGroupDetailQueryDto.builder().detailNo(querySizeGroupVo.getDetailNo()).partName(querySizeGroupVo.getPartName()).sizeGroupId(querySizeGroupVo.getId()).build();

        return RestResult.success(service.queryDetailByModel(detailQueryDto,Boolean.TRUE));
    }

    /**
     * 生成款式尺寸库详情表
     * @return 新增结果
     */
    @PostMapping("/saveOrUpdate")
    @Operation(summary = "尺寸  新增行或者编辑行")
    public RestResult<String> saveOrUpdate(@RequestBody String param) {
        Boolean saveFlg = service.saveOrUpdate(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 删除款式尺寸库详情表
     *
     * @param id 款式尺寸库详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除尺寸库详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 批量编辑或者批量保存
     *
     * @param param 批量编辑或者批量保存
     * @return 更新结果
     */
    @PutMapping("/batchSaveOrUpdate")
    @Operation(summary = "批量编辑或者批量保存")
    public RestResult<String> batchSaveOrUpdate(@RequestBody String param) {


        Boolean  saveFlg = service.batchSaveOrUpdate(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/importDetail")
    @Operation(summary = "导入尺寸表详情")
    public RestResult<String> importDetail(@RequestParam("file")MultipartFile file,@RequestParam("sizeGroupId") String sizeGroupId){
        service.importDetail(file,sizeGroupId);
        return RestResult.success("导入成功");
    }

    @PostMapping("/export")
    @Operation(summary = "导出尺寸表详情")
    public void export(@RequestBody SizeGroupDetailQueryVo querySizeGroupDetailVo, HttpServletResponse response){
        service.export(querySizeGroupDetailVo,response);
    }
}
