package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.product.vo.output.InstructCropGetNewVo;
import com.cnatii.mom.product.vo.output.ProductionBindOrderGetVo;
import com.cnatii.mom.product.vo.query.InstructCropQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪指令单主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructCropService {

    /**
     * 查询裁剪指令单主表列表
     *
     * @param queryInstructCropDto 查询裁剪指令单主表参数
     * @return 裁剪指令单主表列表
     */
    PageInfo<InstructCropViewDto> queryInstructCropPage(InstructCropQueryDto queryInstructCropDto);

    /**
     * 删除剪指令单主表
     *
     * @param id 指令单id
     * @return 裁剪指令单主表ID
     */
    Boolean delete(String id);

    /**
     * 取消裁剪
     *
     * @param modifyDto 裁剪指令单参数
     * @return 裁剪指令单主表ID
     */
    Boolean cancelCrop(InstructCropModifyDto modifyDto);

    /**
     * 查询裁剪指令单(货号数据)
     *
     * @param cropQueryDto 裁剪指令单参数
     * @return 裁剪指令单主表列表
     */
    InstructCropGetNewVo queryArticleList(InstructCropQueryDto cropQueryDto);



    /**
     * 查询裁剪指令单订单数量
     * @param cropQueryDto
     * @return
     */
    InstructCropGetNewVo taQueryOrderInfoList(InstructCropQueryDto cropQueryDto);

    /**
     * 保存裁剪指令单订单数据
     * @param cropGetNewVo
     * @return
     */
    Boolean taSaveInstructFormOrderInfo(InstructCropGetNewVo cropGetNewVo);

    /**
     * 查询生产订单关联销售订单
     * @param queryVo
     * @return
     */
    List<ProductionBindOrderGetVo> queryProductionBindOrderList(InstructCropQueryVo queryVo);
}
