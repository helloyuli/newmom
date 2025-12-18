package com.cnatii.mom.data.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.BasicInfoConfigBiz;
import com.cnatii.mom.data.dao.BasicInfoConfigDao;
import com.cnatii.mom.data.entity.BasicInfoConfig;
import com.cnatii.mom.data.mapper.BasicInfoConfigMapper;
import com.cnatii.mom.data.vo.output.BasicInfoConfigTreeVo;
import com.cnatii.mom.data.vo.query.BasicInfoConfigQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/basicInfoConfig")
@Tag(name = "基础信息配置")
public class BasicInfoConfigController {

    @Resource
    private BasicInfoConfigBiz biz;
    @Resource
    private BasicInfoConfigDao dao;

    /**
     * 添加
     *
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增基础信息配置")
    public RestResult<String> add(@RequestBody @Valid BasicInfoConfigDto dto) {
        // 1、新增处理
        BasicInfoConfig entity = BasicInfoConfigMapper.INSTANCE.viewDto2Entity(dto);
        if (CommonStringUtils.isBlank(entity.getCode())) {
            return RestResult.error("编码不能为空");
        }
        if ("tree".equals(entity.getCode()) && CommonStringUtils.isBlank(entity.getName())) {
            return RestResult.error("名称不能为空");
        }
        if (StringUtils.isBlank(entity.getParentId()) || "0".equals(entity.getParentId())) {
            if (biz.count(new LambdaQueryWrapper<BasicInfoConfig>()
                    .eq(BasicInfoConfig::getParentId, entity.getParentId())
                    .eq(BasicInfoConfig::getCode, entity.getCode())) > 0) {
                return RestResult.error("父类编码不可重复");
            }
        }
        biz.save(entity);
        return RestResult.success("新增成功");
    }

    /**
     * 更新基础信息配置
     *
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新基础信息配置")
    public RestResult<String> update(@RequestBody @Valid BasicInfoConfigDto dto) {
        // 1、新增处理
        BasicInfoConfig entity = BasicInfoConfigMapper.INSTANCE.viewDto2Entity(dto);
        biz.updateById(entity);
        return RestResult.success("更新成功");
    }


    /**
     * 删除基础信息配置
     *
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除基础信息配置")
    public RestResult<String> delete(@PathVariable String id) {
        boolean deleteFlg = biz.removeById(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 查询列表树
     */
    @GetMapping("/queryTreeList")
    @Operation(summary = "根据条件查询基础信息配置")
    public RestResult<List<BasicInfoConfigTreeVo>> queryTreeList() {
        //3、查询处理
        List<BasicInfoConfig> basicInfoConfigs = biz.list(new LambdaQueryWrapper<BasicInfoConfig>().eq(BasicInfoConfig::getType, "tree"));
        List<BasicInfoConfigTreeVo> getVoList = BasicInfoConfigMapper.INSTANCE.entityList2ViewTreeList(basicInfoConfigs);
        for (BasicInfoConfigTreeVo basicInfoConfigTreeVo : getVoList) {
            basicInfoConfigTreeVo.setChildren(new ArrayList<>());
            getVoList.stream().filter(s -> s.getParentId().equals(basicInfoConfigTreeVo.getId()))
                    .forEach(s -> basicInfoConfigTreeVo.getChildren().add(s));
        }
        getVoList = getVoList.stream().filter(s -> s.getParentId().equals("0")).toList();
        return RestResult.success(getVoList);
    }

    /**
     * 查询列表树
     */
    @PostMapping("/queryDetailList")
    @Operation(summary = "根据条件查询基础信息配置")
    public RestResult<List<BasicInfoConfigDto>> queryDetailList(@RequestBody BasicInfoConfigQueryVo queryVo) {
        List<BasicInfoConfig> basicInfoConfigs = dao.queryListByParentId(LoginHelper.getTenantId(), queryVo.getParentId());
        List<BasicInfoConfigDto> getVoList = BasicInfoConfigMapper.INSTANCE.entityList2ViewDtoList(basicInfoConfigs);
        return RestResult.success(getVoList);
    }

    /**
     * 查询列表树
     */
    @PostMapping("/queryDetailByCode")
    @Operation(summary = "根据条件查询基础信息配置")
    public RestResult<List<BasicInfoConfigDto>> queryDetailByCode(@RequestBody BasicInfoConfigQueryVo queryVo) {
        List<BasicInfoConfig> basicInfoConfigs = dao.queryListByParentCode(LoginHelper.getTenantId(), queryVo.getParentCode());
        List<BasicInfoConfigDto> getVoList = BasicInfoConfigMapper.INSTANCE.entityList2ViewDtoList(basicInfoConfigs);
        return RestResult.success(getVoList);
    }


}
