package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.WorkFile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 生产文件库 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface WorkFileDao extends BaseMapper<WorkFile> {

    /**
     * 通过款式工序分析主键查询文件列表
     *
     * @param analysisId 分析id
     * @return {@link List}<{@link WorkFile}>
     */
    List<WorkFile> queryListByAnalysisId(@Param("analysisId") String analysisId);
}
