package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.EmployeeAwardPenaltyAddDto;
import com.cnatii.mom.common.report.dto.modify.EmployeeAwardPenaltyModifyDto;
import com.cnatii.mom.common.report.dto.query.EmployeeAwardPenaltyQueryDto;
import com.cnatii.mom.common.report.dto.view.EmployeeAwardPenaltyViewDto;
import com.cnatii.mom.report.biz.EmployeeAwardPenaltyBiz;
import com.cnatii.mom.report.entity.EmployeeAwardPenalty;
import com.cnatii.mom.report.mapper.EmployeeAwardPenaltyMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.EmployeeAwardPenaltyService;
import com.cnatii.mom.report.vo.input.EmployeeAwardPenaltyPostVo;
import com.cnatii.mom.report.vo.input.EmployeeAwardPenaltyPutVo;
import com.cnatii.mom.report.vo.output.EmployeeAwardPenaltyGetVo;
import com.cnatii.mom.report.vo.query.EmployeeAwardPenaltyQueryVo;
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
 * 员工奖罚表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/employee-award-penalty")
@Tag(name = "员工奖罚表")
public class EmployeeAwardPenaltyController {

    @Resource
    private EmployeeAwardPenaltyBiz biz;

    @Resource
    private EmployeeAwardPenaltyService service;


    /**
     * 生成员工奖罚表
     *
     * @param postEmployeeAwardPenaltyVo 生成员工奖罚表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增员工奖罚表")
    public RestResult<String> add(@RequestBody @Valid EmployeeAwardPenaltyPostVo postEmployeeAwardPenaltyVo) {

        // 1、新增处理
        EmployeeAwardPenaltyAddDto addDto = EmployeeAwardPenaltyMapper.INSTANCE.postVo2Dto(postEmployeeAwardPenaltyVo);
        addDto.setWorkNoName(addDto.getWorkNo() + addDto.getName());
        addDto.setImportDate(LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM"));
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新员工奖罚表
     *
     * @param putEmployeeAwardPenaltyVo 更新员工奖罚表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工奖罚表")
    public RestResult<String> update(@RequestBody @Valid EmployeeAwardPenaltyPutVo putEmployeeAwardPenaltyVo) {

        // 1、更新处理
        EmployeeAwardPenaltyModifyDto modifyDto = EmployeeAwardPenaltyMapper.INSTANCE.putVo2Dto(putEmployeeAwardPenaltyVo);

        service.update(modifyDto);

        return RestResult.success("更新成功");
    }


    /**
     * 删除员工奖罚表
     *
     * @param putVo 请求对象
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除员工奖罚表")
    public RestResult<String> delete(@RequestBody EmployeeAwardPenaltyPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询员工奖罚表列表
     *
     * @param queryEmployeeAwardPenaltyVo 查询员工奖罚表vo
     * @return 员工奖罚表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询员工奖罚表列表")
    public RestResult<List<EmployeeAwardPenaltyGetVo>> queryPage(@RequestBody @Valid EmployeeAwardPenaltyQueryVo queryEmployeeAwardPenaltyVo) {

        //1、信息转换处理
        EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto = EmployeeAwardPenaltyMapper.INSTANCE.queryVo2Dto(queryEmployeeAwardPenaltyVo);
        queryEmployeeAwardPenaltyDto.setSortColumn("+sortNumber");
        //2、查询处理
        PageInfo<EmployeeAwardPenaltyViewDto> pageInfo = biz.queryEmployeeAwardPenaltyPage(queryEmployeeAwardPenaltyDto);

        List<EmployeeAwardPenaltyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = EmployeeAwardPenaltyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询员工奖罚表列表（不分页）
     *
     * @param queryEmployeeAwardPenaltyVo 查询员工奖罚表vo
     * @return 员工奖罚表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询员工奖罚表列表")
    public RestResult<List<EmployeeAwardPenaltyGetVo>> queryList(@RequestBody @Valid EmployeeAwardPenaltyQueryVo queryEmployeeAwardPenaltyVo) {

        //1、信息转换处理
        EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto = EmployeeAwardPenaltyMapper.INSTANCE.queryVo2Dto(queryEmployeeAwardPenaltyVo);

        //2、查询处理
        List<EmployeeAwardPenalty> viewDtoList = biz.queryList(queryEmployeeAwardPenaltyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<EmployeeAwardPenaltyGetVo> getVoList = EmployeeAwardPenaltyMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询员工奖罚表详情
     *
     * @param id 员工奖罚表ID
     * @return 员工奖罚表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据员工奖罚表ID查询员工奖罚表详情")
    public RestResult<EmployeeAwardPenaltyGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        EmployeeAwardPenalty viewEmployeeAwardPenaltyDto = biz.queryById(id);
        if (viewEmployeeAwardPenaltyDto == null) {
            return RestResult.success(null);
        }

        EmployeeAwardPenaltyGetVo getEmployeeAwardPenaltyVo = EmployeeAwardPenaltyMapper.INSTANCE.entity2Vo(viewEmployeeAwardPenaltyDto);
        return RestResult.success(getEmployeeAwardPenaltyVo);
    }

    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入excel")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file,
                                          @RequestParam("importDate") String importDate) {
        // 1、导入处理
        service.importExcel(file, importDate);
        return RestResult.success("导入成功");
    }


    @PostMapping("/exportExcel")
    @Operation(summary = "导出excel")
    public void exportExcel(@RequestBody EmployeeAwardPenaltyQueryVo queryVo, HttpServletResponse response) {
        EmployeeAwardPenaltyQueryDto queryDto = EmployeeAwardPenaltyMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+sortNumber");
        // 1、导出处理
        service.exportExcel(queryDto, response);
    }
}
