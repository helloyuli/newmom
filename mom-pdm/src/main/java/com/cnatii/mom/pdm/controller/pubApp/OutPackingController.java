package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostAppVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.github.pagehelper.PageInfo;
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
 * 装箱
 * </p>
 *
 * @author dsj
 * @since 2025-06-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/packing")
@Tag(name = "app-装箱")
public class OutPackingController {


    private final SampleClothingLocalService service;
    private final SampleClothingLocalBiz biz;

    @Autowired(required = false)
    public OutPackingController(SampleClothingLocalService service, SampleClothingLocalBiz biz) {
        this.service = service;
        this.biz = biz;
    }


    /**
     * 根据装箱码查样衣
     *
     * @param queryVo 根据装箱码查样衣
     * @return 根据装箱码查样衣
     */
    @PostMapping("/queryListByPackingCode")
    @Operation(summary = "根据装箱码查样衣")
    public RestResult<List<SampleClothingLocalGetVo>> queryListByPackingCode(@RequestBody @Valid SampleClothingLocalQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getPackingCode())) {
            return RestResult.fail("装箱码不可为空");
        }

        PageInfo<SampleClothingLocalGetVo> pageInfo = service.queryStockPage(queryVo);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping("/batchBinding")
    @Operation(summary = "样衣批量绑定装箱码")
    public RestResult<String> batchBinding(@RequestBody @Valid SampleClothingLocalPostAppVo postVo) {
        if (postVo == null || CollUtil.isEmpty(postVo.getSampleNoList())) {
            return RestResult.fail("请选择需要装箱的样衣");
        }

        if (StrUtil.isBlank(postVo.getPackingCode())) {
            return RestResult.fail("装箱码不可为空");
        }

        //样衣批量入库
        Boolean addFlg = service.batchBinding(postVo);
        return addFlg ? RestResult.success("绑定成功") : RestResult.fail("绑定失败");
    }

    @PutMapping("/batchScrap")
    @Operation(summary = "样衣批量报废")
    public RestResult<String> batchScrap(@RequestBody @Valid SampleClothingLocalPostAppVo postVo) {
        if (postVo == null || CollUtil.isEmpty(postVo.getSampleNoList())) {
            return RestResult.fail("请选择需要报废的样衣");
        }

        //样衣批量入库
        Boolean addFlg = service.batchScrap(postVo);
        return addFlg ? RestResult.success("绑定成功") : RestResult.fail("绑定失败");
    }

    /**
     * 根据样衣编号获取样衣信息
     *
     * @param
     * @return 样衣信息
     */
    @PostMapping("/queryBySampleNo")
    @Operation(summary = "根据样衣编号获取样衣信息")
    public RestResult<List<SampleClothingLocalGetVo>> queryBySampleNo(@RequestBody SampleClothingLocalQueryVo queryVo) {
        if (queryVo == null || (StrUtil.isBlank(queryVo.getSampleNo()) && StrUtil.isBlank(queryVo.getLocalCode()))) {
            return RestResult.fail("样衣编号不可为空");
        }

        List<SampleClothingLocalGetVo> clothingLocalViewDtoList = service.queryBySampleNoForApp(queryVo);
        if (ObjectUtil.isEmpty(clothingLocalViewDtoList)) {
            return RestResult.fail("未找到该样衣");
        }
        return RestResult.success(clothingLocalViewDtoList);
    }

    /**
     * 库存明细操作
     *
     * @param putVo 库存明细操作
     * @return 库存明细操作
     */
    @PostMapping("/inventoryDetailsOpera")
    @Operation(summary = "库存明细操作")
    public RestResult<String> inventoryDetailsOpera(@RequestBody @Valid SampleClothingLocalPutVo putVo) {
        if (putVo == null || CollUtil.isEmpty(putVo.getIdList())) {
            return RestResult.fail("请选择需要操作的数据");
        }

        if (putVo.getStatus() == null) {
            return RestResult.fail("非法的操作动作");
        }

        Boolean localMove = service.inventoryDetailsOpera(putVo);
        return localMove ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }
}
