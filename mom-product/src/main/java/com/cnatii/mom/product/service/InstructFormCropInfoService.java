package com.cnatii.mom.product.service;

import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoVo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息设置表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
public interface InstructFormCropInfoService {

    /**
     * 新增工作指令单裁剪信息生成指令单顺序，同时保存指令单
     *
     * @param instructFormCropInfoVoList 新增工作指令单裁剪信息设置表信息，同时保存指令单
     * @return 新增工作指令单裁剪信息设置表信息，同时保存指令单
     */
   public String instructFormCropbatchadd(UpdateStatus updateStatus, List<InstructFormCropInfoVo> instructFormCropInfoVoList);


    /**
     * 重新计算
     * @param instructFormCropInfoVoList
     * @return
     */
   public List<InstructFormCropInfoVo> queryUpdate(List<InstructFormCropInfoVo> instructFormCropInfoVoList);
    /**
     *  添加查询
     * @param id
     */
    public List<InstructFormCropInfoVo> instructFormCropQueryAuto(UpdateStatus updateStatus,String id);
    /**
     * 根据指定的id 查询该指令单下设置列表信息
     * @param instructFormId
     * @return
     */
    public List<InstructFormCropInfoVo> queryInstructFormCropInfoGetReportMergerVoByInstructFormId(String instructFormId);

    /**
     * 新增模式下查询裁剪信息合并列表
     *
     * @param id 身份证件
     * @return {@link List }<{@link InstructFormCropInfoVo }>
     * @author lifuhao
     * @date 2025/06/06 10:52:12
     */
    List<InstructFormCropInfoVo> instructFormCropMergeQuery(String id);
}
