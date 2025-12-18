package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.SalaryDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.SalaryDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.SalaryDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.SalaryDetailViewDto;
import com.cnatii.mom.report.biz.SalaryDetailBiz;
import com.cnatii.mom.report.entity.SalaryDetail;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.SalaryDetailMapper;
import com.cnatii.mom.report.service.SalaryDetailService;
import com.cnatii.mom.report.vo.input.SalaryDetailPostVo;
import com.cnatii.mom.report.vo.input.SalaryDetailPutVo;
import com.cnatii.mom.report.vo.output.SalaryDetailGetVo;
import com.cnatii.mom.report.vo.query.SalaryDetailQueryVo;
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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 财务工资表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/salary-detail")
@Tag(name = "财务工资表")
public class SalaryDetailController {

    @Resource
    private SalaryDetailBiz biz;

    @Resource
    private SalaryDetailService service;


    /**
     * 生成财务工资表
     *
     * @param postSalaryDetailVo 生成财务工资表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增财务工资表")
    public RestResult<String> add(@RequestBody @Valid SalaryDetailPostVo postSalaryDetailVo) {

        // 1、新增处理
        SalaryDetailAddDto addDto = SalaryDetailMapper.INSTANCE.postVo2Dto(postSalaryDetailVo);
        addDto.setWorkNoName(addDto.getWorkNo() + addDto.getName());
        addDto.setImportDate(LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM"));
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新财务工资表
     *
     * @param putSalaryDetailVo 更新财务工资表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新财务工资表")
    public RestResult<String> update(@RequestBody @Valid SalaryDetailPutVo putSalaryDetailVo) {

        // 1、更新处理
        SalaryDetailModifyDto modifyDto = SalaryDetailMapper.INSTANCE.putVo2Dto(putSalaryDetailVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 删除财务工资表
     *
     * @param putVo 请求对象
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除财务工资表")
    public RestResult<String> delete(@RequestBody SalaryDetailPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询财务工资表列表
     *
     * @param querySalaryDetailVo 查询财务工资表vo
     * @return 财务工资表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询财务工资表列表")
    public RestResult<List<SalaryDetailGetVo>> queryPage(@RequestBody @Valid SalaryDetailQueryVo querySalaryDetailVo) {

        //1、信息转换处理
        SalaryDetailQueryDto querySalaryDetailDto = SalaryDetailMapper.INSTANCE.queryVo2Dto(querySalaryDetailVo);
        querySalaryDetailDto.setSortColumn("+sortNumber");
        //2、查询处理
        PageInfo<SalaryDetailViewDto> pageInfo = biz.querySalaryDetailPage(querySalaryDetailDto);

        List<SalaryDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SalaryDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询财务工资表列表（不分页）
     *
     * @param querySalaryDetailVo 查询财务工资表vo
     * @return 财务工资表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询财务工资表列表")
    public RestResult<List<SalaryDetailGetVo>> queryList(@RequestBody @Valid SalaryDetailQueryVo querySalaryDetailVo) {

        //1、信息转换处理
        SalaryDetailQueryDto querySalaryDetailDto = SalaryDetailMapper.INSTANCE.queryVo2Dto(querySalaryDetailVo);

        //2、查询处理
        List<SalaryDetail> viewDtoList = biz.queryList(querySalaryDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SalaryDetailGetVo> getVoList = SalaryDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询财务工资表详情
     *
     * @param id 财务工资表ID
     * @return 财务工资表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据财务工资表ID查询财务工资表详情")
    public RestResult<SalaryDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SalaryDetail viewSalaryDetailDto = biz.queryById(id);
        if (viewSalaryDetailDto == null) {
            return RestResult.success(null);
        }

        SalaryDetailGetVo getSalaryDetailVo = SalaryDetailMapper.INSTANCE.entity2Vo(viewSalaryDetailDto);
        return RestResult.success(getSalaryDetailVo);
    }


    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "财务工资表导入")
    public RestResult<String> importExcel(@RequestPart("file")MultipartFile file,
                                          @RequestParam("importDate") String importDate){
        service.importExcel(file,importDate);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "财务工资表导出")
    public void exportExcel(@RequestBody SalaryDetailQueryVo queryVo, HttpServletResponse response){
        SalaryDetailQueryDto queryDto = SalaryDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+sortNumber");
        service.exportExcel(queryDto,response);
    }


}
