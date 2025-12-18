package com.cnatii.mom.wms.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailItemBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.mapper.FabricPickingDetailItemMapper;
import com.cnatii.mom.wms.service.FabricPickingDetailItemService;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailItemPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailItemPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingDetailItemGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingDetailItemQueryVo;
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
 * 发货单明细 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/fabric-picking-detail-item")
@Tag(name = "发货单明细")
public class FabricPickingDetailItemController {

    private final FabricPickingDetailItemBiz biz;

    private final FabricPickingDetailBiz fabricPickingDetailBiz;

    private final FabricPickingBiz fabricPickingBiz;

    private final FabricPickingDetailItemService fabricPickingDetailItemService;

    @Autowired(required = false)
    public FabricPickingDetailItemController(FabricPickingDetailItemBiz biz, FabricPickingBiz fabricPickingBiz,FabricPickingDetailItemService fabricPickingDetailItemService,FabricPickingDetailBiz fabricPickingDetailBiz) {
        this.biz = biz;
        this.fabricPickingDetailItemService = fabricPickingDetailItemService;
        this.fabricPickingDetailBiz = fabricPickingDetailBiz;
        this.fabricPickingBiz = fabricPickingBiz;
    }


    /**
     * 生成发货单明细
     *
     * @param postFabricPickingDetailItemVo 生成发货单明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增发货单明细")
    public RestResult<String> add(@RequestBody @Valid FabricPickingDetailItemPostVo postFabricPickingDetailItemVo) {
        log.info("FabricPickingDetailItemController#add,请求参数信息为postFabricPickingDetailItemVo:{}", JsonUtils.toJsonString(postFabricPickingDetailItemVo));

        // 1、新增处理
        FabricPickingDetailItemAddDto addDto = FabricPickingDetailItemMapper.INSTANCE.postVo2Dto(postFabricPickingDetailItemVo);


        Boolean addFlg = fabricPickingDetailItemService.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新发货单明细
     *
     * @param putFabricPickingDetailItemVo 更新发货单明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新发货单明细")
    public RestResult<String> update(@RequestBody @Valid FabricPickingDetailItemPutVo putFabricPickingDetailItemVo) {
        log.info("FabricPickingDetailItemController#update,请求参数信息为putFabricPickingDetailItemVo:{}", JsonUtils.toJsonString(putFabricPickingDetailItemVo));

        // 1、更新处理
        FabricPickingDetailItemModifyDto modifyDto = FabricPickingDetailItemMapper.INSTANCE.putVo2Dto(putFabricPickingDetailItemVo);


        Boolean updateFlg = fabricPickingDetailItemService.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }




    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除领料单明细")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("FabricPickingDetailItemController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询发货单明细列表（不分页）
     *
     * @param queryFabricPickingDetailItemVo 查询发货单明细vo
     * @return 发货单明细列表
     */
    @PostMapping("/queryListByFabricPickingDetailId")
    @Operation(summary = "根据条件查询发货单明细列表")
    public RestResult<List<FabricPickingDetailItemGetVo>> queryListByFabricPickingDetailId(@RequestBody @Valid FabricPickingDetailItemQueryVo queryFabricPickingDetailItemVo) {
        log.info("FabricPickingDetailItemController#queryList,请求参数信息为queryListByFabricPickingDetailId:{}", JsonUtils.toJsonString(queryFabricPickingDetailItemVo));

        //1、信息转换处理
        FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto =FabricPickingDetailItemQueryDto.builder().fabricPickingDetailId(queryFabricPickingDetailItemVo.getFabricPickingDetailId()).build();

        //2、校验租户

        //3、查询处理
        List<FabricPickingDetailItem> viewDtoList = biz.queryList(queryFabricPickingDetailItemDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        FabricPickingDetail fabricPickingDetail = fabricPickingDetailBiz.queryById(queryFabricPickingDetailItemVo.getFabricPickingDetailId());

        if (ObjectUtil.isEmpty(fabricPickingDetail)){
            throw new ServiceException("物料详情为空");
        }

        FabricPicking  fabricPicking = fabricPickingBiz.queryById(fabricPickingDetail.getFabricPickingId());
        if (ObjectUtil.isEmpty(fabricPicking)){
            throw new ServiceException("物料主表为空");
        }
        List<FabricPickingDetailItemGetVo> getVoList = FabricPickingDetailItemMapper.INSTANCE.entityList2VoList(viewDtoList);
        FabricPicking finalFabricPicking = fabricPicking;
        getVoList.stream().forEach(fabricPickingDetailItemGetVo -> {
            fabricPickingDetailItemGetVo.setScanCodeContent(ScanCodeType.WL.getValue()+fabricPickingDetailItemGetVo.getMaterialCode());
            fabricPickingDetailItemGetVo.setModelCode(finalFabricPicking.getModelCode());
            fabricPickingDetailItemGetVo.setArticleNo(finalFabricPicking.getArticleNo());
        });

        return RestResult.success(getVoList);
    }


    /**
     * 查询发货单明细列表（不分页）
     *
     * @param queryFabricPickingDetailItemVo 查询发货单明细vo
     * @return 发货单明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询发货单明细列表")
    public RestResult<List<FabricPickingDetailItemGetVo>> queryList(@RequestBody @Valid FabricPickingDetailItemQueryVo queryFabricPickingDetailItemVo) {
        log.info("FabricPickingDetailItemController#queryList,请求参数信息为queryFabricPickingDetailItemVo:{}", JsonUtils.toJsonString(queryFabricPickingDetailItemVo));

        //1、信息转换处理
        FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto = FabricPickingDetailItemMapper.INSTANCE.queryVo2Dto(queryFabricPickingDetailItemVo);

        //2、校验租户

        //3、查询处理
        List<FabricPickingDetailItem> viewDtoList = biz.queryList(queryFabricPickingDetailItemDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        FabricPickingDetailItem fabricPickingDetailItem = viewDtoList.stream().findFirst().orElse(null);
        if (fabricPickingDetailItem == null){
            return RestResult.success(null);
        }
        FabricPickingDetail fabricPickingDetail = fabricPickingDetailBiz.queryById(fabricPickingDetailItem.getFabricPickingDetailId());

        if (ObjectUtil.isEmpty(fabricPickingDetail)){
            throw new ServiceException("物料详情为空");
        }

        FabricPicking  fabricPicking = fabricPickingBiz.queryById(fabricPickingDetail.getFabricPickingId());
        if (ObjectUtil.isEmpty(fabricPicking)){
            throw new ServiceException("物料主表为空");
        }
        List<FabricPickingDetailItemGetVo> getVoList = FabricPickingDetailItemMapper.INSTANCE.entityList2VoList(viewDtoList);
        FabricPicking finalFabricPicking = fabricPicking;
        getVoList.stream().forEach(fabricPickingDetailItemGetVo -> {
            fabricPickingDetailItemGetVo.setScanCodeContent(ScanCodeType.WL.getValue()+fabricPickingDetailItemGetVo.getMaterialCode());
            fabricPickingDetailItemGetVo.setModelCode(finalFabricPicking.getModelCode());
            fabricPickingDetailItemGetVo.setArticleNo(finalFabricPicking.getArticleNo());
        });


        return RestResult.success(getVoList);
    }


    /**
     * 查询发货单明细详情
     *
     * @param id 发货单明细ID
     * @return 发货单明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据发货单明细ID查询发货单明细详情")
    public RestResult<FabricPickingDetailItemGetVo> queryById(@PathVariable String id) {
        log.info("FabricPickingDetailItemController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        FabricPickingDetailItem viewFabricPickingDetailItemDto = biz.queryById(id);
        if (viewFabricPickingDetailItemDto == null) {
            return RestResult.success(null);
        }

        FabricPickingDetailItemGetVo getFabricPickingDetailItemVo = FabricPickingDetailItemMapper.INSTANCE.entity2Vo(viewFabricPickingDetailItemDto);
        return RestResult.success(getFabricPickingDetailItemVo);
    }

}
