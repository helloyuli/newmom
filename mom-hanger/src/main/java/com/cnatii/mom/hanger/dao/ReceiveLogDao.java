package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.hanger.entity.ReceiveLog;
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
     * 查询领裁数量
     *
     * @param lineId    产线ID
     * @param articleNo 货号
     * @return 领裁数量
     */
    Integer querySum(@Param("lineId") String lineId, @Param("articleNo") String articleNo);

    /**
     * 查询领裁数量 (货号集合)
     *
     * @param lineId    产线ID
     * @param articleNoList 货号集合
     * @return 领裁数量
     */
    Integer queryArticleNoListSum(@Param("lineId") String lineId, @Param("articleNoList") List<String> articleNoList);
}
