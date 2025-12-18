package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 报工记录表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Mapper
public interface MatingStatisticDetailDao extends BaseMapper<MatingStatisticDetail> {

    @Select("select max(next_id) " +
            "from report_mating_statistic_detail " +
            "where model_id = #{modelId} and workshop_id = #{workshopId} and instruct_form_code = #{instructFormCode}")
    Integer queryMaxNextId(@Param("modelId") String modelId, @Param("workshopId") String workshopId, @Param("instructFormCode") String instructFormCode);

    /**
     * 获取同工段下，合计数量
     *
     * @param queryDto
     * @return
     */
    Integer querySumByNextId(@Param("query") MatingStatisticDetail queryDto);

    /**
     * 获取同工段下，同顺序号最小数量
     * 裁片多工序   取最小
     *
     * @param modelId
     * @param instructFormCode
     * @param workshopCode
     * @return
     */
    Integer queryMinNum(@Param("modelId") String modelId, @Param("instructFormCode") String instructFormCode, @Param("workshopCode") String workshopCode, @Param("nextId") Integer nextId);


}
