package com.cnatii.mom.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.system.biz.MessageBiz;
import com.cnatii.mom.system.mapper.MessageMapper;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.MessageService;
import com.cnatii.mom.system.vo.input.MessagePostVo;
import com.cnatii.mom.system.vo.input.MessagePutVo;
import com.cnatii.mom.system.vo.output.MessageGetVo;
import com.cnatii.mom.system.vo.query.MessageQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 消息通知表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/message")
@Tag(name = "消息通知表")
public class MessageController {

    @Resource
    private MessageBiz biz;

    @Resource
    private MessageService service;

    /**
     * 生成消息通知表
     *
     * @param postMessageVo 生成消息通知表vo
     * @return 新增结果
     */
    @PostMapping("/createNotice")
    @Operation(summary = "新增消息通知表")
    @RepeatSubmit
    public RestResult<String> createNotice(@RequestBody @Valid MessagePostVo postMessageVo) {
        MessageAddDto addDto = MessageMapper.INSTANCE.postVo2Dto(postMessageVo);
        service.createNotice(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 通知消息撤回
     *
     * @param putMessageVo 生成消息通知表vo
     * @return 新增结果
     */
    @PostMapping("/reCall")
    @Operation(summary = "通知消息撤回")
    @RepeatSubmit
    public RestResult<String> reCall(@RequestBody @Valid MessagePutVo putMessageVo){
        MessageModifyDto modifyDto = MessageMapper.INSTANCE.putVo2Dto(putMessageVo);
        Boolean modifyFlg = service.reCall(modifyDto);
        return modifyFlg ? RestResult.success("撤回成功") : RestResult.fail("撤回失败");
    }


    /**
     * 删除消息通知表
     *
     * @param putMessageVo 参数类
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除消息")
    @RepeatSubmit
    public RestResult<String> delete(@RequestBody @Valid MessagePutVo putMessageVo) {

        Boolean deleteFlg = biz.delete(putMessageVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除
     *
     * @param queryMessageVo 查询消息vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchDelete")
    @Operation(summary = "批量删除消息")
    @RepeatSubmit
    public RestResult<String> batchDelete(@RequestBody @Valid MessageQueryVo queryMessageVo){
        if (CollUtil.isEmpty(queryMessageVo.getIdList())) {
            return RestResult.fail("请选择要删除的数据");
        }
        Boolean deleteFlag = service.batchDelete(queryMessageVo.getIdList());
        return deleteFlag ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }



    /**
     * 分页查询消息通知表列表
     *
     * @param queryMessageVo 查询消息通知表vo
     * @return 消息通知表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询消息通知表列表")
    public RestResult<List<MessageGetVo>> queryPage(@RequestBody @Valid MessageQueryVo queryMessageVo) {

        //1、信息转换处理
        MessageQueryDto queryMessageDto = MessageMapper.INSTANCE.queryVo2Dto(queryMessageVo);

        //2、查询处理
        PageInfo<MessageViewDto> pageInfo = service.queryPage(queryMessageDto);

        List<MessageGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MessageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询消息通知表列表（不分页）
     *
     * @param queryMessageVo 查询消息通知表vo
     * @return 消息通知表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询消息通知表列表")
    public RestResult<List<MessageGetVo>> queryList(@RequestBody @Valid MessageQueryVo queryMessageVo) {

        //1、信息转换处理
        MessageQueryDto queryMessageDto = MessageMapper.INSTANCE.queryVo2Dto(queryMessageVo);

        //2、查询处理
        List<MessageViewDto> viewDtoList = service.queryList(queryMessageDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MessageGetVo> getVoList = MessageMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询消息通知表详情
     *
     * @param id 消息通知表ID
     * @return 消息通知表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据消息通知表ID查询消息通知表详情")
    public RestResult<MessageGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MessageViewDto messageViewDto = service.queryById(id);
        if (messageViewDto == null) {
            return RestResult.success(null);
        }

        MessageGetVo getMessageVo = MessageMapper.INSTANCE.viewDto2Vo(messageViewDto);
        return RestResult.success(getMessageVo);
    }
}
