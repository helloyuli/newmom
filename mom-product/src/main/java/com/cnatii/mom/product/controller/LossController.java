package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.LossAddDto;
import com.cnatii.mom.common.product.dto.modify.LossModifyDto;
import com.cnatii.mom.common.product.dto.query.LossQueryDto;
import com.cnatii.mom.common.product.dto.view.LossViewDto;
import com.cnatii.mom.product.biz.LossBiz;

import com.cnatii.mom.product.entity.Loss;
import com.cnatii.mom.product.mapper.LossMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.input.LossPostVo;
import com.cnatii.mom.product.vo.input.LossPutVo;
import com.cnatii.mom.product.vo.output.LossGetVo;
import com.cnatii.mom.product.vo.query.LossQueryVo;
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
 * 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/loss")
@Tag(name = "损耗规则")
public class LossController {

    private final LossBiz biz;

    @Autowired(required = false)
    public LossController(LossBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成
     *
     * @param postLossVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid LossPostVo postLossVo) {

        // 1、新增处理
        LossAddDto addDto = LossMapper.INSTANCE.postVo2Dto(postLossVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putLossVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid LossPutVo putLossVo) {

        // 1、更新处理
        LossModifyDto modifyDto = LossMapper.INSTANCE.putVo2Dto(putLossVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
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

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryLossVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<LossGetVo>> queryPage(@RequestBody @Valid LossQueryVo queryLossVo) {

        //1、信息转换处理
        LossQueryDto queryLossDto = LossMapper.INSTANCE.queryVo2Dto(queryLossVo);

        //2、查询处理
        PageInfo<LossViewDto> pageInfo = biz.queryLossPage(queryLossDto);

        List<LossGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LossMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryLossVo 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询列表")
    public RestResult<List<LossGetVo>> queryList(@RequestBody @Valid LossQueryVo queryLossVo) {

        //1、信息转换处理
        LossQueryDto queryLossDto = LossMapper.INSTANCE.queryVo2Dto(queryLossVo);

        //2、查询处理
        List<Loss> viewDtoList = biz.queryList(queryLossDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<LossGetVo> getVoList = LossMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询详情
     *
     * @param id ID
     * @return 信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据ID查询详情")
    public RestResult<LossGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Loss viewLossDto = biz.queryById(id);
        if (viewLossDto == null) {
            return RestResult.success(null);
        }

        LossGetVo getLossVo = LossMapper.INSTANCE.entity2Vo(viewLossDto);
        return RestResult.success(getLossVo);
    }

}
