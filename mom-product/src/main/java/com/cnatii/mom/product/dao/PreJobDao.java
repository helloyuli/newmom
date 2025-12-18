package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.product.entity.PreJob;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 产前任务 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Mapper
public interface PreJobDao extends BaseMapper<PreJob> {

    /**
     * 查询使用总次数
     *
     * @param query
     * @return
     */
    //
    Integer queryMaxSerialNumber(@Param("query") PreJobQueryDto query);

    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     * @param preJobQueryWrapper
     * @return
     */
    List<PreJob> queryAddInspectPage(PreJobQueryDto preJobQueryWrapper);
}
