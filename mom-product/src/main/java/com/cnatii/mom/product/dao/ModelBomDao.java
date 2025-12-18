package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.entity.ModelBom;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper
public interface ModelBomDao extends BaseMapper<ModelBom> {

    List<ModelBomViewDto> selectByPartCode(@Param("partCodeList") List<String> partCodeList, @Param("articleNo") String articleNo,@Param("modelId") String modelId);


    /**
     * 根据货号查询信息
     *
     * @param modelId     款式主键
     * @param articleNo   文章编号
     * @param modelIdList 款式主键列表
     * @return {@link List}<{@link ModelBomViewDto}>
     */
    List<ModelBomViewDto> selectByArticleNo(@Param("modelId") String modelId,
                                            @Param("articleNo") String articleNo,
                                            @Param("modelIdList")List<String> modelIdList,
                                            @Param("materialCode")String materialCode);

    List<ModelBomViewDto> selectByArticleNoList(@Param("modelId") String modelId, @Param("articleNoList")  List<String> articleNoList);

    List<ModelBomViewDto> selectByCombination(@Param("modelId") String modelId,
                                              @Param("materialId") String materialId,
                                              @Param("escmPartCode") String escmPartCode,
                                              @Param("oldArticleNo") String oldArticleNo);

    /**
     * 产前计划根据款式id 获取bom
     *
     * @param modelId      款式id
     * @param materialNameList 材料名称
     * @param partCodeList     部件代码
     * @param usedPartList     使用部位
     * @param oldArticleNoList 货号
     * @return {@link List }<{@link ModelBomViewDto }>
     * @author lifuhao
     * @date 2024/10/21 16:54:50
     */
    List<ModelBomViewDto> selectByPrePlanModel(@Param("modelId") String modelId,
                                              @Param("materialNameList") List<String> materialNameList,
                                              @Param("partCodeList") List<String> partCodeList,
                                              @Param("usedPartList") List<String> usedPartList,
                                               @Param("oldArticleNoList") List<String> oldArticleNoList);

}
