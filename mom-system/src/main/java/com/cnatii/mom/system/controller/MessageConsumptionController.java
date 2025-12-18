package com.cnatii.mom.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.mapper.MessageConsumptionMapper;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.MessageConsumptionService;
import com.cnatii.mom.system.vo.input.MessageConsumptionPutVo;
import com.cnatii.mom.system.vo.input.MessagePutVo;
import com.cnatii.mom.system.vo.output.MessageConsumptionGetVo;
import com.cnatii.mom.system.vo.query.MessageConsumptionQueryVo;

import com.cnatii.mom.system.vo.query.MessageQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 消息消费表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/messageConsumption")
@Tag(name = "消息消费表")
public class MessageConsumptionController {

    @Resource
    private MessageConsumptionBiz biz;

    @Resource
    private MessageConsumptionService service;


    /**
     * 查询我消息
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link MessageConsumptionGetVo }>>
     */
    @PostMapping("/queryMyMessage")
    @Operation(summary = "查询我的消息")
    public RestResult<List<MessageConsumptionGetVo>> queryMyMessage(@RequestBody MessageConsumptionQueryVo queryVo) {
        MessageConsumptionQueryDto queryDto = MessageConsumptionMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+status,-createTime");
        List<MessageConsumptionViewDto> viewDtoList = service.queryMyMessage(queryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MessageConsumptionGetVo> getVoList = MessageConsumptionMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询消息页面
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link MessageConsumptionGetVo }>>
     */
    @PostMapping("/queryMessagePage")
    @Operation(summary = "查询我的消息(分页)")
    public RestResult<List<MessageConsumptionGetVo>> queryMessagePage(@RequestBody MessageConsumptionQueryVo queryVo) {
        //1、信息转换处理
        MessageConsumptionQueryDto queryDto = MessageConsumptionMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setConsumerId(LoginHelper.getUserId());
        queryDto.setSortColumn("+status,-createTime");
        //2、查询处理
        PageInfo<MessageConsumptionViewDto> pageInfo = service.queryMyMessagePage(queryDto);

        List<MessageConsumptionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MessageConsumptionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 标记已读
     *
     * @param putMessageVo 查询消息vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/pointRead")
    @Operation(summary = "标记已读")
    @RepeatSubmit
    public RestResult<String> pointRead(@RequestBody @Valid MessageConsumptionPutVo putMessageVo) {
        MessageConsumptionModifyDto modifyDto = MessageConsumptionMapper.INSTANCE.putVo2Dto(putMessageVo);
        Boolean pointFlag = service.pointRead(modifyDto);
        return pointFlag ? RestResult.success("标记成功") : RestResult.fail("标记失败");
    }

    /**
     * 标记已读
     *
     * @param queryMessageVo 查询消息vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchPointRead")
    @Operation(summary = "批量标记已读")
    @RepeatSubmit
    public RestResult<String> batchPointRead(@RequestBody @Valid MessageQueryVo queryMessageVo) {
        if (CollUtil.isEmpty(queryMessageVo.getIdList())) {
            return RestResult.fail("请选择要标记的数据");
        }
        Boolean pointFlag = service.batchPointRead(queryMessageVo.getIdList());
        return pointFlag ? RestResult.success("标记成功") : RestResult.fail("标记失败");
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
    public RestResult<String> batchDelete(@RequestBody @Valid MessageQueryVo queryMessageVo) {
        if (CollUtil.isEmpty(queryMessageVo.getIdList())) {
            return RestResult.fail("请选择要删除的数据");
        }
        boolean deleteFlag = biz.remove(new LambdaQueryWrapper<MessageConsumption>().in(MessageConsumption::getId, queryMessageVo.getIdList()));
        return deleteFlag ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


}
