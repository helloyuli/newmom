package com.cnatii.mom.system.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.pdm.client.ModelMessageConsumptionClient;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.system.mapper.MessageConsumptionMapper;
import com.cnatii.mom.system.service.MessageConsumptionService;
import com.cnatii.mom.system.vo.input.MessageConsumptionPutVo;
import com.cnatii.mom.system.vo.input.MessagePutVo;
import com.cnatii.mom.system.vo.output.MessageConsumptionGetVo;
import com.cnatii.mom.system.vo.query.MessageConsumptionQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 消息通知控制器
 *
 * @author WangY
 * @date 2024/07/04
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/modelMessage")
@Tag(name = "APP-消息通知")
public class OutMessageController {


    @Resource
    private MessageConsumptionBiz biz;


    @Resource
    private MessageConsumptionService service;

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
     * 查询未读数量
     *
     * @return {@link RestResult }<{@link List }<{@link MessageConsumptionGetVo }>>
     */
    @PostMapping("/queryNoReadNum")
    @Operation(summary = "查询未读数量")
    public RestResult<List<MessageConsumptionGetVo>> queryNoReadNum() {
        List<MessageConsumptionViewDto> viewDtoList = service.queryNoReadNum();
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MessageConsumptionGetVo> getVoList = MessageConsumptionMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
