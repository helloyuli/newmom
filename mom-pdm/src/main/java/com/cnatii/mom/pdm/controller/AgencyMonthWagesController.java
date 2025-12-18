package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.cnatii.mom.pdm.biz.AgencyMonthWagesBiz;
import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.cnatii.mom.pdm.mapper.AgencyMonthWagesMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.AgencyMonthWagesService;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesPostVo;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesPutVo;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesSyncVo;
import com.cnatii.mom.pdm.vo.output.AgencyMonthWagesGetVo;
import com.cnatii.mom.pdm.vo.query.AgencyMonthWagesQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 研发机构月工资表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/agency-month-wages")
@Tag(name = "研发机构月工资表")
public class AgencyMonthWagesController {

    private final AgencyMonthWagesBiz biz;

    @Resource
    private AgencyMonthWagesService service;

    @Autowired(required = false)
    public AgencyMonthWagesController(AgencyMonthWagesBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成研发机构月工资表
     *
     * @param postAgencyMonthWagesVo 生成研发机构月工资表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增研发机构月工资表")
    public RestResult<String> add(@RequestBody @Valid AgencyMonthWagesPostVo postAgencyMonthWagesVo) {

        // 1、新增处理
        AgencyMonthWagesAddDto addDto = AgencyMonthWagesMapper.INSTANCE.postVo2Dto(postAgencyMonthWagesVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新研发机构月工资表
     *
     * @param putAgencyMonthWagesVo 更新研发机构月工资表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新研发机构月工资表")
    public RestResult<String> update(@RequestBody @Valid AgencyMonthWagesPutVo putAgencyMonthWagesVo) {

        // 1、更新处理
        AgencyMonthWagesModifyDto modifyDto = AgencyMonthWagesMapper.INSTANCE.putVo2Dto(putAgencyMonthWagesVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除研发机构月工资表
     *
     * @param id 研发机构月工资表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除研发机构月工资表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 删除研发机构月工资表(批量)
     *
     * @param queryAgencyMonthWagesVo 研发机构月工资表Vo
     * @return 删除结果
     */
    @PostMapping("/deleteBatch")
    @Operation(summary = "删除研发机构月工资表(批量)")
    public RestResult<String> deleteBatch(@RequestBody @Valid AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {

        Boolean deleteFlg = service.deleteBatch(queryAgencyMonthWagesVo);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询研发机构月工资表列表
     *
     * @param queryAgencyMonthWagesVo 查询研发机构月工资表vo
     * @return 研发机构月工资表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询研发机构月工资表列表")
    public RestResult<ObjectNode> queryPage(@RequestBody @Valid AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {

        //1、信息转换处理
        AgencyMonthWagesQueryDto queryAgencyMonthWagesDto = AgencyMonthWagesMapper.INSTANCE.queryVo2Dto(queryAgencyMonthWagesVo);

        if (StrUtil.isBlank(queryAgencyMonthWagesDto.getMonth())) {
            throw new ServiceException("请选择月份");
        }
        ObjectNode mergeNode = JsonUtils.createJson();
        PageInfo<AgencyMonthWagesViewDto> pageInfo = service.queryAgencyMonthWagesAndTotalPage(queryAgencyMonthWagesDto,mergeNode);
        List<AgencyMonthWagesViewDto> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = pageInfo.getList();
        }
//        //2、查询处理
//        PageInfo<AgencyMonthWagesViewDto> pageInfo = service.queryAgencyMonthWagesAndTotalPage(queryAgencyMonthWagesDto);
//
//        List<AgencyMonthWagesGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = AgencyMonthWagesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data",getVoList);
        returnNode.putPOJO("footerTotal",mergeNode);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(returnNode, page);
    }


    /**
     * 查询研发机构月工资表列表（不分页）
     *
     * @param queryAgencyMonthWagesVo 查询研发机构月工资表vo
     * @return 研发机构月工资表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询研发机构月工资表列表")
    public RestResult<List<AgencyMonthWagesGetVo>> queryList(@RequestBody @Valid AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {

        //1、信息转换处理
        AgencyMonthWagesQueryDto queryAgencyMonthWagesDto = AgencyMonthWagesMapper.INSTANCE.queryVo2Dto(queryAgencyMonthWagesVo);

        //2、查询处理
        List<AgencyMonthWages> viewDtoList = biz.queryList(queryAgencyMonthWagesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AgencyMonthWagesGetVo> getVoList = AgencyMonthWagesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询研发机构月工资表详情
     *
     * @param id 研发机构月工资表ID
     * @return 研发机构月工资表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据研发机构月工资表ID查询研发机构月工资表详情")
    public RestResult<AgencyMonthWagesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AgencyMonthWages viewAgencyMonthWagesDto = biz.queryById(id);
        if (viewAgencyMonthWagesDto == null) {
            return RestResult.success(null);
        }

        AgencyMonthWagesGetVo getAgencyMonthWagesVo = AgencyMonthWagesMapper.INSTANCE.entity2Vo(viewAgencyMonthWagesDto);
        return RestResult.success(getAgencyMonthWagesVo);
    }


    /**
     *  导入研发机构月工资表
     *
     * @param file 文件
     * @param month 月份
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入研发机构月工资表")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file, @RequestParam("month") String month) {

        Boolean importExcel = service.importExcel(file,  month);

        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     *  导出研发机构月工资表
     *
     * @param queryVo 查询条件
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出研发机构月工资表")
    public void exportExcel(@RequestBody @Valid AgencyMonthWagesQueryVo queryVo, HttpServletResponse response) {
        // 1、信息转换处理
        AgencyMonthWagesQueryDto queryDto = AgencyMonthWagesMapper.INSTANCE.queryVo2Dto(queryVo);

        service.exportExcel(queryDto, response);

    }


    /**
     * 研发机构月工资 同步到财务系统
     *
     * @return 同步结果
     */
    @PostMapping("/syncToFinanceSystem")
    @Operation(summary = "研发机构月工资同步到财务系统")
    public RestResult<String> syncToFinanceSystem(@RequestBody @Valid AgencyMonthWagesSyncVo syncVo) {
        return service.syncToFinanceSystem(syncVo) ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }



    /**
     * 研发机构月工资审核提交(支持批量和单个)
     *
     * @param queryAgencyMonthWagesVo 审核提交vo
     * @return 审核结果
     */
    @PostMapping("/review")
    @Operation(summary = "研发机构月工资审核提交(支持批量和单个)")
    public RestResult<String> review(@RequestBody @Valid AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {
        // 1、数据转换
        AgencyMonthWagesQueryDto queryDto = AgencyMonthWagesMapper.INSTANCE.queryVo2Dto(queryAgencyMonthWagesVo);
        return service.review(queryDto) ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    /**
     * 研发机构月工资反审核提交(支持批量和单个)
     *
     * @param queryAgencyMonthWagesVo 反审核提交vo
     * @return 反审核结果
     */
    @PostMapping("/antiReview")
    @Operation(summary = "研发机构月工资反审核提交(支持批量和单个)")
    public RestResult<String> antiReview(@RequestBody @Valid AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {
        // 1、数据转换
        AgencyMonthWagesQueryDto queryDto = AgencyMonthWagesMapper.INSTANCE.queryVo2Dto(queryAgencyMonthWagesVo);
        return service.antiReview(queryDto) ? RestResult.success("反审成功") : RestResult.fail("反审失败");
    }

}
