package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.AttendanceRecordAddDto;
import com.cnatii.mom.common.report.dto.modify.AttendanceRecordModifyDto;
import com.cnatii.mom.common.report.dto.query.AttendanceRecordQueryDto;
import com.cnatii.mom.common.report.dto.view.AttendanceRecordViewDto;
import com.cnatii.mom.report.biz.AttendanceRecordBiz;
import com.cnatii.mom.report.entity.AttendanceRecord;
import com.cnatii.mom.report.mapper.AttendanceRecordMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.AttendanceRecordService;
import com.cnatii.mom.report.vo.input.AttendanceRecordPostVo;
import com.cnatii.mom.report.vo.input.AttendanceRecordPutVo;
import com.cnatii.mom.report.vo.output.AttendanceRecordGetVo;
import com.cnatii.mom.report.vo.query.AttendanceRecordQueryVo;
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
 * 人力考勤表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/attendance-record")
@Tag(name = "人力考勤表")
public class AttendanceRecordController {

    @Resource
    private AttendanceRecordBiz biz;

    @Resource
    private AttendanceRecordService service;

    /**
     * 生成人力考勤表
     *
     * @param postAttendanceRecordVo 生成人力考勤表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人力考勤表")
    public RestResult<String> add(@RequestBody @Valid AttendanceRecordPostVo postAttendanceRecordVo) {

        // 1、新增处理
        AttendanceRecordAddDto addDto = AttendanceRecordMapper.INSTANCE.postVo2Dto(postAttendanceRecordVo);
        addDto.setWorkNoName(addDto.getWorkNo() + addDto.getName());
        addDto.setImportDate(LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM"));
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人力考勤表
     *
     * @param putAttendanceRecordVo 更新人力考勤表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人力考勤表")
    public RestResult<String> update(@RequestBody @Valid AttendanceRecordPutVo putAttendanceRecordVo) {

        // 1、更新处理
        AttendanceRecordModifyDto modifyDto = AttendanceRecordMapper.INSTANCE.putVo2Dto(putAttendanceRecordVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 删除人力考勤表
     *
     * @param putVo 把vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除人力考勤表")
    public RestResult<String> delete(@RequestBody AttendanceRecordPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人力考勤表列表
     *
     * @param queryAttendanceRecordVo 查询人力考勤表vo
     * @return 人力考勤表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人力考勤表列表")
    public RestResult<List<AttendanceRecordGetVo>> queryPage(@RequestBody @Valid AttendanceRecordQueryVo queryAttendanceRecordVo) {

        //1、信息转换处理
        AttendanceRecordQueryDto queryAttendanceRecordDto = AttendanceRecordMapper.INSTANCE.queryVo2Dto(queryAttendanceRecordVo);
        queryAttendanceRecordDto.setSortColumn("+sortNumber");
        //2、查询处理
        PageInfo<AttendanceRecordViewDto> pageInfo = biz.queryAttendanceRecordPage(queryAttendanceRecordDto);

        List<AttendanceRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AttendanceRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人力考勤表列表（不分页）
     *
     * @param queryAttendanceRecordVo 查询人力考勤表vo
     * @return 人力考勤表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人力考勤表列表")
    public RestResult<List<AttendanceRecordGetVo>> queryList(@RequestBody @Valid AttendanceRecordQueryVo queryAttendanceRecordVo) {

        //1、信息转换处理
        AttendanceRecordQueryDto queryAttendanceRecordDto = AttendanceRecordMapper.INSTANCE.queryVo2Dto(queryAttendanceRecordVo);

        //2、查询处理
        List<AttendanceRecord> viewDtoList = biz.queryList(queryAttendanceRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AttendanceRecordGetVo> getVoList = AttendanceRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人力考勤表详情
     *
     * @param id 人力考勤表ID
     * @return 人力考勤表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人力考勤表ID查询人力考勤表详情")
    public RestResult<AttendanceRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AttendanceRecord viewAttendanceRecordDto = biz.queryById(id);
        if (viewAttendanceRecordDto == null) {
            return RestResult.success(null);
        }

        AttendanceRecordGetVo getAttendanceRecordVo = AttendanceRecordMapper.INSTANCE.entity2Vo(viewAttendanceRecordDto);
        return RestResult.success(getAttendanceRecordVo);
    }


    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "人力考勤表导入表格")
    public RestResult<String> importExcel(@RequestPart("file")MultipartFile file,
                                          @RequestParam("importDate")String importDate){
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
    @Operation(summary = "人力考勤表导出表格")
    public void exportExcel(@RequestBody AttendanceRecordQueryVo queryVo, HttpServletResponse response){
        AttendanceRecordQueryDto queryDto = AttendanceRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+sortNumber");
        service.exportExcel(queryDto,response);
    }

}
