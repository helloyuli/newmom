package com.cnatii.mom.product.service;

import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanSumViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.vo.input.CropPlanRestockPostVo;
import com.github.pagehelper.PageInfo;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanService {

    /**
     * 创建一个空的裁剪计划(ps.提供给工作指令单的新增方法，裁剪计划管理页面是没有新增的。)
     * 必传字段：款式主键，通用损耗，工作指令单主键，工作制令单号
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createEmptyCropPlan(ProductCropPlanAddDto addDto);


    /**
     * 自动更新裁剪计划
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateAutoCropPlan(ProductCropPlanModifyDto modifyDto);


    /**
     * 查询裁剪计划列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanViewDto}>
     */
    List<ProductCropPlanViewDto> queryCropPlanList(ProductCropPlanQueryDto queryDto);


    /**
     * 分页查询裁剪计划列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ProductCropPlanViewDto}>
     */
    PageInfo<ProductCropPlanViewDto> queryCropPlanPage(ProductCropPlanQueryDto queryDto);


    /**
     * 通过主键查询裁剪计划详情
     *
     * @param id 裁剪计划主键
     * @return {@link ProductCropPlanViewDto}
     */
    ProductCropPlanViewDto queryById(String id);

    /**
     * 按照条件查询裁剪计划物料数据
     * @param queryCropPlanDto
     * @return
     */
    List<ProductCropPlanSumViewDto> queryCropMaterial(ProductCropPlanQueryDto queryCropPlanDto);

    /**
     * 删除裁剪计划
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteCropPlan(String id);


    /**
     * 创建裁剪指领表单
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean createCropInstructForm(String id);

    /**
     * 创建裁剪任务校验
     * @param id
     * @return
     */
    JSONObject createCropInstructFormCheck(String id);


    /**
     * 撤销裁剪指令表
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean revokeCropInstructForm(String id);


    /**
     * 保存裁剪计划
     *
     * @param modifyDto 裁剪计划保存实体类
     * @return {@link Boolean}
     */
    Boolean saveCropPlan(ProductCropPlanModifyDto modifyDto);


    /**
     * 更新通用损耗
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateCommonLoss(ProductCropPlanModifyDto modifyDto);

    /**
     * 一键更新用量
     * @param id
     * @return
     */
    Boolean updateUsage(String id);

    /**
     * 唛架更新一键更新裁剪计划唛架
     * @param id
     * @return
     */
    Boolean updateReplaceMarker(String id);

    Boolean batchUpdateCropPlanMakeCode(List<String> modelCodeList);

    /**
     * 按照查询国家
     * @param cropPlanIdList
     * @return
     */
    HashMap<String, String> queryCountry(List<String> cropPlanIdList);

    /**
     * 查询国家、id、code
     * @param cropPlanIdList
     * @return
     */
    HashMap<String, HashMap<String, String>> queryCountryObj(List<String> cropPlanIdList);

    /**
     * 根据国家查询裁剪计划id
     * @param country
     * @return
     */
    List<String> queryPlanIdByCountry(String country);

    /**
     * 根据订单批次查询计划id
     * @param batchNo
     * @return
     */
    List<String> queryPlanIdList(ProductCropPlanQueryDto cropPlanQueryDto);

    HashMap<String, String> queryBatch(List<String> idList);

    /**
     *  新增补裁裁剪计划
     *
     * @param postVo 补裁数据
     * @return {@link Boolean }
     */
    Boolean addRestockCropPlan(CropPlanRestockPostVo postVo);

    /**
     *  推送补裁裁剪任务单
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    Boolean pushRestockInstructForm(String id);

    /**
     *  编辑补裁裁剪计划
     *
     * @param postVo 补裁数据
     * @return {@link Boolean }
     */
    Boolean updateRestockCropPlan(CropPlanRestockPostVo postVo);

    /**
     *  撤销补裁裁剪任务单
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    Boolean revokeRestockInstructForm(String id);
}
