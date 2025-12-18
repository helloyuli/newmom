package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelMessageRecordBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelMessageRecordMapper;
import com.cnatii.mom.pdm.service.ModelMessageRecordService;
import com.cnatii.mom.pdm.vo.input.ModelMessageRecordPostVo;
import com.cnatii.mom.pdm.vo.input.ModelMessageRecordPutVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageRecordGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageRecordQueryVo;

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
 * 款式消息记录表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelMessageRecord")
@Tag(name = "款式消息记录表")
public class ModelMessageRecordController {
    @Resource
    private ModelMessageRecordBiz biz;

    @Resource
    private ModelMessageRecordService service;

    /**
     * 添加一级消息
     *
     * @param postModelMessageRecordVo 后模型消息记录vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/addParentMessage")
    @Operation(summary = "添加一级消息")
    public RestResult<String> addParentMessage(@RequestBody @Valid ModelMessageRecordPostVo postModelMessageRecordVo) {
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
    public RestResult<String> addSonMessage(@RequestBody @Valid ModelMessageRecordPostVo postModelMessageRecordVo) {
        ModelMessageRecordAddDto addDto = ModelMessageRecordMapper.INSTANCE.postVo2Dto(postModelMessageRecordVo);
        service.addSonMessage(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 删除款式消息记录表
     *
     * @param putVo 款式消息记录表
     * @return 删除结果
     */
    @PostMapping("/deleteSonMessage")
    @Operation(summary = "删除子消息")
    public RestResult<String> deleteSonMessage(@RequestBody ModelMessageRecordPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 删除父消息
     *
     * @param putVo 输入vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/deleteParentMessage")
    @Operation(summary = "删除父消息")
    public RestResult<String> deleteParentMessage(@RequestBody @Valid ModelMessageRecordPostVo putVo) {
        if (StrUtil.isBlank(putVo.getPid())) {
            return RestResult.fail("参数异常");
        }
        service.removeParentMessage(putVo.getPid());
        return RestResult.success("删除成功");
    }


    /**
     * 分页查询款式消息记录表列表
     *
     * @param queryModelMessageRecordVo 查询款式消息记录表vo
     * @return 款式消息记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式消息记录表列表")
    public RestResult<List<ModelMessageRecordGetVo>> queryPage(@RequestBody @Valid ModelMessageRecordQueryVo queryModelMessageRecordVo) {

        //1、信息转换处理
        ModelMessageRecordQueryDto queryModelMessageRecordDto = ModelMessageRecordMapper.INSTANCE.queryVo2Dto(queryModelMessageRecordVo);

        //2、查询处理
        PageInfo<ModelMessageRecordViewDto> pageInfo = biz.queryModelMessageRecordPage(queryModelMessageRecordDto);

        List<ModelMessageRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMessageRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式消息记录表列表（不分页）
     *
     * @param queryModelMessageRecordVo 查询款式消息记录表vo
     * @return 款式消息记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式消息记录表列表")
    public RestResult<List<ModelMessageRecordGetVo>> queryList(@RequestBody @Valid ModelMessageRecordQueryVo queryModelMessageRecordVo) {

        //1、信息转换处理
        ModelMessageRecordQueryDto queryModelMessageRecordDto = ModelMessageRecordMapper.INSTANCE.queryVo2Dto(queryModelMessageRecordVo);

        //2、查询处理
        List<ModelMessageRecord> viewDtoList = biz.queryList(queryModelMessageRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelMessageRecordGetVo> getVoList = ModelMessageRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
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
