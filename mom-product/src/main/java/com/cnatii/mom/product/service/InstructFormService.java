package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.InstructFormDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumExtDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.vo.output.InstructFormGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.OrderInfoVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.PartCodeVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 工作指令单表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface InstructFormService {


    /**
     * 根款式id 查询该款式下订单数量
     *
     * @param modelId
     * @return
     */
    public Long queryOrderModelByModelId(String modelId);


    /**
     * 根据款式id 获取布种
     *
     * @param modelId
     * @return
     */
    public List<String> queryModelByModelId(String modelId);

    /**
     * 保存当前裁剪指令单太数据
     *
     * @param objectNode 请求参数
     * @return 返回结果
     */
    Object saveInstructFormOrderInfo(ObjectNode objectNode);

    /**
     * {
     * "instructFormId":"指令单id",
     * "modelId":"款式id",
     * "mergingRuleBrandId":"品牌合并规则id"
     * }
     * 根据条件获取订单信息
     *
     * @param dataJson 请求条件
     * @return 返回列表数据
     */
    public Object queryOrderInfoList(ObjectNode dataJson);


//    /**
//     * 根据款式id 获取订单信息
//     *
//     * @param modelId
//     */
//    public List<OrderInfoVo> queryOrderInfoByByModelId(String modelId);


    /**
     * 查看辅料指令单
     *
     * @param instructFormId
     */
    public List<List<Object>> queryViewExcipients(String instructFormId);


    /**
     * 分页查询工作指令单表列表
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    PageInfo<InstructFormGetVo> queryInstructFormPage(InstructFormQueryDto queryInstructFormDto);


    /**
     * 根据款式id查询主身面料信息
     *
     * @param instructFormId
     * @return
     */
    public InstructFormGetVo querymainFabricInfo(String instructFormId);

    /**
     * 根据物料名称编码获取部位代码
     *
     * @param partCodeVo
     * @return
     */
    public String queryPartCodeByMaterialId(PartCodeVo partCodeVo);


    /**
     * 根据指令单id 作废旗下 设置和顺序
     *
     * @param instructFormDto
     * @return
     */
    public boolean updateStatusById(InstructFormDto instructFormDto);


    /**
     * 根据指令单id 作废旗下 设置和顺序
     *
     * @param id
     * @return
     */
    public boolean deleteById(String id);


    /**
     * 根据 批次，货号，款号查询 卖家配备信息
     *
     * @param markerPropBedNumExtDto
     */
    public List<MarkerPropBedNum> queryMarkerPropByMarkerProp(MarkerPropBedNumExtDto markerPropBedNumExtDto);


    /**
     * 工作指令单动态表格接口
     *
     * @param queryDto 查询dto
     * @return {@link Object}
     */
    Object queryDynamicInstructForm(InstructFormQueryDto queryDto);


    /**
     * 根据款式主键查询款式详情以及订单信息
     *
     * @param id
     * @return
     */
    ModelGetVo queryById(String id);


    /**
     * 根据工作指令主键查询款式详情以及订单信息
     *
     * @param id
     * @return
     */
    ModelGetVo queryModeByInstructFormId(String id);


    /**
     * 生成裁剪计划单
     * @param id
     * @return
     */
    Boolean createCropPlan(String id);

    /**
     * 撤销裁剪计划单
     * @param id
     * @return
     */
    Boolean revokeCropPlan(String id);
}
