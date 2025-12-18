package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 模板管理出借记录详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateLendDetailBiz extends IService<ModelTemplateLendDetail> {

    /**
     * 新增模板管理出借记录详情表信息
     *
     * @param addModelTemplateLendDetailDto 新增模板管理出借记录详情表信息
     * @return 新增模板管理出借记录详情表信息
     */
    Boolean add(ModelTemplateLendDetailAddDto addModelTemplateLendDetailDto);


    /**
     * 批量新增模板管理出借记录详情表信息
     *
     * @param addModelTemplateLendDetailDtoList 批量新增模板管理出借记录详情表信息
     * @return 批量新增模板管理出借记录详情表信息
     */
    Boolean batchAdd(List<ModelTemplateLendDetailAddDto> addModelTemplateLendDetailDtoList);


    /**
     * 更新模板管理出借记录详情表信息
     *
     * @param modifyModelTemplateLendDetailDto 更新模板管理出借记录详情表信息
     * @return 更新模板管理出借记录详情表信息
     */
    Boolean update(ModelTemplateLendDetailModifyDto modifyModelTemplateLendDetailDto);


    /**
     * 删除模板管理出借记录详情表信息
     *
     * @param id 模板管理出借记录详情表Id
     * @return 删除模板管理出借记录详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据模板管理出借记录详情表ID查询模板管理出借记录详情表信息
     *
     * @param id 模板管理出借记录详情表ID
     * @return 根据模板管理出借记录详情表ID查询模板管理出借记录详情表信息
     */
    ModelTemplateLendDetail queryById(String id);


    /**
     * 根据条件查询模板管理出借记录详情表 信息
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表 信息
     */
    ModelTemplateLendDetail queryByModel(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto);


    /**
     * 查询模板管理出借记录详情表列表（不分页）
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表列表
     */
    List<ModelTemplateLendDetail> queryList(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto);


    /**
     * 分页查询模板管理出借记录详情表列表
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表列表
     */
    PageInfo<ModelTemplateLendDetailViewDto> queryModelTemplateLendDetailPage(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto);

}
