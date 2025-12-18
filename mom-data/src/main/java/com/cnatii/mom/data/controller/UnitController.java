package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.UnitMapper;
import com.cnatii.mom.data.service.UnitService;
import com.cnatii.mom.data.vo.input.UnitPostVo;
import com.cnatii.mom.data.vo.input.UnitPutVo;
import com.cnatii.mom.data.vo.output.UnitGetVo;
import com.cnatii.mom.data.vo.query.UnitQueryVo;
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
 * 计量单位 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/unit")
@Tag(name = "计量单位")
public class UnitController {

    private final UnitBiz biz;

    private final UnitService service;

    @Autowired(required = false)
    public UnitController(UnitBiz biz, UnitService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 同步SAP单位数据
     *
     * @return 单位结果
     */
    @PostMapping("/syncSap")
    @Operation(summary = "同步SAP单位数据")
    public RestResult<String> sync() {
        service.syncSap();
        return RestResult.success("同步成功");
    }

    /**
     * 生成计量单位
     *
     * @param postUnitVo 生成计量单位vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增计量单位")
    public RestResult<String> add(@RequestBody @Valid UnitPostVo postUnitVo) {
        log.info("UnitController#add,请求参数信息为postUnitVo:{}", JsonUtils.toJsonString(postUnitVo));

        // 1、新增处理
        DataUnitAddDto addDto = UnitMapper.INSTANCE.postVo2Dto(postUnitVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("UnitController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.createUnit(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新计量单位
     *
     * @param putUnitVo 更新计量单位vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新计量单位")
    public RestResult<String> update(@RequestBody @Valid UnitPutVo putUnitVo) {
        log.info("UnitController#update,请求参数信息为putUnitVo:{}", JsonUtils.toJsonString(putUnitVo));

        // 1、更新处理
        DataUnitModifyDto modifyDto = UnitMapper.INSTANCE.putVo2Dto(putUnitVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("UnitController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.modifyUnit(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/updateUnitMemo")
    @Operation(summary = "更新计量单位备注")
    public RestResult<String> updateUnitMemo(@RequestBody @Valid UnitPutVo putUnitVo) {
        log.info("UnitController#updateUnitMemo,请求参数信息为putUnitVo:{}", JsonUtils.toJsonString(putUnitVo));

        // 1、更新处理
        if (StrUtil.isBlank(putUnitVo.getMemo())) {
            putUnitVo.setMemo("");
        }
        DataUnitModifyDto modifyDto = DataUnitModifyDto.builder().id(putUnitVo.getId()).memo(putUnitVo.getMemo()).build();
        Boolean updateFlg = biz.update(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 删除计量单位
     *
     * @param id 计量单位Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除计量单位")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("UnitController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("UnitController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询计量单位列表
     *
     * @param queryUnitVo 查询计量单位vo
     * @return 计量单位列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询计量单位列表")
    public RestResult<List<UnitGetVo>> queryPage(@RequestBody @Valid UnitQueryVo queryUnitVo) {
        log.info("UnitController#queryPage,请求参数信息为queryUnitVo:{}", JsonUtils.toJsonString(queryUnitVo));

        //1、信息转换处理
        DataUnitQueryDto queryUnitDto = UnitMapper.INSTANCE.queryVo2Dto(queryUnitVo);
        queryUnitDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryUnitDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataUnitViewDto> pageInfo = service.queryPage(queryUnitDto);

        List<UnitGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UnitMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询计量单位列表（不分页）
     *
     * @param queryUnitVo 查询计量单位vo
     * @return 计量单位列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询计量单位列表")
    public RestResult<List<UnitGetVo>> queryList(@RequestBody @Valid UnitQueryVo queryUnitVo) {
        log.info("UnitController#queryList,请求参数信息为queryUnitVo:{}", JsonUtils.toJsonString(queryUnitVo));

        //1、信息转换处理
        DataUnitQueryDto queryUnitDto = UnitMapper.INSTANCE.queryVo2Dto(queryUnitVo);
        queryUnitDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryUnitDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataUnitViewDto> viewDtoList = service.queryList(queryUnitDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<UnitGetVo> getVoList = UnitMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询计量单位详情
     *
     * @param id 计量单位ID
     * @return 计量单位信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据计量单位ID查询计量单位详情")
    public RestResult<UnitGetVo> queryById(@PathVariable String id) {
        log.info("UnitController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataUnitViewDto viewUnitDto = service.queryById(id);
        if (viewUnitDto == null) {
            return RestResult.success(null);
        }

        UnitGetVo getUnitVo = UnitMapper.INSTANCE.viewDto2Vo(viewUnitDto);
        return RestResult.success(getUnitVo);
    }


    /**
     * 更新计量单位状态
     *
     * @param putVo 更新计量单位状态vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "更新计量单位状态")
    public RestResult<String> updateStatus(@RequestBody @Valid UnitPutVo putVo) {
        log.info("UnitController#updateStatus,请求参数信息为putVo:{}", JsonUtils.toJsonString(putVo));
        // 1、信息转换处理
        DataUnitModifyDto modifyDto = UnitMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.updateStatus(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *  添加采购单位初始化
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/addPurchase")
    @Operation(summary = "添加采购单位初始化")
    public RestResult<String> addPurchase(@RequestBody @Valid UnitQueryVo queryVo) {
        log.info("UnitController#addPurchase,请求参数信息为putVo:{}", JsonUtils.toJsonString(queryVo));
        return service.addPurchase(queryVo) ? RestResult.success("添加成功") : RestResult.fail("添加失败");
    }

}
