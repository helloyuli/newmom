package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.wms.biz.WarehouseLocationBiz;
import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.WarehouseLocationMapper;
import com.cnatii.mom.wms.mapper.WarehouseMapper;
import com.cnatii.mom.wms.service.WarehouseLocationService;
import com.cnatii.mom.wms.vo.input.WarehouseLocationPostVo;
import com.cnatii.mom.wms.vo.input.WarehouseLocationPutVo;
import com.cnatii.mom.wms.vo.output.WarehouseLocationGetVo;
import com.cnatii.mom.wms.vo.query.WarehouseAreaQueryVo;
import com.cnatii.mom.wms.vo.query.WarehouseLocationQueryVo;
import com.cnatii.mom.wms.vo.query.WarehouseQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS仓储库位表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse-location")
@Tag(name = "WMS仓储库位表")
public class WarehouseLocationController {

    private final WarehouseLocationBiz biz;

    private final WarehouseLocationService service;

    @Autowired(required = false)
    public WarehouseLocationController(WarehouseLocationBiz biz, WarehouseLocationService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS仓储库位表
     *
     * @param postWarehouseLocationVo 生成WMS仓储库位表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS仓储库位表")
    public RestResult<String> add(@RequestBody @Valid WarehouseLocationPostVo postWarehouseLocationVo) {

        // 1、新增处理
        WarehouseLocationAddDto addDto = WarehouseLocationMapper.INSTANCE.postVo2Dto(postWarehouseLocationVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS仓储库位表
     *
     * @param putWarehouseLocationVo 更新WMS仓储库位表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS仓储库位表")
    public RestResult<String> update(@RequestBody @Valid WarehouseLocationPutVo putWarehouseLocationVo) {

        // 1、更新处理
        WarehouseLocationModifyDto modifyDto = WarehouseLocationMapper.INSTANCE.putVo2Dto(putWarehouseLocationVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS仓储库位表
     *
     * @param id WMS仓储库位表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS仓储库位表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id, LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除WMS仓储库位表
     *
     * @param queryWarehouseLocationVo WMS仓储库位表信息
     * @return 删除结果
     */
    @PostMapping("/deleteList")
    @Operation(summary = "批量删除WMS仓储库位表")
    public RestResult<String> delete(@RequestBody @Valid WarehouseLocationQueryVo queryWarehouseLocationVo) {

        if (CollUtil.isEmpty(queryWarehouseLocationVo.getIdList())){
            return RestResult.fail("请勾选要删除的数据");
        }

        Boolean deleteFlg = service.removeBatchByIds(queryWarehouseLocationVo.getIdList(), LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS仓储库位表列表
     *
     * @param queryWarehouseLocationVo 查询WMS仓储库位表vo
     * @return WMS仓储库位表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS仓储库位表列表")
    public RestResult<List<WarehouseLocationGetVo>> queryPage(@RequestBody @Valid WarehouseLocationQueryVo queryWarehouseLocationVo) {

        //1、信息转换处理
        WarehouseLocationQueryDto queryWarehouseLocationDto = WarehouseLocationMapper.INSTANCE.queryVo2Dto(queryWarehouseLocationVo);

        //2、查询处理
        PageInfo<WarehouseLocationViewDto> pageInfo = service.queryWarehouseLocationPage(queryWarehouseLocationDto);

        List<WarehouseLocationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseLocationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        //2、查询所有数据不分页
        List<WarehouseLocation> viewDtoList = biz.queryList(queryWarehouseLocationDto);

        // 3.汇总库位数
        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("库位数量统计")
                .number(String.valueOf(viewDtoList.size()))
                .build());

        // 4.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 查询WMS仓储库位表列表（不分页）
     *
     * @param queryWarehouseLocationVo 查询WMS仓储库位表vo
     * @return WMS仓储库位表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS仓储库位表列表")
    public RestResult<List<WarehouseLocationGetVo>> queryList(@RequestBody @Valid WarehouseLocationQueryVo queryWarehouseLocationVo) {

        //1、信息转换处理
        WarehouseLocationQueryDto queryWarehouseLocationDto = WarehouseLocationMapper.INSTANCE.queryVo2Dto(queryWarehouseLocationVo);

        //2、查询处理
        List<WarehouseLocation> viewDtoList = biz.queryList(queryWarehouseLocationDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseLocationGetVo> getVoList = WarehouseLocationMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 扫描码查询仓库
     *
     * @param queryWarehouseLocationVo 查询仓库位置vo
     * @return {@link RestResult }<{@link List }<{@link WarehouseLocationGetVo }>>
     * @author lifuhao
     * @date 2024/07/22 19:33:47
     */
    @PostMapping("/scanCodeQueryWarehouse")
    @Operation(summary = "扫描码查询仓库(支持仓库，库位，库位，扫码)")
    public RestResult<List<WarehouseLocationGetVo>> scanCodeQueryWarehouse(@RequestBody @Valid WarehouseLocationQueryVo queryWarehouseLocationVo) {

        //1、信息转换处理
        WarehouseLocationQueryDto queryWarehouseLocationDto = WarehouseLocationMapper.INSTANCE.queryVo2Dto(queryWarehouseLocationVo);

        //2、查询处理
        List<WarehouseLocationViewDto> viewDtoList = service.scanCodeQueryWarehouse(queryWarehouseLocationDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseLocationGetVo> getVoList = WarehouseLocationMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS仓储库位表详情
     *
     * @param id WMS仓储库位表ID
     * @return WMS仓储库位表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS仓储库位表ID查询WMS仓储库位表详情")
    public RestResult<WarehouseLocationGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarehouseLocation viewWarehouseLocationDto = biz.queryById(id);
        if (viewWarehouseLocationDto == null) {
            return RestResult.success(null);
        }

        WarehouseLocationGetVo getWarehouseLocationVo = WarehouseLocationMapper.INSTANCE.entity2Vo(viewWarehouseLocationDto);
        return RestResult.success(getWarehouseLocationVo);
    }


    /**
     * 导出仓库库位详情数据
     *
     * @param param 导出仓库库位详情数据vo
     * @return 仓库库位详情数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出仓库库位详情数据")
    public void export(@RequestBody @Valid WarehouseLocationQueryVo param, HttpServletResponse response) {
        service.export( WarehouseLocationMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 库位信息通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入库位数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {
        return service.importExcel(file);
    }

}
