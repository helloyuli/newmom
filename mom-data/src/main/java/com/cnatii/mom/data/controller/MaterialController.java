package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPushMaterialParam;
import com.cnatii.mom.data.biz.MaterialBiz;
import com.cnatii.mom.data.mapper.MaterialMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.MaterialService;
import com.cnatii.mom.data.vo.input.MaterialPostVo;
import com.cnatii.mom.data.vo.input.MaterialPutVo;
import com.cnatii.mom.data.vo.output.MaterialGetVo;
import com.cnatii.mom.data.vo.query.MaterialQueryVo;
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
 * 物料档案 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/material")
@Tag(name = "物料档案")
public class MaterialController {

    private final MaterialBiz biz;

    private final MaterialService service;

    @Autowired(required = false)
    public MaterialController(MaterialBiz biz, MaterialService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成物料档案
     *
     * @param postMaterialVo 生成物料档案vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增物料档案")
    public RestResult<String> add(@RequestBody @Valid MaterialPostVo postMaterialVo) {
        log.info("MaterialController#add,请求参数信息为postMaterialVo:{}", JsonUtils.toJsonString(postMaterialVo));

        // 1、新增处理
        DataMaterialAddDto addDto = MaterialMapper.INSTANCE.postVo2Dto(postMaterialVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("MaterialController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.create(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新物料档案
     *
     * @param putMaterialVo 更新物料档案vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新物料档案")
    public RestResult<String> update(@RequestBody @Valid MaterialPutVo putMaterialVo) {
        log.info("MaterialController#update,请求参数信息为putMaterialVo:{}", JsonUtils.toJsonString(putMaterialVo));

        // 1、更新处理
        DataMaterialModifyDto modifyDto = MaterialMapper.INSTANCE.putVo2Dto(putMaterialVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("MaterialController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除物料档案
     *
     * @param id 物料档案Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除物料档案")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MaterialController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("MaterialController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询物料档案列表
     *
     * @param queryMaterialVo 查询物料档案vo
     * @return 物料档案列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询物料档案列表")
    public RestResult<List<MaterialGetVo>> queryPage(@RequestBody @Valid MaterialQueryVo queryMaterialVo) {
        log.info("MaterialController#queryPage,请求参数信息为queryMaterialVo:{}", JsonUtils.toJsonString(queryMaterialVo));

        //1、信息转换处理
        DataMaterialQueryDto queryMaterialDto = MaterialMapper.INSTANCE.queryVo2Dto(queryMaterialVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryMaterialDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataMaterialViewDto> pageInfo = service.queryPage(queryMaterialDto);

        List<MaterialGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MaterialMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询物料档案列表（不分页）
     *
     * @param queryMaterialVo 查询物料档案vo
     * @return 物料档案列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询物料档案列表")
    public RestResult<List<MaterialGetVo>> queryList(@RequestBody @Valid MaterialQueryVo queryMaterialVo) {
        log.info("MaterialController#queryList,请求参数信息为queryMaterialVo:{}", JsonUtils.toJsonString(queryMaterialVo));

        //1、信息转换处理
        DataMaterialQueryDto queryMaterialDto = MaterialMapper.INSTANCE.queryVo2Dto(queryMaterialVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryMaterialDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataMaterialViewDto> viewDtoList = service.queryList(queryMaterialDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MaterialGetVo> getVoList = MaterialMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询物料档案详情
     *
     * @param id 物料档案ID
     * @return 物料档案信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据物料档案ID查询物料档案详情")
    public RestResult<MaterialGetVo> queryById(@PathVariable String id) {
        log.info("MaterialController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataMaterialViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        MaterialGetVo getMaterialVo = MaterialMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getMaterialVo);
    }

    /**
     * 将物料同步到sap
     *
     * @param queryVo 物料信息
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/syncMaterialToSap")
    @Operation(summary = "将物料同步到sap")
    public RestResult<String> syncMaterialToSap(@RequestBody MaterialQueryVo queryVo){
        DataMaterialQueryDto queryDto = MaterialMapper.INSTANCE.queryVo2Dto(queryVo);
        return service.syncMaterialToSap(queryDto);
    }

}
