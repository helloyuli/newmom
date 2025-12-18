package com.cnatii.mom.data.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.data.biz.BasicInfoConfigBiz;
import com.cnatii.mom.data.dao.BasicInfoConfigDao;
import com.cnatii.mom.data.entity.BasicInfoConfig;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@Service
public class BasicInfoConfigBizImpl extends ServiceImpl<BasicInfoConfigDao, BasicInfoConfig> implements BasicInfoConfigBiz {

}
