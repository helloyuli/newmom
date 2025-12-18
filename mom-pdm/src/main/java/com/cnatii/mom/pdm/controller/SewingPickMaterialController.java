package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SewingPickMaterialBiz;
import com.cnatii.mom.common.pdm.dto.add.SewingPickMaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SewingPickMaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SewingPickMaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SewingPickMaterialViewDto;
import com.cnatii.mom.pdm.entity.SewingPickMaterial;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SewingPickMaterialMapper;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPutVo;
import com.cnatii.mom.pdm.vo.output.SewingPickMaterialGetVo;
import com.cnatii.mom.pdm.vo.query.SewingPickMaterialQueryVo;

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
 * 领料缝制表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sewing-pick-material")
@Tag(name = "领料缝制表")
public class SewingPickMaterialController {

    private final SewingPickMaterialBiz biz;

    @Autowired(required = false)
    public SewingPickMaterialController(SewingPickMaterialBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成领料缝制表
     *
     * @param postSewingPickMaterialVo 生成领料缝制表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增领料缝制表")
    public RestResult<String> add(@RequestBody @Valid SewingPickMaterialPostVo postSewingPickMaterialVo) {

        // 1、新增处理
        SewingPickMaterialAddDto addDto = SewingPickMaterialMapper.INSTANCE.postVo2Dto(postSewingPickMaterialVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新领料缝制表
     *
     * @param putSewingPickMaterialVo 更新领料缝制表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新领料缝制表")
    public RestResult<String> update(@RequestBody @Valid SewingPickMaterialPutVo putSewingPickMaterialVo) {

        // 1、更新处理
        SewingPickMaterialModifyDto modifyDto = SewingPickMaterialMapper.INSTANCE.putVo2Dto(putSewingPickMaterialVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除领料缝制表
     *
     * @param id 领料缝制表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除领料缝制表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询领料缝制表列表
     *
     * @param querySewingPickMaterialVo 查询领料缝制表vo
     * @return 领料缝制表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询领料缝制表列表")
    public RestResult<List<SewingPickMaterialGetVo>> queryPage(@RequestBody @Valid SewingPickMaterialQueryVo querySewingPickMaterialVo) {

        //1、信息转换处理
        SewingPickMaterialQueryDto querySewingPickMaterialDto = SewingPickMaterialMapper.INSTANCE.queryVo2Dto(querySewingPickMaterialVo);

        //2、查询处理
        PageInfo<SewingPickMaterialViewDto> pageInfo = biz.querySewingPickMaterialPage(querySewingPickMaterialDto);

        List<SewingPickMaterialGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SewingPickMaterialMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询领料缝制表列表（不分页）
     *
     * @param querySewingPickMaterialVo 查询领料缝制表vo
     * @return 领料缝制表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询领料缝制表列表")
    public RestResult<List<SewingPickMaterialGetVo>> queryList(@RequestBody @Valid SewingPickMaterialQueryVo querySewingPickMaterialVo) {

        //1、信息转换处理
        SewingPickMaterialQueryDto querySewingPickMaterialDto = SewingPickMaterialMapper.INSTANCE.queryVo2Dto(querySewingPickMaterialVo);

        //2、查询处理
        List<SewingPickMaterial> viewDtoList = biz.queryList(querySewingPickMaterialDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SewingPickMaterialGetVo> getVoList = SewingPickMaterialMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询领料缝制表详情
     *
     * @param id 领料缝制表ID
     * @return 领料缝制表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据领料缝制表ID查询领料缝制表详情")
    public RestResult<SewingPickMaterialGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SewingPickMaterial viewSewingPickMaterialDto = biz.queryById(id);
        if (viewSewingPickMaterialDto == null) {
            return RestResult.success(null);
        }

        SewingPickMaterialGetVo getSewingPickMaterialVo = SewingPickMaterialMapper.INSTANCE.entity2Vo(viewSewingPickMaterialDto);
        return RestResult.success(getSewingPickMaterialVo);
    }

}
