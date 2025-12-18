package com.cnatii.mom.product.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.TransferTimeRuleBiz;
import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.cnatii.mom.product.entity.TransferTimeRule;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.TransferTimeRuleMapper;
import com.cnatii.mom.product.service.TransferTimeRuleService;
import com.cnatii.mom.product.vo.input.TransferTimeRulePostVo;
import com.cnatii.mom.product.vo.input.TransferTimeRulePutVo;
import com.cnatii.mom.product.vo.output.TransferTimeRuleGetVo;
import com.cnatii.mom.product.vo.query.TransferTimeRuleQueryVo;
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
 * 转款时间规则 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/transfer-time-rule")
@Tag(name = "转款时间规则")
public class TransferTimeRuleController {

    private final TransferTimeRuleBiz biz;

    private final TransferTimeRuleService service;

    @Autowired(required = false)
    public TransferTimeRuleController(TransferTimeRuleBiz biz, TransferTimeRuleService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成转款时间规则
     *
     * @param postTransferTimeRuleVo 生成转款时间规则vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增转款时间规则")
    public RestResult<String> add(@RequestBody @Valid TransferTimeRulePostVo postTransferTimeRuleVo) {

        // 1、新增处理
        TransferTimeRuleAddDto addDto = TransferTimeRuleMapper.INSTANCE.postVo2Dto(postTransferTimeRuleVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新转款时间规则
     *
     * @param putTransferTimeRuleVo 更新转款时间规则vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新转款时间规则")
    public RestResult<String> update(@RequestBody @Valid TransferTimeRulePutVo putTransferTimeRuleVo) {

        // 1、更新处理
        TransferTimeRuleModifyDto modifyDto = TransferTimeRuleMapper.INSTANCE.putVo2Dto(putTransferTimeRuleVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除转款时间规则
     *
     * @param id 转款时间规则Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除转款时间规则")
    public RestResult<String> delete(@PathVariable String id) {
        UpdateWrapper<TransferTimeRule> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", id);
        wrapper.set("del_flag", 1);
        return biz.update(wrapper) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询转款时间规则列表
     *
     * @param queryTransferTimeRuleVo 查询转款时间规则vo
     * @return 转款时间规则列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询转款时间规则列表")
    public RestResult<List<TransferTimeRuleGetVo>> queryPage(@RequestBody @Valid TransferTimeRuleQueryVo queryTransferTimeRuleVo) {

        //1、信息转换处理
        TransferTimeRuleQueryDto queryTransferTimeRuleDto = TransferTimeRuleMapper.INSTANCE.queryVo2Dto(queryTransferTimeRuleVo);

        //2、查询处理
        PageInfo<TransferTimeRuleViewDto> pageInfo = service.queryTransferTimeRulePage(queryTransferTimeRuleDto);

        List<TransferTimeRuleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TransferTimeRuleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询转款时间规则列表（不分页）
     *
     * @param queryTransferTimeRuleVo 查询转款时间规则vo
     * @return 转款时间规则列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询转款时间规则列表")
    public RestResult<List<TransferTimeRuleGetVo>> queryList(@RequestBody @Valid TransferTimeRuleQueryVo queryTransferTimeRuleVo) {

        //1、信息转换处理
        TransferTimeRuleQueryDto queryTransferTimeRuleDto = TransferTimeRuleMapper.INSTANCE.queryVo2Dto(queryTransferTimeRuleVo);

        //2、查询处理
        List<TransferTimeRule> viewDtoList = biz.queryList(queryTransferTimeRuleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TransferTimeRuleGetVo> getVoList = TransferTimeRuleMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询转款时间规则详情
     *
     * @param id 转款时间规则ID
     * @return 转款时间规则信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据转款时间规则ID查询转款时间规则详情")
    public RestResult<TransferTimeRuleGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        TransferTimeRule viewTransferTimeRuleDto = biz.queryById(id);
        if (viewTransferTimeRuleDto == null) {
            return RestResult.success(null);
        }

        TransferTimeRuleGetVo getTransferTimeRuleVo = TransferTimeRuleMapper.INSTANCE.entity2Vo(viewTransferTimeRuleDto);
        return RestResult.success(getTransferTimeRuleVo);
    }

}
