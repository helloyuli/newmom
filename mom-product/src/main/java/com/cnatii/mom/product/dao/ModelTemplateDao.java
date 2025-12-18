package com.cnatii.mom.product.dao;

import com.cnatii.mom.common.product.dto.query.ModelTemplateReportQueryDto;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.vo.output.ModelTemplateReportGetVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 模板管理主表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper
public interface ModelTemplateDao extends BaseMapper<ModelTemplate> {

    /**
     * 模板报表查询
     * 按月份和创建人统计模板申请、回收、平均克重等关键指标
     *
     * @param startMonth 开始月份，格式：yyyy-MM-dd
     * @param endMonth 结束月份，格式：yyyy-MM-dd
     * @return 报表数据列表
     */
    List<ModelTemplateReportGetVo> queryTemplateReport(@Param("startMonth") String startMonth,
                                                      @Param("endMonth") String endMonth);

    /**
     * 查询模板创建人列表
     * 用于后续查询班组信息
     *
     * @param startMonth 开始月份
     * @param endMonth 结束月份
     * @return 创建人ID列表
     */
    List<String> queryTemplateCreators(@Param("startMonth") String startMonth,
                                      @Param("endMonth") String endMonth);
}
