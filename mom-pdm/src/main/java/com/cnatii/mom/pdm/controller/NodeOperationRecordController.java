package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.NodeOperationRecordBiz;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.NodeOperationRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.NodeOperationRecordViewDto;
import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.NodeOperationRecordMapper;
import com.cnatii.mom.pdm.service.NodeOperationRecordService;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPostVo;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPutVo;
import com.cnatii.mom.pdm.vo.output.NodeOperationRecordGetVo;
import com.cnatii.mom.pdm.vo.query.NodeOperationRecordQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 打样任务-色组节点操作记录 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/node-operation-record")
@Tag(name = "打样任务-色组节点操作记录")
public class NodeOperationRecordController {

    private final NodeOperationRecordBiz biz;
    private final NodeOperationRecordService service;

    @Autowired(required = false)
    public NodeOperationRecordController(NodeOperationRecordBiz biz, NodeOperationRecordService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成打样任务-色组节点操作记录
     *
     * @param postNodeOperationRecordVo 生成打样任务-色组节点操作记录vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增打样任务-色组节点操作记录")
    public RestResult<String> add(@RequestBody @Valid NodeOperationRecordPostVo postNodeOperationRecordVo) {

        // 1、新增处理
        NodeOperationRecordAddDto addDto = NodeOperationRecordMapper.INSTANCE.postVo2Dto(postNodeOperationRecordVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新打样任务-色组节点操作记录
     *
     * @param putNodeOperationRecordVo 更新打样任务-色组节点操作记录vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新打样任务-色组节点操作记录")
    public RestResult<String> update(@RequestBody @Valid NodeOperationRecordPutVo putNodeOperationRecordVo) {

        // 1、更新处理
        NodeOperationRecordModifyDto modifyDto = NodeOperationRecordMapper.INSTANCE.putVo2Dto(putNodeOperationRecordVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除打样任务-色组节点操作记录
     *
     * @param id 打样任务-色组节点操作记录Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除打样任务-色组节点操作记录")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询打样任务-色组节点操作记录列表
     *
     * @param queryNodeOperationRecordVo 查询打样任务-色组节点操作记录vo
     * @return 打样任务-色组节点操作记录列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询打样任务-色组节点操作记录列表")
    public RestResult<List<NodeOperationRecordGetVo>> queryPage(@RequestBody @Valid NodeOperationRecordQueryVo queryNodeOperationRecordVo) {

        //1、信息转换处理
        NodeOperationRecordQueryDto queryNodeOperationRecordDto = NodeOperationRecordMapper.INSTANCE.queryVo2Dto(queryNodeOperationRecordVo);

        //2、查询处理
        PageInfo<NodeOperationRecordViewDto> pageInfo = biz.queryNodeOperationRecordPage(queryNodeOperationRecordDto);

        List<NodeOperationRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = NodeOperationRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询打样任务-色组节点操作记录列表（不分页）
     *
     * @param queryNodeOperationRecordVo 查询打样任务-色组节点操作记录vo
     * @return 打样任务-色组节点操作记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询打样任务-色组节点操作记录列表")
    public RestResult<List<NodeOperationRecordGetVo>> queryList(@RequestBody @Valid NodeOperationRecordQueryVo queryNodeOperationRecordVo) {

        //1、信息转换处理
        NodeOperationRecordQueryDto queryNodeOperationRecordDto = NodeOperationRecordMapper.INSTANCE.queryVo2Dto(queryNodeOperationRecordVo);

        //2、查询处理
        List<NodeOperationRecord> viewDtoList = biz.queryList(queryNodeOperationRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<NodeOperationRecordGetVo> getVoList = NodeOperationRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询打样任务-色组节点操作记录详情
     *
     * @param id 打样任务-色组节点操作记录ID
     * @return 打样任务-色组节点操作记录信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据打样任务-色组节点操作记录ID查询打样任务-色组节点操作记录详情")
    public RestResult<NodeOperationRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        NodeOperationRecord viewNodeOperationRecordDto = biz.queryById(id);
        if (viewNodeOperationRecordDto == null) {
            return RestResult.success(null);
        }

        NodeOperationRecordGetVo getNodeOperationRecordVo = NodeOperationRecordMapper.INSTANCE.entity2Vo(viewNodeOperationRecordDto);
        return RestResult.success(getNodeOperationRecordVo);
    }





    @PostMapping("/queryWaitColorList")
    @Operation(summary = "查询等待确认按钮")
    public RestResult<List<JSONObject>> queryWaitColorList(@RequestBody NodeOperationRecordQueryVo queryVo) {

        //1、信息转换处理
        return RestResult.success(service.queryWaitColorList(queryVo));
    }

}
