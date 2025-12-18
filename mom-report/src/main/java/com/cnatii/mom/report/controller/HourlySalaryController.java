package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.HourlySalaryAddDto;
import com.cnatii.mom.common.report.dto.modify.HourlySalaryModifyDto;
import com.cnatii.mom.common.report.dto.query.HourlySalaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HourlySalaryViewDto;
import com.cnatii.mom.report.biz.HourlySalaryBiz;
import com.cnatii.mom.report.entity.HourlySalary;
import com.cnatii.mom.report.mapper.HourlySalaryMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.HourlySalaryService;
import com.cnatii.mom.report.vo.input.HourlySalaryPostVo;
import com.cnatii.mom.report.vo.input.HourlySalaryPutVo;
import com.cnatii.mom.report.vo.output.HourlySalaryGetVo;
import com.cnatii.mom.report.vo.query.HourlySalaryQueryVo;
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
 * 计时工资表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/hourly-salary")
@Tag(name = "计时工资表")
public class HourlySalaryController {

    @Resource
    private HourlySalaryBiz biz;

    @Resource
    private HourlySalaryService service;

    /**
     * 生成计时工资表
     *
     * @param postHourlySalaryVo 生成计时工资表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增计时工资表")
    public RestResult<String> add(@RequestBody @Valid HourlySalaryPostVo postHourlySalaryVo) {

        // 1、新增处理
        HourlySalaryAddDto addDto = HourlySalaryMapper.INSTANCE.postVo2Dto(postHourlySalaryVo);
        addDto.setWorkNoName(addDto.getWorkNo() + addDto.getName());
        addDto.setImportDate(LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM"));
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新计时工资表
     *
     * @param putHourlySalaryVo 更新计时工资表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新计时工资表")
    public RestResult<String> update(@RequestBody @Valid HourlySalaryPutVo putHourlySalaryVo) {

        // 1、更新处理
        HourlySalaryModifyDto modifyDto = HourlySalaryMapper.INSTANCE.putVo2Dto(putHourlySalaryVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 删除计时工资表
     *
     * @param putVo 请求对象
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除计时工资表")
    public RestResult<String> delete(@RequestBody HourlySalaryPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询计时工资表列表
     *
     * @param queryHourlySalaryVo 查询计时工资表vo
     * @return 计时工资表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询计时工资表列表")
    public RestResult<List<HourlySalaryGetVo>> queryPage(@RequestBody @Valid HourlySalaryQueryVo queryHourlySalaryVo) {

        //1、信息转换处理
        HourlySalaryQueryDto queryHourlySalaryDto = HourlySalaryMapper.INSTANCE.queryVo2Dto(queryHourlySalaryVo);
        queryHourlySalaryDto.setSortColumn("+sortNumber");
        //2、查询处理
        PageInfo<HourlySalaryViewDto> pageInfo = biz.queryHourlySalaryPage(queryHourlySalaryDto);

        List<HourlySalaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = HourlySalaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询计时工资表列表（不分页）
     *
     * @param queryHourlySalaryVo 查询计时工资表vo
     * @return 计时工资表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询计时工资表列表")
    public RestResult<List<HourlySalaryGetVo>> queryList(@RequestBody @Valid HourlySalaryQueryVo queryHourlySalaryVo) {

        //1、信息转换处理
        HourlySalaryQueryDto queryHourlySalaryDto = HourlySalaryMapper.INSTANCE.queryVo2Dto(queryHourlySalaryVo);

        //2、查询处理
        List<HourlySalary> viewDtoList = biz.queryList(queryHourlySalaryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<HourlySalaryGetVo> getVoList = HourlySalaryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询计时工资表详情
     *
     * @param id 计时工资表ID
     * @return 计时工资表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据计时工资表ID查询计时工资表详情")
    public RestResult<HourlySalaryGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        HourlySalary viewHourlySalaryDto = biz.queryById(id);
        if (viewHourlySalaryDto == null) {
            return RestResult.success(null);
        }

        HourlySalaryGetVo getHourlySalaryVo = HourlySalaryMapper.INSTANCE.entity2Vo(viewHourlySalaryDto);
        return RestResult.success(getHourlySalaryVo);
    }

    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "计时工资表导入")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file,
                                          @RequestParam("importDate") String importDate) {
        // 1、导入处理
        service.importExcel(file, importDate);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "计时工资表导出")
    public void exportExcel(@RequestBody HourlySalaryQueryVo queryVo, HttpServletResponse response){
        HourlySalaryQueryDto queryDto = HourlySalaryMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+sortNumber");
        service.exportExcel(queryDto, response);
    }

}
