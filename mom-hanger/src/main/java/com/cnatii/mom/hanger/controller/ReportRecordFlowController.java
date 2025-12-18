package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ReportRecordFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReportRecordFlowViewDto;
import com.cnatii.mom.hanger.biz.ReportRecordFlowBiz;
import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ReportRecordFlowMapper;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowPostVo;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowPutVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowGetVo;
import com.cnatii.mom.hanger.vo.query.ReportRecordFlowQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/report-record-flow")
@Tag(name = "线外单件流报工表")
public class ReportRecordFlowController {

    private final ReportRecordFlowBiz biz;

    @Autowired(required = false)
    public ReportRecordFlowController(ReportRecordFlowBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成线外单件流报工表
     *
     * @param postReportRecordFlowVo 生成线外单件流报工表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外单件流报工表")
    public RestResult<String> add(@RequestBody @Valid ReportRecordFlowPostVo postReportRecordFlowVo) {

        // 1、新增处理
        ReportRecordFlowAddDto addDto = ReportRecordFlowMapper.INSTANCE.postVo2Dto(postReportRecordFlowVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新线外单件流报工表
     *
     * @param putReportRecordFlowVo 更新线外单件流报工表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线外单件流报工表")
    public RestResult<String> update(@RequestBody @Valid ReportRecordFlowPutVo putReportRecordFlowVo) {

        // 1、更新处理
        ReportRecordFlowModifyDto modifyDto = ReportRecordFlowMapper.INSTANCE.putVo2Dto(putReportRecordFlowVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除线外单件流报工表
     *
     * @param id 线外单件流报工表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除线外单件流报工表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询线外单件流报工表列表
     *
     * @param queryReportRecordFlowVo 查询线外单件流报工表vo
     * @return 线外单件流报工表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线外单件流报工表列表")
    public RestResult<List<ReportRecordFlowGetVo>> queryPage(@RequestBody @Valid ReportRecordFlowQueryVo queryReportRecordFlowVo) {

        //1、信息转换处理
        ReportRecordFlowQueryDto queryReportRecordFlowDto = ReportRecordFlowMapper.INSTANCE.queryVo2Dto(queryReportRecordFlowVo);

        //2、查询处理
        PageInfo<ReportRecordFlowViewDto> pageInfo = biz.queryReportRecordFlowPage(queryReportRecordFlowDto);

        List<ReportRecordFlowGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportRecordFlowMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询线外单件流报工表列表（不分页）
     *
     * @param queryReportRecordFlowVo 查询线外单件流报工表vo
     * @return 线外单件流报工表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询线外单件流报工表列表")
    public RestResult<List<ReportRecordFlowGetVo>> queryList(@RequestBody @Valid ReportRecordFlowQueryVo queryReportRecordFlowVo) {

        //1、信息转换处理
        ReportRecordFlowQueryDto queryReportRecordFlowDto = ReportRecordFlowMapper.INSTANCE.queryVo2Dto(queryReportRecordFlowVo);

        //2、查询处理
        List<ReportRecordFlow> viewDtoList = biz.queryList(queryReportRecordFlowDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportRecordFlowGetVo> getVoList = ReportRecordFlowMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询线外单件流报工表详情
     *
     * @param id 线外单件流报工表ID
     * @return 线外单件流报工表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线外单件流报工表ID查询线外单件流报工表详情")
    public RestResult<ReportRecordFlowGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ReportRecordFlow viewReportRecordFlowDto = biz.queryById(id);
        if (viewReportRecordFlowDto == null) {
            return RestResult.success(null);
        }

        ReportRecordFlowGetVo getReportRecordFlowVo = ReportRecordFlowMapper.INSTANCE.entity2Vo(viewReportRecordFlowDto);
        return RestResult.success(getReportRecordFlowVo);
    }

}
