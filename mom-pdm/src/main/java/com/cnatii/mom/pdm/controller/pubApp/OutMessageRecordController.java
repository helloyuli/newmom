package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.R;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.cnatii.mom.pdm.mapper.ModelMessageConsumptionMapper;
import com.cnatii.mom.pdm.mapper.ModelMessageRecordMapper;
import com.cnatii.mom.pdm.service.ModelMessageConsumptionService;
import com.cnatii.mom.pdm.service.ModelMessageRecordService;
import com.cnatii.mom.pdm.vo.input.ModelMessageConsumptionPutVo;
import com.cnatii.mom.pdm.vo.input.ModelMessageRecordPostVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageRecordGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageConsumptionQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageRecordQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式消息记录表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/modelMessageRecord")
@Tag(name = "APP-款式消息记录表")
public class OutMessageRecordController {

    @Resource
    private ModelMessageRecordService service;

    @Resource
    private ModelMessageConsumptionService modelMessageConsumptionService;


    /**
     * 查询我的交互消息
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelMessageConsumptionGetVo }>>
     */
    @PostMapping("/queryMyMessageList")
    @Operation(summary = "查询我的交互消息")
    public RestResult<List<ModelMessageConsumptionGetVo>> queryMyMessageList(@RequestBody @Valid ModelMessageConsumptionQueryVo queryVo){
        ModelMessageConsumptionQueryDto queryDto = ModelMessageConsumptionMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelMessageConsumptionViewDto> modelMessageConsumptionViewDtoList = modelMessageConsumptionService.queryMyMessageList(queryDto);
        if (CollUtil.isEmpty(modelMessageConsumptionViewDtoList)){
            return RestResult.success(null);
        }
        return RestResult.success(ModelMessageConsumptionMapper.INSTANCE.viewDtoList2Vo(modelMessageConsumptionViewDtoList));
    }


    /**
     * 查询我的消息详情
     *
     * @param pid pid
     * @return {@link RestResult }<{@link ModelMessageRecordGetVo }>
     */
    @GetMapping("/queryMyMessageDetail/{pid}")
    @Operation(summary = "查询我的消息详情")
    public RestResult<ModelMessageRecordGetVo> queryMyMessageDetail(@PathVariable("pid")String pid){
        ModelMessageRecordViewDto modelMessageRecordViewDto = modelMessageConsumptionService.queryMyMessageDetail(pid);
        if (modelMessageRecordViewDto == null) {
            return RestResult.success(null);
        }
        return RestResult.success(ModelMessageRecordMapper.INSTANCE.viewDto2Vo(modelMessageRecordViewDto));
    }

    /**
     * 添加一级消息
     *
     * @param postModelMessageRecordVo 后模型消息记录vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/addParentMessage")
    @Operation(summary = "添加一级消息")
    public RestResult<String> addParentMessage(@RequestBody @Valid ModelMessageRecordPostVo postModelMessageRecordVo){
        ModelMessageRecordAddDto addDto = ModelMessageRecordMapper.INSTANCE.postVo2Dto(postModelMessageRecordVo);
        service.addParentMessage(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 添加二级消息
     *
     * @param postModelMessageRecordVo 后模型消息记录vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/addSonMessage")
    @Operation(summary = "添加二级消息")
    public RestResult<String> addSonMessage(@RequestBody @Valid ModelMessageRecordPostVo postModelMessageRecordVo){
        ModelMessageRecordAddDto addDto = ModelMessageRecordMapper.INSTANCE.postVo2Dto(postModelMessageRecordVo);
        service.addSonMessage(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 消息已读
     *
     * @param putVo 后模型消息记录vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/alreadyRead")
    @Operation(summary = "消息已读")
    public RestResult<String> alreadyRead(@RequestBody @Valid ModelMessageConsumptionPutVo putVo){
        service.alreadyRead(putVo.getId());
        return RestResult.success("修改状态成功");
    }

    /**
     * 消息已读
     *
     * @param putVo 后模型消息记录vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/deleteMessage")
    @Operation(summary = "消息删除")
    public RestResult<String> deleteMessage(@RequestBody @Valid ModelMessageConsumptionPutVo putVo){
        service.deleteMessage(putVo.getId());
        return RestResult.success("删除成功");
    }



    /**
     * 查询消息列表(带层级)
     *
     * @param queryModelMessageRecordVo 查询款式消息记录表vo
     * @return 款式消息记录表列表
     */
    @PostMapping("/queryMessageList")
    @Operation(summary = "查询消息列表(带层级)")
    public RestResult<List<ModelMessageRecordGetVo>> queryMessageList(@RequestBody @Valid ModelMessageRecordQueryVo queryModelMessageRecordVo) {

        //1、信息转换处理
        ModelMessageRecordQueryDto queryModelMessageRecordDto = ModelMessageRecordMapper.INSTANCE.queryVo2Dto(queryModelMessageRecordVo);

        //2、查询处理
        List<ModelMessageRecordViewDto> messageList = service.queryMessageList(queryModelMessageRecordDto);

        if (CollUtil.isEmpty(messageList)) {
            return RestResult.success(null);
        }
        List<ModelMessageRecordGetVo> getVoList = ModelMessageRecordMapper.INSTANCE.viewDtoList2Vo(messageList);
        return RestResult.success(getVoList);
    }
}
