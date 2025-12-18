package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.OutReceiptDetailBiz;
import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.cnatii.mom.wms.entity.OutReceiptDetail;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.OutReceiptDetailMapper;
import com.cnatii.mom.wms.service.OutReceiptDetailService;
import com.cnatii.mom.wms.vo.input.OutReceiptDetailPostVo;
import com.cnatii.mom.wms.vo.input.OutReceiptDetailPutVo;
import com.cnatii.mom.wms.vo.output.OutReceiptDetailGetVo;
import com.cnatii.mom.wms.vo.query.OutReceiptDetailQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 出库单明细 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/out-receipt-detail")
@Tag(name = "出库单明细")
public class OutReceiptDetailController {

    private final OutReceiptDetailBiz biz;

    @Resource
    private OutReceiptDetailService service;

    @Autowired(required = false)
    public OutReceiptDetailController(OutReceiptDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成出库单明细
     *
     * @param postOutReceiptDetailVo 生成出库单明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增出库单明细")
    public RestResult<String> add(@RequestBody @Valid OutReceiptDetailPostVo postOutReceiptDetailVo) {

        // 1、新增处理
        OutReceiptDetailAddDto addDto = OutReceiptDetailMapper.INSTANCE.postVo2Dto(postOutReceiptDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新出库单明细
     *
     * @param putOutReceiptDetailVo 更新出库单明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新出库单明细")
    public RestResult<String> update(@RequestBody @Valid OutReceiptDetailPutVo putOutReceiptDetailVo) {

        // 1、更新处理
        OutReceiptDetailModifyDto modifyDto = OutReceiptDetailMapper.INSTANCE.putVo2Dto(putOutReceiptDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除出库单明细
     *
     * @param id 出库单明细Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除出库单明细")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询出库单明细列表
     *
     * @param queryOutReceiptDetailVo 查询出库单明细vo
     * @return 出库单明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询出库单明细列表")
    public RestResult<List<OutReceiptDetailGetVo>> queryPage(@RequestBody @Valid OutReceiptDetailQueryVo queryOutReceiptDetailVo) {

        //1、信息转换处理
        OutReceiptDetailQueryDto queryOutReceiptDetailDto = OutReceiptDetailMapper.INSTANCE.queryVo2Dto(queryOutReceiptDetailVo);

        //2、查询处理
        PageInfo<OutReceiptDetailViewDto> pageInfo = service.queryOutReceiptDetailPage(queryOutReceiptDetailDto);

        List<OutReceiptDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutReceiptDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        BigDecimal outQuantity = getVoList.stream()
                .filter(o -> o.getOutQuantity() != null)
                .map(OutReceiptDetailGetVo::getOutQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("已出库数量合计")
                .number(String.valueOf(outQuantity))
                .build());


        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 查询出库单明细列表（不分页）
     *
     * @param queryOutReceiptDetailVo 查询出库单明细vo
     * @return 出库单明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询出库单明细列表")
    public RestResult<List<OutReceiptDetailGetVo>> queryList(@RequestBody @Valid OutReceiptDetailQueryVo queryOutReceiptDetailVo) {

        //1、信息转换处理
        OutReceiptDetailQueryDto queryOutReceiptDetailDto = OutReceiptDetailMapper.INSTANCE.queryVo2Dto(queryOutReceiptDetailVo);

        //2、查询处理
        List<OutReceiptDetail> viewDtoList = biz.queryList(queryOutReceiptDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutReceiptDetailGetVo> getVoList = OutReceiptDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询出库单明细详情
     *
     * @param id 出库单明细ID
     * @return 出库单明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据出库单明细ID查询出库单明细详情")
    public RestResult<OutReceiptDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OutReceiptDetail viewOutReceiptDetailDto = biz.queryById(id);
        if (viewOutReceiptDetailDto == null) {
            return RestResult.success(null);
        }

        OutReceiptDetailGetVo getOutReceiptDetailVo = OutReceiptDetailMapper.INSTANCE.entity2Vo(viewOutReceiptDetailDto);
        return RestResult.success(getOutReceiptDetailVo);
    }

}
