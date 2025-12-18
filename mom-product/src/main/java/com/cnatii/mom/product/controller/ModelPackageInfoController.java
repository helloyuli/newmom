package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPackageInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPackageInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPackageInfoViewDto;
import com.cnatii.mom.product.biz.ModelPackageInfoBiz;
import com.cnatii.mom.product.entity.ModelPackageInfo;
import com.cnatii.mom.product.mapper.ModelPackageInfoMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.input.ModelPackageInfoPostVo;
import com.cnatii.mom.product.vo.input.ModelPackageInfoPutVo;
import com.cnatii.mom.product.vo.output.ModelPackageInfoGetVo;
import com.cnatii.mom.product.vo.query.ModelPackageInfoQueryVo;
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
 * 款式包装表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-package-info")
@Tag(name = "款式包装表")
public class ModelPackageInfoController {

    @Resource
    private ModelPackageInfoBiz biz;


    /**
     * 生成款式包装表
     *
     * @param postModelPackageInfoVo 生成款式包装表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式包装表")
    public RestResult<String> add(@RequestBody @Valid ModelPackageInfoPostVo postModelPackageInfoVo) {

        // 1、新增处理
        ModelPackageInfoAddDto addDto = ModelPackageInfoMapper.INSTANCE.postVo2Dto(postModelPackageInfoVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式包装表
     *
     * @param putModelPackageInfoVo 更新款式包装表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式包装表")
    public RestResult<String> update(@RequestBody @Valid ModelPackageInfoPutVo putModelPackageInfoVo) {

        // 1、更新处理
        ModelPackageInfoModifyDto modifyDto = ModelPackageInfoMapper.INSTANCE.putVo2Dto(putModelPackageInfoVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式包装表
     *
     * @param id 款式包装表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式包装表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式包装表列表
     *
     * @param queryModelPackageInfoVo 查询款式包装表vo
     * @return 款式包装表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式包装表列表")
    public RestResult<List<ModelPackageInfoGetVo>> queryPage(@RequestBody @Valid ModelPackageInfoQueryVo queryModelPackageInfoVo) {

        //1、信息转换处理
        ModelPackageInfoQueryDto queryModelPackageInfoDto = ModelPackageInfoMapper.INSTANCE.queryVo2Dto(queryModelPackageInfoVo);

        //2、查询处理
        PageInfo<ModelPackageInfoViewDto> pageInfo = biz.queryModelPackageInfoPage(queryModelPackageInfoDto);

        List<ModelPackageInfoGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPackageInfoMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式包装表列表（不分页）
     *
     * @param queryModelPackageInfoVo 查询款式包装表vo
     * @return 款式包装表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式包装表列表")
    public RestResult<List<ModelPackageInfoGetVo>> queryList(@RequestBody @Valid ModelPackageInfoQueryVo queryModelPackageInfoVo) {

        //1、信息转换处理
        ModelPackageInfoQueryDto queryModelPackageInfoDto = ModelPackageInfoMapper.INSTANCE.queryVo2Dto(queryModelPackageInfoVo);

        //2、查询处理
        List<ModelPackageInfo> viewDtoList = biz.queryList(queryModelPackageInfoDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelPackageInfoGetVo> getVoList = ModelPackageInfoMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式包装表详情
     *
     * @param id 款式包装表ID
     * @return 款式包装表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式包装表ID查询款式包装表详情")
    public RestResult<ModelPackageInfoGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelPackageInfo viewModelPackageInfoDto = biz.queryById(id);
        if (viewModelPackageInfoDto == null) {
            return RestResult.success(null);
        }

        ModelPackageInfoGetVo getModelPackageInfoVo = ModelPackageInfoMapper.INSTANCE.entity2Vo(viewModelPackageInfoDto);
        return RestResult.success(getModelPackageInfoVo);
    }

}
