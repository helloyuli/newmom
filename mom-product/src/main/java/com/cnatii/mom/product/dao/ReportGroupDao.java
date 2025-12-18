package com.cnatii.mom.product.dao;

import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.product.entity.ReportGroup;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 报工汇总表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Mapper
public interface ReportGroupDao extends BaseMapper<ReportGroup> {

    Integer queryReportAuditCount(ReportGroupQueryDto queryVo);

    List<ReportGroupViewDto> queryReportAudit(ReportGroupQueryDto queryVo);
}
