package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面辅料分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface MaterialClassifyBiz extends IService<MaterialClassify> {

    /**
     * 新增面辅料分类信息
     *
     * @param addMaterialClassifyDto 新增面辅料分类信息
     * @return 新增面辅料分类信息
     */
    String add(DataMaterialClassifyAddDto addMaterialClassifyDto);


    /**
     * 批量新增面辅料分类信息
     *
     * @param addMaterialClassifyDtoList 批量新增面辅料分类信息
     * @return 批量新增面辅料分类信息
     */
    Boolean batchAdd(List<DataMaterialClassifyAddDto> addMaterialClassifyDtoList);


    /**
     * 更新面辅料分类信息
     *
     * @param modifyMaterialClassifyDto 更新面辅料分类信息
     * @return 更新面辅料分类信息
     */
    Boolean update(DataMaterialClassifyModifyDto modifyMaterialClassifyDto);


    /**
     * 删除面辅料分类信息
     *
     * @param id 面辅料分类Id
     * @return 删除面辅料分类信息
     */
    Boolean delete(String id);


    /**
     * 根据面辅料分类ID查询面辅料分类信息
     *
     * @param id 面辅料分类ID
     * @return 根据面辅料分类ID查询面辅料分类信息
     */
    MaterialClassify queryById(String id);


    /**
     * 根据条件查询面辅料分类 信息
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类 信息
     */
    MaterialClassify queryByModel(DataMaterialClassifyQueryDto queryMaterialClassifyDto);


    /**
     * 查询面辅料分类列表（不分页）
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类列表
     */
    List<MaterialClassify> queryList(DataMaterialClassifyQueryDto queryMaterialClassifyDto);


    /**
     * 分页查询面辅料分类列表
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类列表
     */
    PageInfo<DataMaterialClassifyViewDto> queryMaterialClassifyPage(DataMaterialClassifyQueryDto queryMaterialClassifyDto);

}
