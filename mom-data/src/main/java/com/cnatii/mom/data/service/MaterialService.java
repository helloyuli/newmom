package com.cnatii.mom.data.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 物料档案 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface MaterialService {
    /**
     * 同步SAP数据
     *
     */
    void addOrUpdate(List<DataMaterialAddDto> list);

    /**
     * 同步ESCM数据
     *
     * @return {@link Boolean}
     */
    Boolean syncEscm(DataSyncEScmMaterialDto param);

    /**
     * 新增物料
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean create(DataMaterialAddDto addDto);


    /**
     * 修改物料档案
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateMaterial(DataMaterialModifyDto modifyDto);


    /**
     * 根据主键查询物料档案
     *
     * @param id id
     * @return {@link DataMaterialViewDto}
     */
    DataMaterialViewDto queryById(String id);


    /**
     * 查询物料档案列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialViewDto}>
     */
    List<DataMaterialViewDto> queryList(DataMaterialQueryDto queryDto);


    /**
     * 分页查询物料档案列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataMaterialViewDto}>
     */
    PageInfo<DataMaterialViewDto> queryPage(DataMaterialQueryDto queryDto);

    /**
     * 物料档案修改
     *
     * @param modifyDto
     * @return
     */
    Boolean update(DataMaterialModifyDto modifyDto);


    /**
     * 将材料同步到sap
     *
     * @param queryDto 查询dto
     * @return {@link String }
     */
    RestResult<String> syncMaterialToSap(DataMaterialQueryDto queryDto);
}
