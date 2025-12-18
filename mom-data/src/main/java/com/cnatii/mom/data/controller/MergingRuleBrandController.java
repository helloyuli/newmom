package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.MergingRuleBrandBiz;
import com.cnatii.mom.data.mapper.MergingRuleBrandMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.MergingRuleBrandService;
import com.cnatii.mom.data.vo.input.MergingRuleBrandPostVo;
import com.cnatii.mom.data.vo.input.MergingRuleBrandPutVo;
import com.cnatii.mom.data.vo.output.MergingRuleBrandGetVo;
import com.cnatii.mom.data.vo.query.MergingRuleBrandQueryVo;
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
 * 合并规则品牌表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/merging-rule-brand")
@Tag(name = "合并规则品牌表")
public class MergingRuleBrandController {

    private final MergingRuleBrandBiz biz;
    private final MergingRuleBrandService service;

    @Autowired(required = false)
    public MergingRuleBrandController(MergingRuleBrandBiz biz, MergingRuleBrandService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成合并规则品牌表
     *
     * @param postMergingRuleBrandVo 生成合并规则品牌表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增合并规则品牌表")
    public RestResult<String> add(@RequestBody @Valid MergingRuleBrandPostVo postMergingRuleBrandVo) {
        log.info("MergingRuleBrandController#add,请求参数信息为postMergingRuleBrandVo:{}", JsonUtils.toJsonString(postMergingRuleBrandVo));

        // 1、新增处理
        DataMergingRuleBrandAddDto addDto = MergingRuleBrandMapper.INSTANCE.postVo2Dto(postMergingRuleBrandVo);


        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新合并规则品牌表
     *
     * @param putMergingRuleBrandVo 更新合并规则品牌表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新合并规则品牌表")
    public RestResult<String> update(@RequestBody @Valid MergingRuleBrandPutVo putMergingRuleBrandVo) {
        log.info("MergingRuleBrandController#update,请求参数信息为putMergingRuleBrandVo:{}", JsonUtils.toJsonString(putMergingRuleBrandVo));

        // 1、更新处理
        DataMergingRuleBrandModifyDto modifyDto = MergingRuleBrandMapper.INSTANCE.putVo2Dto(putMergingRuleBrandVo);


        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除合并规则品牌表
     *
     * @param id 合并规则品牌表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除合并规则品牌表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MergingRuleBrandController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询合并规则品牌表列表
     *
     * @param queryMergingRuleBrandVo 查询合并规则品牌表vo
     * @return 合并规则品牌表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询合并规则品牌表列表")
    public RestResult<List<MergingRuleBrandGetVo>> queryPage(@RequestBody @Valid MergingRuleBrandQueryVo queryMergingRuleBrandVo) {
        log.info("MergingRuleBrandController#queryPage,请求参数信息为queryMergingRuleBrandVo:{}", JsonUtils.toJsonString(queryMergingRuleBrandVo));

        //1、信息转换处理
        DataMergingRuleBrandQueryDto queryMergingRuleBrandDto = MergingRuleBrandMapper.INSTANCE.queryVo2Dto(queryMergingRuleBrandVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataMergingRuleBrandViewDto> pageInfo = service.queryMergingRuleBrandPage(queryMergingRuleBrandDto);

        List<MergingRuleBrandGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MergingRuleBrandMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(f -> f.setMergingRuleBrandId(f.getId()));
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询合并规则品牌表列表（不分页）
     *
     * @param queryMergingRuleBrandVo 查询合并规则品牌表vo
     * @return 合并规则品牌表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询合并规则品牌表列表")
    public RestResult<List<MergingRuleBrandGetVo>> queryList(@RequestBody @Valid MergingRuleBrandQueryVo queryMergingRuleBrandVo) {
        log.info("MergingRuleBrandController#queryList,请求参数信息为queryMergingRuleBrandVo:{}", JsonUtils.toJsonString(queryMergingRuleBrandVo));

        //1、信息转换处理
        DataMergingRuleBrandQueryDto queryMergingRuleBrandDto = MergingRuleBrandMapper.INSTANCE.queryVo2Dto(queryMergingRuleBrandVo);

        //2、校验租户

        //3、查询处理
        List<DataMergingRuleBrandViewDto> viewDtoList = service.queryList(queryMergingRuleBrandDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MergingRuleBrandGetVo> getVoList = MergingRuleBrandMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
