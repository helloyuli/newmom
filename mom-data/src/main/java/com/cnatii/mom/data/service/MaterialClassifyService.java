package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;

import java.util.List;

/**
 * <p>
 * 面辅料分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface MaterialClassifyService {

    /**
     * 同步SAP品牌数据
     *
     */
    void syncSap();
    /**
     * 新增面辅料分类
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertMaterialClassify(DataMaterialClassifyAddDto addDto);


    /**
     * 更新面辅料分类
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyMaterialClassify(DataMaterialClassifyModifyDto modifyDto);

    /**
     * 删除面辅料分类以及其子类
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteMaterialClassify(String id);


    /**
     * 通过主键查询面辅料分类
     *
     * @param id id
     * @return {@link DataMaterialClassifyViewDto}
     */
    DataMaterialClassifyViewDto queryMaterialClassifyById(String id);


    /**
     * 查询面辅料分类列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialClassifyViewDto}>
     */
    List<DataMaterialClassifyViewDto> queryMaterialClassifyList(DataMaterialClassifyQueryDto queryDto);


    /**
     * 查询不带层级的面辅料分类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialClassifyViewDto}>
     */
    List<DataMaterialClassifyViewDto> querySimpleList(DataMaterialClassifyQueryDto queryDto);

    void fixHistoryData();

}
