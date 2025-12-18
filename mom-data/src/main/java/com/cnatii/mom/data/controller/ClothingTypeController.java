package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.ClothingTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.ClothingTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.ClothingTypeBiz;
import com.cnatii.mom.data.entity.ClothingType;
import com.cnatii.mom.data.mapper.ClothingTypeMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.vo.input.ClothingTypePostVo;
import com.cnatii.mom.data.vo.input.ClothingTypePutVo;
import com.cnatii.mom.data.vo.output.ClothingTypeGetVo;
import com.cnatii.mom.data.vo.output.Column;
import com.cnatii.mom.data.vo.query.ClothingTypeQueryVo;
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
 * 针布类别 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/clothing-type")
@Tag(name = "针布类别")
public class ClothingTypeController {

    private final ClothingTypeBiz biz;

    @Autowired(required = false)
    public ClothingTypeController(ClothingTypeBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成针布类别
     *
     * @param postClothingTypeVo 生成针布类别vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增针布类别")
    public RestResult<String> add(@RequestBody @Valid ClothingTypePostVo postClothingTypeVo) {
        log.info("ClothingTypeController#add,请求参数信息为postClothingTypeVo:{}", JsonUtils.toJsonString(postClothingTypeVo));

        // 1、新增处理
        ClothingTypeAddDto addDto = ClothingTypeMapper.INSTANCE.postVo2Dto(postClothingTypeVo);

        ClothingType clothingType = biz.queryByModel(ClothingTypeQueryDto.builder().eqCode(addDto.getCode()).build());
        if (ObjectUtil.isNotEmpty(clothingType)){
            throw new ServiceException(clothingType.getCode()+"不能重复");
        }

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新针布类别
     *
     * @param putClothingTypeVo 更新针布类别vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新针布类别")
    public RestResult<String> update(@RequestBody @Valid ClothingTypePutVo putClothingTypeVo) {
        log.info("ClothingTypeController#update,请求参数信息为putClothingTypeVo:{}", JsonUtils.toJsonString(putClothingTypeVo));

        // 1、更新处理
        ClothingTypeModifyDto modifyDto = ClothingTypeMapper.INSTANCE.putVo2Dto(putClothingTypeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除针布类别
     *
     * @param id 针布类别Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除针布类别")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ClothingTypeController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询针布类别列表
     *
     * @param queryClothingTypeVo 查询针布类别vo
     * @return 针布类别列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询针布类别列表")
    public RestResult<List<ClothingTypeGetVo>> queryPage(@RequestBody @Valid ClothingTypeQueryVo queryClothingTypeVo) {
        log.info("ClothingTypeController#queryPage,请求参数信息为queryClothingTypeVo:{}", JsonUtils.toJsonString(queryClothingTypeVo));

        //1、信息转换处理
        ClothingTypeQueryDto queryClothingTypeDto = ClothingTypeMapper.INSTANCE.queryVo2Dto(queryClothingTypeVo);

        //2、查询处理
        PageInfo<ClothingTypeViewDto> pageInfo = biz.queryClothingTypePage(queryClothingTypeDto);

        List<ClothingTypeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ClothingTypeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询针布类别列表（不分页）
     *
     * @param queryClothingTypeVo 查询针布类别vo
     * @return 针布类别列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询针布类别列表")
    public RestResult<List<ClothingTypeGetVo>> queryList(@RequestBody @Valid ClothingTypeQueryVo queryClothingTypeVo) {
        log.info("ClothingTypeController#queryList,请求参数信息为queryClothingTypeVo:{}", JsonUtils.toJsonString(queryClothingTypeVo));

        //1、信息转换处理
        ClothingTypeQueryDto queryClothingTypeDto = ClothingTypeMapper.INSTANCE.queryVo2Dto(queryClothingTypeVo);

        //2、查询处理
        List<ClothingType> viewDtoList = biz.queryList(queryClothingTypeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ClothingTypeGetVo> getVoList = ClothingTypeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询针布类别详情
     *
     * @param id 针布类别ID
     * @return 针布类别信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据针布类别ID查询针布类别详情")
    public RestResult<ClothingTypeGetVo> queryById(@PathVariable String id) {
        log.info("ClothingTypeController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ClothingType viewClothingTypeDto = biz.queryById(id);
        if (viewClothingTypeDto == null) {
            return RestResult.success(null);
        }

        ClothingTypeGetVo getClothingTypeVo = ClothingTypeMapper.INSTANCE.entity2Vo(viewClothingTypeDto);
        return RestResult.success(getClothingTypeVo);
    }


    @PostMapping("/option")
    @Operation(summary = "下拉选项")
    public RestResult<List<Column>> option() {

        List<Column> columns = new ArrayList<>();
        //1、查询处理
        List<ClothingType> clothingTypes =  biz.list();

        if (CollectionUtil.isNotEmpty(clothingTypes)){
            clothingTypes.stream().forEach(clothingType -> {
                columns.add(Column.builder().code(clothingType.getId()).name(clothingType.getName()).build());
            });
        }

        return RestResult.success(columns);
    }

}
