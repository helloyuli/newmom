package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordGroupByPrintView;
import com.cnatii.mom.product.entity.ReportRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 报工记录表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Mapper
public interface ReportRecordDao extends BaseMapper<ReportRecord> {

    List<ReportGroupViewDto> queryReportRecordPageGroup(@Param(Constants.WRAPPER) Wrapper<ReportRecord> queryWrapper);

    List<ReportRecordGroupByPrintView> queryMatingStatistic(@Param("query") MatingStatisticQueryDto queryDto);

}
