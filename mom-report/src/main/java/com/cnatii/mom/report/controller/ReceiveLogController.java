package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.ReceiveLogMapper;
import com.cnatii.mom.report.service.ReceiveLogService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 领裁日志 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/receiveLog")
@Tag(name = "领裁日志")
public class ReceiveLogController {
    @Resource
    private ReceiveLogService service;
    @Resource
    private ReceiveLogBiz biz;


    /**
     * 新增
     *
     * @param vo 生成品牌表vo
     * @return 新增结果
     */
    @PostMapping("/add")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid ReceiveLogViewDto vo) {
        Boolean addFlg = service.add(vo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 修改领裁日志
     *
     * @param dto 修改数据
     * @return 列表
     */
    @PostMapping("/modify")
    @Operation(summary = "修改领裁日志")
    public RestResult<String> modify(@RequestBody @Valid ReceiveLogViewDto dto) {
        service.modify(dto);
        return RestResult.success("修改成功");
    }

    /**
     * 导入领裁日志
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importData")
    @Operation(summary = "导入领裁日志")
    public RestResult<String> importData(@RequestParam("file") MultipartFile file) {
        return RestResult.success(service.importData(file));
    }

    /**
     * 导出领裁数据
     *
     * @param param 查询vo
     */
    @PostMapping("/export")
    @Operation(summary = "导出领裁数据")
    public void export(@RequestBody @Valid ReceiveLogQueryDto param, HttpServletResponse response) {
        service.export(param, response);
    }


    /**
     * 查询领裁日志
     *
     * @param queryDto 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "查询领裁日志")
    public RestResult<List<ReceiveLogViewDto>> queryPage(@RequestBody @Valid ReceiveLogQueryDto queryDto) {
        //2、查询处理
        PageInfo<ReceiveLogViewDto> pageInfo = service.queryReceiveLogPage(queryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new CheckedException("该查询条件查找不到数据");
        }
        List<ReceiveLogViewDto> list = pageInfo.getList();
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<TotalVO> totalNum = new ArrayList<>();
        if (StringUtils.isNotEmpty(queryDto.getArticleNo()) || queryDto.getReceiveDate() != null) {
            Integer count = biz.queryReceiveCount(queryDto);
            totalNum.add(TotalVO.builder().title("领裁总计").number(String.valueOf(count)).build());
        }
        return RestResult.success(list, page, totalNum);
    }


    /**
     * 查询领裁日志
     *
     * @param queryDto 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询领裁日志")
    public RestResult<List<ReceiveLogViewDto>> queryList(@RequestBody @Valid ReceiveLogQueryDto queryDto) {
        //2、查询处理
        List<ReceiveLog> receiveLogList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(receiveLogList)){
            return null;
        }
        List<ReceiveLogViewDto> receiveLogViewDtos = ReceiveLogMapper.INSTANCE.entityList2ViewList(receiveLogList);
        return RestResult.success(receiveLogViewDtos);
    }

}
