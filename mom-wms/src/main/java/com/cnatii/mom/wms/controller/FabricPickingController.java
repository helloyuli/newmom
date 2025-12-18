package com.cnatii.mom.wms.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.wms.OrderFrom;
import com.cnatii.mom.common.enums.wms.OutType;
import com.cnatii.mom.common.enums.wms.SendStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.service.FabricPickingService;
import com.cnatii.mom.wms.vo.output.Column;
import com.cnatii.mom.wms.vo.output.FabricPickingGetVo;
import com.cnatii.mom.wms.vo.output.FabricPickingNewGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingQueryVo;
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
import java.util.stream.Collectors;

/**
 * <p>
 * 面料领料单 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/fabric-picking")
@Tag(name = "面料领料单")
public class FabricPickingController {

    private final FabricPickingBiz biz;
    private final FabricPickingService service;

    @Autowired(required = false)
    public FabricPickingController(FabricPickingBiz biz, FabricPickingService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 查询面料领料单详情
     *
     * @param id 领料单ID
     * @return 面料领料单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据领料单ID查询面料领料单详情")
    public RestResult<FabricPickingGetVo> queryById(@PathVariable String id) {
        log.info("FabricPickingController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        FabricPicking viewFabricPickingDto = biz.queryById(id);
        if (viewFabricPickingDto == null) {
            return RestResult.success(null);
        }

        FabricPickingGetVo getFabricPickingVo = FabricPickingMapper.INSTANCE.entity2Vo(viewFabricPickingDto);
        String name =  OutType.getNameByCode(getFabricPickingVo.getOutType());
        getFabricPickingVo.setOutTypeName(name);

        String fromName = OrderFrom.getNameByCode(getFabricPickingVo.getOrderFrom());
        getFabricPickingVo.setOrderFromName(fromName);

        String status =  SendStatus.getNameByCode(getFabricPickingVo.getStatus());
        getFabricPickingVo.setStatusName(status);
        return RestResult.success(getFabricPickingVo);
    }

    /**
     * 分页查询面料领料单列表
     *
     * @param queryFabricPickingVo 查询面料领料单vo
     * @return 面料领料单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询面料领料单列表")
    public RestResult<List<FabricPickingGetVo>> queryPage(@RequestBody @Valid FabricPickingQueryVo queryFabricPickingVo) {
        log.info("FabricPickingController#queryPage,请求参数信息为queryFabricPickingVo:{}", JsonUtils.toJsonString(queryFabricPickingVo));

        //1、信息转换处理
        FabricPickingQueryDto queryFabricPickingDto = FabricPickingMapper.INSTANCE.queryVo2Dto(queryFabricPickingVo);

        //2、校验租户

        //3、查询处理
        PageInfo<FabricPickingViewDto> pageInfo = biz.queryFabricPickingPage(queryFabricPickingDto);

        List<FabricPickingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {

            pageInfo.getList().stream().forEach(fabricPickingGetVo -> {
                String name =  OutType.getNameByCode(fabricPickingGetVo.getOutType());
                fabricPickingGetVo.setOutTypeName(name);

                String fromName = OrderFrom.getNameByCode(fabricPickingGetVo.getOrderFrom());
                fabricPickingGetVo.setOrderFromName(fromName);

                String status =  SendStatus.getNameByCode(fabricPickingGetVo.getStatus());
                fabricPickingGetVo.setStatusName(status);

            });

            getVoList = FabricPickingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/queryPickingAndInstructFormPage")
    @Operation(summary = "查询面料领料单同步裁剪任务单分页")
    public RestResult<List<FabricPickingNewGetVo>> queryPickingAndInstructFormPage(@RequestBody @Valid FabricPickingQueryVo queryFabricPickingVo) {
        log.info("FabricPickingController#queryPickingAndInstructFormPage,请求参数信息为queryFabricPickingVo:{}", JsonUtils.toJsonString(queryFabricPickingVo));

        //1、信息转换处理
        FabricPickingQueryDto queryFabricPickingDto = FabricPickingMapper.INSTANCE.queryVo2Dto(queryFabricPickingVo);

        //3、查询处理
        PageInfo<FabricPickingViewDto> pageInfo = service.queryPickingAndInstructFormPage(queryFabricPickingDto);
        List<FabricPickingNewGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null){
            getVoList = FabricPickingMapper.INSTANCE.viewDtoList2newVo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/querySummaryPickingAndInstructFormPage")
    @Operation(summary = "面料领料单汇总信息分页查询")
    public RestResult<List<FabricPickingGetVo>> querySummaryPickingAndInstructFormPage(@RequestBody @Valid FabricPickingQueryVo queryFabricPickingVo) {
        //1、信息转换处理
        FabricPickingQueryDto queryFabricPickingDto = FabricPickingMapper.INSTANCE.queryVo2Dto(queryFabricPickingVo);

        //3、查询处理
        PageInfo<FabricPickingViewDto> pageInfo = service.querySummaryPickingAndInstructFormPage(queryFabricPickingDto);
        List<FabricPickingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null){
            getVoList = FabricPickingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 获取状态下拉
     *
     * @return 获取状态下拉
     */
    @GetMapping("/queryOptionStatus")
    @Operation(summary = "获取状态下拉")
    public RestResult<List<Column>> queryOptionStatus() {
        log.info("FabricPickingController#queryOptionStatus");

        List<Column> columnList = new ArrayList<>();

        columnList.add(Column.builder().code(String.valueOf(SendStatus.GOSEND.getValue())).name(SendStatus.GOSEND.getCode()).build());
        columnList.add(Column.builder().code(String.valueOf(SendStatus.OFFSEND.getValue())).name(SendStatus.OFFSEND.getCode()).build());
        columnList.add(Column.builder().code(String.valueOf(SendStatus.OFFSEND.getValue())).name(SendStatus.OFFSEND.getCode()).build());

        return RestResult.success(columnList.stream().distinct().collect(Collectors.toList()));
    }


    /**
     * 按照前端写post请求，实际只需要一个领料单id
     * @param queryFabricPickingVo
     * @return
     */
    @PostMapping("/queryPrintById")
    @Operation(summary = "根据领料单ID查询打印信息")
    public RestResult<Object> queryPrintById(@RequestBody @Valid FabricPickingQueryVo queryFabricPickingVo){

        if (StrUtil.isBlank(queryFabricPickingVo.getId())){
            throw new ServiceException("请传对应的领料单信息");
        }
        return RestResult.success(service.queryPrintById(queryFabricPickingVo.getId()));
    }

    @DeleteMapping("/deleteFabricPicking/{id}")
    @Operation(summary = "删除面料领料单信息")
    public RestResult<String> deleteFabricPicking(@PathVariable String id){



        Boolean deleteFlg = service.deleteFabricPicking(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/deleteBatchFabricPicking")
    @Operation(summary = "批量删除面料领料单信息")
    public RestResult<String> deleteFabricPicking(@RequestBody @Valid FabricPickingModifyDto fabricPickingModifyDto){

        if (CollUtil.isEmpty(fabricPickingModifyDto.getIdList())){
            return RestResult.fail("删除失败");
        }

        Boolean deleteFlg = service.deleteBatchFabricPicking(fabricPickingModifyDto.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 添加领料单
     *
     * @param fabricPickingAddDtoList
     * @return
     */
    @PostMapping("/addBatch")
    public boolean addBatch(@RequestBody List<FabricPickingAddDto> fabricPickingAddDtoList) {

        boolean flag = service.addBatch(fabricPickingAddDtoList);

        return flag;
    }
}
