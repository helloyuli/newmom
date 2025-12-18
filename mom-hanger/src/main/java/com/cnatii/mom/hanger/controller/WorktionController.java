package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerWorktionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerWorktionViewDto;
import com.cnatii.mom.hanger.biz.WorktionBiz;
import com.cnatii.mom.hanger.entity.Worktion;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.WorktionMapper;
import com.cnatii.mom.hanger.service.WorktionService;
import com.cnatii.mom.hanger.vo.input.WorktionPostVo;
import com.cnatii.mom.hanger.vo.input.WorktionPutVo;
import com.cnatii.mom.hanger.vo.output.WorktionGetVo;
import com.cnatii.mom.hanger.vo.query.WorktionQueryVo;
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
import java.util.Objects;
import java.util.Optional;

/**
 * <p>
 * 吊挂工位管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/worktion")
@Tag(name = "吊挂工位管理")
public class WorktionController {

    private final WorktionBiz biz;

    private final WorktionService service;

    @Autowired(required = false)
    public WorktionController(WorktionBiz biz, WorktionService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成吊挂工位管理
     *
     * @param postWorktionVo 生成吊挂工位管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂工位管理")
    public RestResult<String> add(@RequestBody @Valid WorktionPostVo postWorktionVo) {
        log.info("WorktionController#add,请求参数信息为postWorktionVo:{}", JsonUtils.toJsonString(postWorktionVo));

        // 1、校验吊挂工位是否重复
        HangerWorktionQueryDto queryDto = HangerWorktionQueryDto.builder()
                .eqWorktionCode(postWorktionVo.getWorktionCode())
                .build();
        // 根据条件查询对应的工位信息
        Worktion worktion = biz.queryByModel(queryDto);

        if (Optional.ofNullable(worktion).isPresent()) {
            return RestResult.fail("吊挂工位编号已经存在");
        }

        // 将postWorktionVo转为HangerWorktionAddDto,并存储到数据库中
        HangerWorktionAddDto addDto = WorktionMapper.INSTANCE.postVo2Dto(postWorktionVo);

        // 调用业务逻辑,进行新增操作
        Boolean addFlg = service.add(addDto);

        // 根据新增操作的结果,返回不同的 RestResult
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂工位管理
     *
     * @param putWorktionVo 更新吊挂工位管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂工位管理")
    public RestResult<String> update(@RequestBody @Valid WorktionPutVo putWorktionVo) {
        log.info("WorktionController#update,请求参数信息为putWorktionVo:{}", JsonUtils.toJsonString(putWorktionVo));

        // 1、校验吊挂工位是否重复
        HangerWorktionQueryDto queryDto = HangerWorktionQueryDto.builder()
                .eqWorktionCode(putWorktionVo.getWorktionCode())
                .build();

        // 根据条件查询对应的工位信息
        Worktion worktion = biz.queryByModel(queryDto);

        if (Optional.ofNullable(worktion).isPresent() && !Objects.equals(putWorktionVo.getId(), worktion.getId())) {
            return RestResult.fail("吊挂工位编号已经存在");
        }

        // 将putWorktionVo转为HangerWorktionModifyDto,并赋值给modifyDto
        HangerWorktionModifyDto modifyDto = WorktionMapper.INSTANCE.putVo2Dto(putWorktionVo);

        // 2.调用服务的更新方法,传入 modifyDto作为参数
        Boolean updateFlg = service.update(modifyDto);

        // 根据updateFlg的值,返回不同的RestResult结果
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂工位管理
     *
     * @param id 吊挂工位管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂工位管理")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("WorktionController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂工位管理列表
     *
     * @param queryWorktionVo 查询吊挂工位管理vo
     * @return 吊挂工位管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂工位管理列表")
    public RestResult<List<WorktionGetVo>> queryPage(@RequestBody @Valid WorktionQueryVo queryWorktionVo) {
        log.info("WorktionController#queryPage,请求参数信息为queryWorktionVo:{}", JsonUtils.toJsonString(queryWorktionVo));

        //1、信息转换处理
        HangerWorktionQueryDto queryWorktionDto = WorktionMapper.INSTANCE.queryVo2Dto(queryWorktionVo);

        //2、查询处理
        PageInfo<HangerWorktionViewDto> pageInfo = biz.queryWorktionPage(queryWorktionDto);

        List<WorktionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WorktionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂工位管理列表（不分页）
     *
     * @param queryWorktionVo 查询吊挂工位管理vo
     * @return 吊挂工位管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂工位管理列表")
    public RestResult<List<WorktionGetVo>> queryList(@RequestBody @Valid WorktionQueryVo queryWorktionVo) {
        log.info("WorktionController#queryList,请求参数信息为queryWorktionVo:{}", JsonUtils.toJsonString(queryWorktionVo));

        //1、信息转换处理
        HangerWorktionQueryDto queryWorktionDto = WorktionMapper.INSTANCE.queryVo2Dto(queryWorktionVo);

        //2、查询处理
        List<Worktion> viewDtoList = biz.queryList(queryWorktionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorktionGetVo> getVoList = WorktionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂工位管理详情
     *
     * @param id 吊挂工位管理ID
     * @return 吊挂工位管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂工位管理ID查询吊挂工位管理详情")
    public RestResult<WorktionGetVo> queryById(@PathVariable String id) {
        log.info("WorktionController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Worktion viewWorktionDto = biz.queryById(id);
        if (viewWorktionDto == null) {
            return RestResult.success(null);
        }

        WorktionGetVo getWorktionVo = WorktionMapper.INSTANCE.entity2Vo(viewWorktionDto);
        return RestResult.success(getWorktionVo);
    }

}
