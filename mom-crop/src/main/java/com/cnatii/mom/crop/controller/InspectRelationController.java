package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InspectRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectRelationViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.InspectRelationBiz;
import com.cnatii.mom.crop.entity.InspectRelation;
import com.cnatii.mom.crop.mapper.InspectRelationMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.vo.input.InspectRelationPostVo;
import com.cnatii.mom.crop.vo.input.InspectRelationPutVo;
import com.cnatii.mom.crop.vo.output.InspectRelationGetVo;
import com.cnatii.mom.crop.vo.query.InspectRelationQueryVo;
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
 * 裁剪检验关联表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/inspect-relation")
@Tag(name = "裁剪检验关联表")
public class InspectRelationController {

    private final InspectRelationBiz biz;

    @Autowired(required = false)
    public InspectRelationController(InspectRelationBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成裁剪检验关联表
     *
     * @param postInspectRelationVo 生成裁剪检验关联表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪检验关联表")
    public RestResult<String> add(@RequestBody @Valid InspectRelationPostVo postInspectRelationVo) {
        log.info("InspectRelationController#add,请求参数信息为postInspectRelationVo:{}", JsonUtils.toJsonString(postInspectRelationVo));

        // 1、新增处理
        InspectRelationAddDto addDto = InspectRelationMapper.INSTANCE.postVo2Dto(postInspectRelationVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪检验关联表
     *
     * @param putInspectRelationVo 更新裁剪检验关联表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪检验关联表")
    public RestResult<String> update(@RequestBody @Valid InspectRelationPutVo putInspectRelationVo) {
        log.info("InspectRelationController#update,请求参数信息为putInspectRelationVo:{}", JsonUtils.toJsonString(putInspectRelationVo));

        // 1、更新处理
        InspectRelationModifyDto modifyDto = InspectRelationMapper.INSTANCE.putVo2Dto(putInspectRelationVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪检验关联表
     *
     * @param id 裁剪检验关联表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪检验关联表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("InspectRelationController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪检验关联表列表
     *
     * @param queryInspectRelationVo 查询裁剪检验关联表vo
     * @return 裁剪检验关联表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪检验关联表列表")
    public RestResult<List<InspectRelationGetVo>> queryPage(@RequestBody @Valid InspectRelationQueryVo queryInspectRelationVo) {
        log.info("InspectRelationController#queryPage,请求参数信息为queryInspectRelationVo:{}", JsonUtils.toJsonString(queryInspectRelationVo));

        //1、信息转换处理
        InspectRelationQueryDto queryInspectRelationDto = InspectRelationMapper.INSTANCE.queryVo2Dto(queryInspectRelationVo);

        //2、校验租户

        //3、查询处理
        PageInfo<InspectRelationViewDto> pageInfo = biz.queryInspectRelationPage(queryInspectRelationDto);

        List<InspectRelationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InspectRelationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪检验关联表列表（不分页）
     *
     * @param queryInspectRelationVo 查询裁剪检验关联表vo
     * @return 裁剪检验关联表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪检验关联表列表")
    public RestResult<List<InspectRelationGetVo>> queryList(@RequestBody @Valid InspectRelationQueryVo queryInspectRelationVo) {
        log.info("InspectRelationController#queryList,请求参数信息为queryInspectRelationVo:{}", JsonUtils.toJsonString(queryInspectRelationVo));

        //1、信息转换处理
        InspectRelationQueryDto queryInspectRelationDto = InspectRelationMapper.INSTANCE.queryVo2Dto(queryInspectRelationVo);

        //2、校验租户

        //3、查询处理
        List<InspectRelation> viewDtoList = biz.queryList(queryInspectRelationDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InspectRelationGetVo> getVoList = InspectRelationMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪检验关联表详情
     *
     * @param id 裁剪检验关联表ID
     * @return 裁剪检验关联表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪检验关联表ID查询裁剪检验关联表详情")
    public RestResult<InspectRelationGetVo> queryById(@PathVariable String id) {
        log.info("InspectRelationController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        InspectRelation viewInspectRelationDto = biz.queryById(id);
        if (viewInspectRelationDto == null) {
            return RestResult.success(null);
        }

        InspectRelationGetVo getInspectRelationVo = InspectRelationMapper.INSTANCE.entity2Vo(viewInspectRelationDto);
        return RestResult.success(getInspectRelationVo);
    }

}
