package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.EmailRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 采购订单邮件记录表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper
public interface EmailRecordDao extends BaseMapper<EmailRecord> {

}
