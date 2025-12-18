package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.entity.ModelBom;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelBomBiz extends IService<ModelBom> {

    /**
     * 新增款式基础信息-BOM表信息
     *
     * @param addModelBomDto 新增款式基础信息-BOM表信息
     * @return 新增款式基础信息-BOM表信息
     */
    Boolean add(ModelBomAddDto addModelBomDto);


    /**
     * 批量新增款式基础信息-BOM表信息
     *
     * @param addModelBomDtoList 批量新增款式基础信息-BOM表信息
     * @return 批量新增款式基础信息-BOM表信息
     */
    Boolean batchAdd(List<ModelBomAddDto> addModelBomDtoList);


    /**
     * 更新款式基础信息-BOM表信息
     *
     * @param modifyModelBomDto 更新款式基础信息-BOM表信息
     * @return 更新款式基础信息-BOM表信息
     */
    Boolean update(ModelBomModifyDto modifyModelBomDto);


    /**
     * 删除款式基础信息-BOM表信息
     *
     * @param id 款式基础信息-BOM表Id
     * @return 删除款式基础信息-BOM表信息
     */
    Boolean delete(String id);


    /**
     * 删除款式基础信息-BOM表信息 自定义构造器删除
     *
     * @param queryWrapper 自定义构造器
     * @return 删除款式基础信息-BOM表信息
     */
    Boolean deleteByQueryWrapper(QueryWrapper<ModelBom> queryWrapper);


    /**
     * 根据款式基础信息-BOM表ID查询款式基础信息-BOM表信息
     *
     * @param id 款式基础信息-BOM表ID
     * @return 根据款式基础信息-BOM表ID查询款式基础信息-BOM表信息
     */
    ModelBom queryById(String id);


    /**
     * 根据条件查询款式基础信息-BOM表 信息
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表 信息
     */
    ModelBom queryByModel(ModelBomQueryDto queryModelBomDto);


    /**
     * 查询款式基础信息-BOM表列表（不分页）
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    List<ModelBom> queryList(ModelBomQueryDto queryModelBomDto);


    /**
     * 分页查询款式基础信息-BOM表列表
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    PageInfo<ModelBomViewDto> queryModelBomPage(ModelBomQueryDto queryModelBomDto);

    /**
     * 分页查询款式基础信息-BOM表列表(不做转换)
     *
     * @param queryModelBomDto – 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    PageInfo<ModelBom> queryModelBomEntityPage(ModelBomQueryDto queryModelBomDto);

    List<ModelBomViewDto> selectByPartCode(List<String> partCodeList, String articleNo,String modelId);


    /**
     * 根据货号和款式主键查询记录
     *
     * @param modelId   型号id
     * @param articleNo 文章编号
     * @return {@link List}<{@link ModelBomViewDto}>
     */
    List<ModelBomViewDto> selectByArticleNo(String modelId, String articleNo);

    /**
     * 根据主键列表查询款式BOM信息列表
     *
     * @param modelIdList 型号id列表
     * @return {@link List}<{@link ModelBomViewDto}>
     */
    List<ModelBomViewDto> selectFabricByModelIdList(List<String> modelIdList, String materialCode);

    List<ModelBomViewDto> selectByArticleNoList(String modelId, List<String> articleNoList);

    List<ModelBomViewDto> selectByCombination(String modelId, String materialId,String escmPartCode,String oldArticleNo);

    List<ModelBomViewDto> selectByPrePlanModel(String modelId,List<String> materialName,List<String> partCode,List<String> usedPart,List<String> oldArticleNo);

    /**
     *  查询BOM物料
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ModelBom }>
     */
    List<ModelBom> queryBomPartCode(ModelBomQueryDto queryDto);
}
