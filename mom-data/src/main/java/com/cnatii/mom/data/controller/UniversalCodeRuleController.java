package com.cnatii.mom.data.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.UniversalCodeRuleAddDto;
import com.cnatii.mom.common.data.dto.modify.UniversalCodeRuleModifyDto;
import com.cnatii.mom.common.data.dto.query.UniversalCodeRuleQueryDto;
import com.cnatii.mom.common.data.dto.view.UniversalCodeRuleViewDto;
import com.cnatii.mom.data.biz.UniversalCodeRuleBiz;
import com.cnatii.mom.data.entity.UniversalCodeRule;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.UniversalCodeRuleMapper;
import com.cnatii.mom.data.vo.input.UniversalCodeRulePostVo;
import com.cnatii.mom.data.vo.input.UniversalCodeRulePutVo;
import com.cnatii.mom.data.vo.output.UniversalCodeRuleGetVo;
import com.cnatii.mom.data.vo.query.UniversalCodeRuleQueryVo;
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

/**
 * <p>
 * 通用代码生成规则 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/universal-code-rule")
@Tag(name = "通用代码生成规则")
public class UniversalCodeRuleController {

    private final UniversalCodeRuleBiz biz;

    @Autowired(required = false)
    public UniversalCodeRuleController(UniversalCodeRuleBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成通用代码生成规则
     *
     * @param postUniversalCodeRuleVo 生成通用代码生成规则vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增通用代码生成规则")
    public RestResult<String> add(@RequestBody @Valid UniversalCodeRulePostVo postUniversalCodeRuleVo) {

        // 1、新增处理
        UniversalCodeRuleAddDto addDto = UniversalCodeRuleMapper.INSTANCE.postVo2Dto(postUniversalCodeRuleVo);
        if (biz.count(new LambdaQueryWrapper<UniversalCodeRule>().eq(UniversalCodeRule::getCode, addDto.getCode())) > 0) {
            return RestResult.fail("编码规则已存在");
        }
        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新通用代码生成规则
     *
     * @param putUniversalCodeRuleVo 更新通用代码生成规则vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新通用代码生成规则")
    public RestResult<String> update(@RequestBody @Valid UniversalCodeRulePutVo putUniversalCodeRuleVo) {

        // 1、更新处理
        UniversalCodeRuleModifyDto modifyDto = UniversalCodeRuleMapper.INSTANCE.putVo2Dto(putUniversalCodeRuleVo);
        if (biz.count(new LambdaQueryWrapper<UniversalCodeRule>()
                .ne(UniversalCodeRule::getId, modifyDto.getId())
                .eq(UniversalCodeRule::getCode, modifyDto.getCode())) > 0) {
            return RestResult.fail("编码规则已存在");
        }
        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除通用代码生成规则
     *
     * @param id 通用代码生成规则Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除通用代码生成规则")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询通用代码生成规则列表
     *
     * @param queryUniversalCodeRuleVo 查询通用代码生成规则vo
     * @return 通用代码生成规则列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询通用代码生成规则列表")
    public RestResult<List<UniversalCodeRuleGetVo>> queryPage(@RequestBody @Valid UniversalCodeRuleQueryVo queryUniversalCodeRuleVo) {

        //1、信息转换处理
        UniversalCodeRuleQueryDto queryUniversalCodeRuleDto = UniversalCodeRuleMapper.INSTANCE.queryVo2Dto(queryUniversalCodeRuleVo);

        //2、查询处理
        PageInfo<UniversalCodeRuleViewDto> pageInfo = biz.queryUniversalCodeRulePage(queryUniversalCodeRuleDto);

        List<UniversalCodeRuleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UniversalCodeRuleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
