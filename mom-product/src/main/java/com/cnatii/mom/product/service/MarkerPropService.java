package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.vo.input.MarkerPropPostVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 唛架配比主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropService {


    /**
     * 创造布种
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    String create(MarkerPropAddDto addDto);


    /**
     * (同安新接口)新增唛架配比主表
     * @param addDto
     * @return
     */
    String taCreateNaw(MarkerPropAddDto addDto);


    /**
     * 批量新增唛架布种同安
     * @param markerPropPostVo
     * @return
     */
    String batchTaCreateNaw(MarkerPropPostVo markerPropPostVo);

    /**
     * 同安接口-合并新增
     * @param markerPropPostVo
     * @return
     */
    String mergeTaCreateNaw(MarkerPropPostVo markerPropPostVo);

    /**
     * 删除马克配比
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteMarkerProp(String id);

    /**
     * 删除布种信息(同安)
     * @param id
     * @return
     */
    Boolean taNewDeleteMarkerProp(String id);

    /**
     * 解析并更新马克配比数据
     *
     * @param param
     * @return {@link Boolean}
     */
    Boolean updateMarkerProp(String param);



    /**
     * 同安新接口-更新 MARKER_PROP
     * @param param
     * @return
     */
    Boolean taNewUpdateMarkerProp(String param);

    /**
     * 查询唛架动态表格接口
     *
     * @param markerPropQueryDto 标记道具查询dto
     * @return {@link Object}
     */
    Object queryDynamicMarkerProp(MarkerPropQueryDto markerPropQueryDto);


    /**
     * 列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropViewDto}>
     */
    List<MarkerPropViewDto> queryList(MarkerPropQueryDto queryDto);


    /**
     * 校验导入的唛架
     *
     * @param file    文件
     * @param batchId 批次id
     * @param styleId 样式id
     */
    List<String> checkImportMarker(MultipartFile file, String batchId, String styleId);

    /**
     * 导入唛架
     * @param file
     * @param batchId
     * @param styleId
     */
    void importMarker(MultipartFile file, String batchId, String styleId);

    /**
     * 导入唛架更新接口
     * @param file
     * @param batchId
     * @param styleId
     */
    void importUpdateMarker(MultipartFile file, String batchId, String styleId);

    /**
     * 唛架更新（针对非A） --> 更新唛架、用量长度全部更新
     * @param file
     * @param batchId
     * @param styleId
     */
    void importReplaceMarker(MultipartFile file, String batchId, String styleId);


    /**
     * 裁剪指令单导入唛架(同安)
     *
     * @param file                裁剪任务导入文件
     * @param productInstructCropId 裁剪任务ID
     */
    void instructCropImportMarker(MultipartFile file, String productInstructCropId);

    /**
     * 通码计算重新生成
     * @param markerPropModifyDto
     * @return
     */
    Boolean newMakeCodeGenerate(MarkerPropModifyDto markerPropModifyDto);


    /**
     * 取消通码标志
     *
     * @param modifyDto 修改数据
     */
    void cancelCodeGenerate(MarkerPropModifyDto modifyDto);

    /**
     * 检查唛架
     * @param param
     * @return
     */
    List<ObjectNode> checkAndPush(String param);

    /**
     * 推送唛架到计划
     * @param param
     * @return
     */
    Boolean pushPlan(String param);


    /**
     * 设置唛架分部件排版
     * @param markerPropModifyDto
     */
    void updateSeparateStatus(MarkerPropModifyDto markerPropModifyDto);

    /**
     * 手动消息推送
     * @param param
     */
    void markerHandPushMessage(String param);

    /**
     * 更新唛架状态
     *
     * @param markerPropModifyDto 更新dto
     */
    Boolean updateMarkerStatus(MarkerPropModifyDto markerPropModifyDto);

    /**
     * 分页查询已有唛架配比数据(已有唛架复制功能展示)
     *
     * @param queryMarkerPropDto 查询标记prop-dto
     * @return {@link PageInfo }<{@link MarkerPropViewDto }>
     * @author lifuhao
     * @date 2025/05/27 09:51:17
     */
    PageInfo<MarkerPropViewDto> queryCopyMarkerPropPage(MarkerPropQueryDto queryMarkerPropDto);

    /**
     * 已有唛架复制
     *
     * @param queryMarkerPropDto 查询标记prop-dto
     * @return boolean
     * @author lifuhao
     * @date 2025/05/27 14:55:26
     */
    boolean copyMarkerPropSubmit(MarkerPropQueryDto queryMarkerPropDto);


    /**
     * 确认唛架（布种）
     *
     * @param modifyDto 裁剪指令单参数
     * @return 裁剪指令单主表ID
     */
    Boolean confirmMarkerPartCode(MarkerPropModifyDto modifyDto);

    /**
     * 确认唛架（货号）
     *
     * @param modifyDto 裁剪指令单参数
     * @return 裁剪指令单主表ID
     */
    Boolean confirmMarkerArticleNo(MarkerPropModifyDto modifyDto);

    /**
     * 推送裁剪任务（布种）
     *
     * @param modifyDto 裁剪指令单参数
     * @return 裁剪指令单主表ID
     */
    Boolean pushTaskMarkerPartCode(MarkerPropModifyDto modifyDto);

    /**
     * 推送裁剪任务（货号）
     *
     * @param modifyDto 裁剪指令单参数
     * @return 裁剪指令单主表ID
     */
    Boolean pushTaskMarkerArticleNo(MarkerPropModifyDto modifyDto);


    /**
     * 修改唛架损耗
     * @param propModifyDto
     * @return
     */
    Boolean updateCropLoss(MarkerPropModifyDto propModifyDto);
}
