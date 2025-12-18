package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.QualityTestTypeBiz;
import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.QualityTestTypeMapper;
import com.cnatii.mom.crop.service.QualityTestTypeService;
import com.cnatii.mom.crop.vo.input.QualityTestTypePostVo;
import com.cnatii.mom.crop.vo.input.QualityTestTypePutVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.QualityTestTypeQueryVo;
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
 * 质检分类 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/qualityTestType")
@Tag(name = "质检分类")
public class QualityTestTypeController {

    private final QualityTestTypeBiz biz;

    private final QualityTestTypeService service;

    @Autowired(required = false)
    public QualityTestTypeController(QualityTestTypeBiz biz, QualityTestTypeService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成质检分类
     *
     * @param postQualityTestTypeVo 生成质检分类vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增质检分类")
    public RestResult<String> add(@RequestBody @Valid QualityTestTypePostVo postQualityTestTypeVo) {
        log.info("QualityTestTypeController#add,请求参数信息为postQualityTestTypeVo:{}" , JsonUtils.toJsonString(postQualityTestTypeVo));

        // 1、新增处理
        QualityTestTypeAddDto addDto = QualityTestTypeMapper.INSTANCE.postVo2Dto(postQualityTestTypeVo);


        Boolean addFlg = service.createQualityTestType(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新质检分类
     *
     * @param putQualityTestTypeVo 更新质检分类vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新质检分类")
    public RestResult<String> update(@RequestBody @Valid QualityTestTypePutVo putQualityTestTypeVo) {
        log.info("QualityTestTypeController#update,请求参数信息为putQualityTestTypeVo:{}" , JsonUtils.toJsonString(putQualityTestTypeVo));

        // 1、更新处理
        QualityTestTypeModifyDto modifyDto = QualityTestTypeMapper.INSTANCE.putVo2Dto(putQualityTestTypeVo);


        Boolean updateFlg = service.updateQualityTestType(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除质检分类
     *
     * @param id 质检分类Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除质检分类")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("QualityTestTypeController#delete,请求参数信息为id:{}" , id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询质检分类列表
     *
     * @param queryQualityTestTypeVo 查询质检分类vo
     * @return 质检分类列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询质检分类列表")
    public RestResult<List<QualityTestTypeGetVo>> queryPage(@RequestBody @Valid QualityTestTypeQueryVo queryQualityTestTypeVo) {
        log.info("QualityTestTypeController#queryPage,请求参数信息为queryQualityTestTypeVo:{}" , JsonUtils.toJsonString(queryQualityTestTypeVo));

        //1、信息转换处理
        QualityTestTypeQueryDto queryQualityTestTypeDto = QualityTestTypeMapper.INSTANCE.queryVo2Dto(queryQualityTestTypeVo);

        //2、校验租户

        //3、查询处理
        PageInfo<QualityTestTypeViewDto> pageInfo = biz.queryQualityTestTypePage(queryQualityTestTypeDto);

        List<QualityTestTypeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = QualityTestTypeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询质检分类列表（不分页）
     *
     * @param queryQualityTestTypeVo 查询质检分类vo
     * @return 质检分类列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询质检分类列表")
    public RestResult<List<QualityTestTypeGetVo>> queryList(@RequestBody @Valid QualityTestTypeQueryVo queryQualityTestTypeVo) {
        log.info("QualityTestTypeController#queryList,请求参数信息为queryQualityTestTypeVo:{}" , JsonUtils.toJsonString(queryQualityTestTypeVo));

        //1、信息转换处理
        QualityTestTypeQueryDto queryQualityTestTypeDto = QualityTestTypeMapper.INSTANCE.queryVo2Dto(queryQualityTestTypeVo);

        //2、校验租户

        //3、查询处理
        List<QualityTestType> viewDtoList = service.queryList(queryQualityTestTypeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestTypeGetVo> getVoList = QualityTestTypeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询质检分类详情
     *
     * @param id 质检分类ID
     * @return 质检分类信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据质检分类ID查询质检分类详情")
    public RestResult<QualityTestTypeGetVo> queryById(@PathVariable String id) {
        log.info("QualityTestTypeController#queryById,请求参数信息为id:{}" , id);

        //1、查询处理
        QualityTestType viewQualityTestTypeDto = biz.queryById(id);
        if (viewQualityTestTypeDto == null) {
            return RestResult.success(null);
        }

        QualityTestTypeGetVo getQualityTestTypeVo = QualityTestTypeMapper.INSTANCE.entity2Vo(viewQualityTestTypeDto);
        return RestResult.success(getQualityTestTypeVo);
    }

}
