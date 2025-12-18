package com.cnatii.mom.wms.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表 Dao 接口
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Mapper
public interface FinishedTransferRecordDao extends BaseMapper<FinishedTransferRecord> {

    List<PackingAreaReportGetVo> queryRecordList(@Param(Constants.WRAPPER) QueryWrapper<FinishedTransferRecord> queryWrapper);
}
