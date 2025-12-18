package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.mapper.MaterialClassifyMapper;
import com.cnatii.mom.data.service.MaterialClassifyService;
import com.cnatii.mom.data.vo.input.MaterialClassifyPostVo;
import com.cnatii.mom.data.vo.input.MaterialClassifyPutVo;
import com.cnatii.mom.data.vo.output.MaterialClassifyGetVo;
import com.cnatii.mom.data.vo.query.MaterialClassifyQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 面辅料分类 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/materialClassify")
@Tag(name = "面辅料分类")
public class MaterialClassifyController {

    private final MaterialClassifyBiz biz;

    private final MaterialClassifyService service;

    @Autowired(required = false)
    public MaterialClassifyController(MaterialClassifyBiz biz, MaterialClassifyService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 同步SAP面辅料分类数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    @Operation(summary = "同步SAP面辅料分类数据")
    public RestResult<String> sync() {
        service.syncSap();
        return RestResult.success("同步成功");
    }

    /**
     * 生成面辅料分类
     *
     * @param postMaterialClassifyVo 生成面辅料分类vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增面辅料分类")
    public RestResult<String> add(@RequestBody @Valid MaterialClassifyPostVo postMaterialClassifyVo) {
        log.info("MaterialClassifyController#add,请求参数信息为postMaterialClassifyVo:{}", JsonUtils.toJsonString(postMaterialClassifyVo));

        // 1、新增处理
        DataMaterialClassifyAddDto addDto = MaterialClassifyMapper.INSTANCE.postVo2Dto(postMaterialClassifyVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertMaterialClassify(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新面辅料分类
     *
     * @param putMaterialClassifyVo 更新面辅料分类vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新面辅料分类")
    public RestResult<String> update(@RequestBody @Valid MaterialClassifyPutVo putMaterialClassifyVo) {
        log.info("MaterialClassifyController#update,请求参数信息为putMaterialClassifyVo:{}", JsonUtils.toJsonString(putMaterialClassifyVo));

        // 1、更新处理
        DataMaterialClassifyModifyDto modifyDto = MaterialClassifyMapper.INSTANCE.putVo2Dto(putMaterialClassifyVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("MaterialClassifyController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.modifyMaterialClassify(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除面辅料分类
     *
     * @param id 面辅料分类Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除面辅料分类")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = service.deleteMaterialClassify(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询面辅料分类列表（不分页）
     *
     * @param queryMaterialClassifyVo 查询面辅料分类vo
     * @return 面辅料分类列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询面辅料分类列表")
    public RestResult<List<MaterialClassifyGetVo>> queryList(@RequestBody @Valid MaterialClassifyQueryVo queryMaterialClassifyVo) {
        log.info("MaterialClassifyController#queryList,请求参数信息为queryMaterialClassifyVo:{}", JsonUtils.toJsonString(queryMaterialClassifyVo));

        //1、信息转换处理
        DataMaterialClassifyQueryDto queryMaterialClassifyDto = MaterialClassifyMapper.INSTANCE.queryVo2Dto(queryMaterialClassifyVo);

        //3、查询处理
        List<DataMaterialClassifyViewDto> viewDtoList = service.queryMaterialClassifyList(queryMaterialClassifyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MaterialClassifyGetVo> getVoList = MaterialClassifyMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/querySimpleList")
    @Operation(summary = "根据条件查询面辅料分类列表(不带层级结构)")
    public RestResult<List<MaterialClassifyGetVo>> querySimpleList(@RequestBody @Valid MaterialClassifyQueryVo queryMaterialClassifyVo) {
        log.info("MaterialClassifyController#querySimpleList,请求参数信息为queryMaterialClassifyVo:{}", JsonUtils.toJsonString(queryMaterialClassifyVo));

        //1、信息转换处理
        DataMaterialClassifyQueryDto queryMaterialClassifyDto = MaterialClassifyMapper.INSTANCE.queryVo2Dto(queryMaterialClassifyVo);

        //3、查询处理
        List<DataMaterialClassifyViewDto> viewDtoList = service.querySimpleList(queryMaterialClassifyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MaterialClassifyGetVo> getVoList = MaterialClassifyMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询面辅料分类详情
     *
     * @param id 面辅料分类ID
     * @return 面辅料分类信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据面辅料分类ID查询面辅料分类详情")
    public RestResult<MaterialClassifyGetVo> queryById(@PathVariable String id) {
        log.info("MaterialClassifyController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataMaterialClassifyViewDto viewDto = service.queryMaterialClassifyById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        MaterialClassifyGetVo getMaterialClassifyVo = MaterialClassifyMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getMaterialClassifyVo);
    }

    /**
     * 修复历史数据
     *
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/fixHistoryData")
    @Operation(summary = "修复历史数据")
    public RestResult<String> fixHistoryData() {
        service.fixHistoryData();
        return RestResult.success("修复成功");
    }

}
