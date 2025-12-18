package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.entity.ReceiveLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 领裁日志 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Mapper
public interface ReceiveLogDao extends BaseMapper<ReceiveLog> {


    /**
     * 查询没有报工的货号
     *
     * @param queryDto 查询条件
     * @return {@link List }<{@link ReceiveLogViewDto }>
     */
    List<ReceiveLogViewDto> queryNoReportArticleNo(@Param("queryParam") ReceiveLogQueryDto queryDto);

}
