package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.NodeOperationRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.NodeOperationRecordViewDto;
import com.cnatii.mom.pdm.biz.NodeOperationRecordBiz;
import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.cnatii.mom.pdm.mapper.NodeOperationRecordMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.NodeOperationRecordService;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPostVo;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPutVo;
import com.cnatii.mom.pdm.vo.output.NodeOperationRecordGetVo;
import com.cnatii.mom.pdm.vo.query.NodeOperationRecordQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/node-operation-record")
@RequiredArgsConstructor
@Tag(name = "打样任务-色组节点操作记录")
public class OutNodeOperationRecordController {

    private final NodeOperationRecordBiz biz;
    private final NodeOperationRecordService service;


    /**
     * 生成打样任务-色组节点操作记录
     *
     * @param postNodeOperationRecordVo 生成打样任务-色组节点操作记录vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增打样任务-色组节点操作记录")
    public RestResult<String> add(@RequestBody @Valid NodeOperationRecordPostVo postNodeOperationRecordVo) {

        //改为任务代办提交对应的货号，这里废弃了
        return RestResult.success("新增成功");
//
//        // 1、新增处理
//        NodeOperationRecordAddDto addDto = NodeOperationRecordMapper.INSTANCE.postVo2Dto(postNodeOperationRecordVo);
//
//        Boolean addFlg = service.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/queryWaitColorList")
    @Operation(summary = "查询等待确认按钮")
    public RestResult<List<JSONObject>> queryWaitColorList(@RequestBody NodeOperationRecordQueryVo queryVo) {

        //1、信息转换处理
        return RestResult.success(service.queryWaitColorList(queryVo));
    }

}
