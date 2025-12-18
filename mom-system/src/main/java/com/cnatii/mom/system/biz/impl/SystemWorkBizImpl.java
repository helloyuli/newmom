package com.cnatii.mom.system.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.system.biz.SystemWorkBiz;
import com.cnatii.mom.system.dao.SystemWorkDao;
import com.cnatii.mom.system.entity.SystemWork;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 系统运行报表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Service
public class SystemWorkBizImpl extends ServiceImpl<SystemWorkDao, SystemWork> implements SystemWorkBiz {
}
