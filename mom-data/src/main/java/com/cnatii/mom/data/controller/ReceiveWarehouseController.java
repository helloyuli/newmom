package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.ReceiveWarehouseBiz;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ReceiveWarehouseMapper;
import com.cnatii.mom.data.service.ReceiveWarehouseService;
import com.cnatii.mom.data.vo.input.ReceiveWarehousePostVo;
import com.cnatii.mom.data.vo.input.ReceiveWarehousePutVo;
import com.cnatii.mom.data.vo.output.ReceiveWarehouseGetVo;
import com.cnatii.mom.data.vo.query.ReceiveWarehouseQueryVo;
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
 * 收货仓 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/receiveWarehouse")
@Tag(name = "收货仓")
public class ReceiveWarehouseController {

    private final ReceiveWarehouseBiz biz;

    private final ReceiveWarehouseService service;

    @Autowired(required = false)
    public ReceiveWarehouseController(ReceiveWarehouseBiz biz, ReceiveWarehouseService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成收货仓
     *
     * @param postReceiveWarehouseVo 生成收货仓vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增收货仓")
    public RestResult<String> add(@RequestBody @Valid ReceiveWarehousePostVo postReceiveWarehouseVo) {
        log.info("ReceiveWarehouseController#add,请求参数信息为postReceiveWarehouseVo:{}", JsonUtils.toJsonString(postReceiveWarehouseVo));

        // 1、新增处理
        DataReceiveWarehouseAddDto addDto = ReceiveWarehouseMapper.INSTANCE.postVo2Dto(postReceiveWarehouseVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.createWareHouse(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新收货仓
     *
     * @param putReceiveWarehouseVo 更新收货仓vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新收货仓")
    public RestResult<String> update(@RequestBody @Valid ReceiveWarehousePutVo putReceiveWarehouseVo) {
        log.info("ReceiveWarehouseController#update,请求参数信息为putReceiveWarehouseVo:{}", JsonUtils.toJsonString(putReceiveWarehouseVo));

        // 1、更新处理
        DataReceiveWarehouseModifyDto modifyDto = ReceiveWarehouseMapper.INSTANCE.putVo2Dto(putReceiveWarehouseVo);

        Boolean updateFlg = service.modifyWareHouse(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除收货仓
     *
     * @param id 收货仓Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除收货仓")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ReceiveWarehouseController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("ReceiveWarehouseController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询收货仓列表
     *
     * @param queryReceiveWarehouseVo 查询收货仓vo
     * @return 收货仓列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询收货仓列表")
    public RestResult<List<ReceiveWarehouseGetVo>> queryPage(@RequestBody @Valid ReceiveWarehouseQueryVo queryReceiveWarehouseVo) {
        log.info("ReceiveWarehouseController#queryPage,请求参数信息为queryReceiveWarehouseVo:{}", JsonUtils.toJsonString(queryReceiveWarehouseVo));

        //1、信息转换处理
        DataReceiveWarehouseQueryDto queryReceiveWarehouseDto = ReceiveWarehouseMapper.INSTANCE.queryVo2Dto(queryReceiveWarehouseVo);
        queryReceiveWarehouseDto.setSortColumn("+sort");

        //3、查询处理
        PageInfo<DataReceiveWarehouseViewDto> pageInfo = service.queryPage(queryReceiveWarehouseDto);

        List<ReceiveWarehouseGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReceiveWarehouseMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询收货仓列表（不分页）
     *
     * @param queryReceiveWarehouseVo 查询收货仓vo
     * @return 收货仓列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询收货仓列表")
    public RestResult<List<ReceiveWarehouseGetVo>> queryList(@RequestBody @Valid ReceiveWarehouseQueryVo queryReceiveWarehouseVo) {
        log.info("ReceiveWarehouseController#queryList,请求参数信息为queryReceiveWarehouseVo:{}", JsonUtils.toJsonString(queryReceiveWarehouseVo));

        //1、信息转换处理
        DataReceiveWarehouseQueryDto queryReceiveWarehouseDto = ReceiveWarehouseMapper.INSTANCE.queryVo2Dto(queryReceiveWarehouseVo);
        queryReceiveWarehouseDto.setSortColumn("+sort");

        //3、查询处理
        List<DataReceiveWarehouseViewDto> viewDtoList = service.queryList(queryReceiveWarehouseDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReceiveWarehouseGetVo> getVoList = ReceiveWarehouseMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询收货仓详情
     *
     * @param id 收货仓ID
     * @return 收货仓信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据收货仓ID查询收货仓详情")
    public RestResult<ReceiveWarehouseGetVo> queryById(@PathVariable String id) {
        log.info("ReceiveWarehouseController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ReceiveWarehouse viewReceiveWarehouseDto = biz.queryById(id);
        if (viewReceiveWarehouseDto == null) {
            return RestResult.success(null);
        }

        ReceiveWarehouseGetVo getReceiveWarehouseVo = ReceiveWarehouseMapper.INSTANCE.entity2Vo(viewReceiveWarehouseDto);
        return RestResult.success(getReceiveWarehouseVo);
    }

}
