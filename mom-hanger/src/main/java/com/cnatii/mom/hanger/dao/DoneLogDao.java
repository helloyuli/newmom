package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.hanger.entity.DoneLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 吊挂完工流水表信息 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Mapper
public interface DoneLogDao extends BaseMapper<DoneLog> {

}
