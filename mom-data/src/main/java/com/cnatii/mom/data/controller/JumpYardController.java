package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.data.biz.JumpYardBiz;
import com.cnatii.mom.data.mapper.JumpYardMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.JumpYardService;
import com.cnatii.mom.data.vo.input.JumpYardPostVo;
import com.cnatii.mom.data.vo.input.JumpYardPutVo;
import com.cnatii.mom.data.vo.input.JumpYardSettingPostVo;
import com.cnatii.mom.data.vo.output.JumpYardGetVo;
import com.cnatii.mom.data.vo.output.JumpYardSettingGetVo;
import com.cnatii.mom.data.vo.query.JumpYardQueryVo;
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
 * 跳码配置主表 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/jump-yard")
@Tag(name = "跳码配置")
public class JumpYardController {

    @Resource
    private JumpYardBiz jumpYardBiz;
    @Resource
    private JumpYardService yardService;


    /**
     * 生成跳码配置主表
     *
     * @param postJumpYardVo 生成跳码配置主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增跳码配置")
    public RestResult<String> add(@RequestBody @Valid JumpYardPostVo postJumpYardVo) {
        JumpYardAddDto addDto = JumpYardMapper.INSTANCE.postVo2Dto(postJumpYardVo);

        Boolean addFlg = yardService.saveYard(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/setting")
    @Operation(summary = "跳码配置基础码保存")
    public RestResult<String> settingSave(@RequestBody @Valid JumpYardSettingPostVo settingPostVo) {

        Boolean addFlg = yardService.settingSave(settingPostVo);

        return addFlg ? RestResult.success("配置成功") : RestResult.fail("修改失败");
    }

    @GetMapping("/setting/{jumpYardId}")
    @Operation(summary = "跳码配置基础码查询(新增/编辑跳码基础配置)")
    public RestResult<JumpYardSettingGetVo> settingQuery(@PathVariable("jumpYardId") String jumpYardId) {

        JumpYardSettingGetVo detailGetVo = yardService.settingQuery(jumpYardId);

        return RestResult.success(detailGetVo);
    }


    /**
     * 更新跳码配置主表
     *
     * @param putJumpYardVo 更新跳码配置主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新跳码配置（启用/禁用）")
    public RestResult<String> update(@RequestBody @Valid JumpYardPutVo putJumpYardVo) {

        Boolean updateFlg = yardService.updateYard(putJumpYardVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除跳码配置主表
     *
     * @param id 跳码配置主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除跳码配置")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = yardService.deleteYard(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询跳码配置主表列表
     *
     * @param queryJumpYardVo 查询跳码配置主表vo
     * @return 跳码配置主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询跳码配置")
    public RestResult<List<JumpYardGetVo>> queryPage(@RequestBody @Valid JumpYardQueryVo queryJumpYardVo) {

        //1、信息转换处理
        DataJumpYardQueryDto queryJumpYardDto = JumpYardMapper.INSTANCE.queryVo2Dto(queryJumpYardVo);

        //2、查询处理
        PageInfo<DataJumpYardViewDto> pageInfo = jumpYardBiz.queryJumpYardPage(queryJumpYardDto);

        List<JumpYardGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = JumpYardMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询跳码配置主表详情
     *
     * @param id 跳码配置主表ID
     * @return 跳码配置主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "查询跳码配置详情")
    public RestResult<JumpYardGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        JumpYardGetVo jumpYardGetVo = yardService.queryYardDById(id);

        return RestResult.success(jumpYardGetVo);
    }

}
