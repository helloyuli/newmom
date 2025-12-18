package com.cnatii.mom.system.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cnatii.mom.common.core.utils.MapstructUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.system.dao.LogininforDao;
import com.cnatii.mom.system.entity.Logininfor;
import com.cnatii.mom.system.service.LogininforService;
import com.cnatii.mom.system.vo.sysvbo.bo.SysLogininforBo;
import com.cnatii.mom.system.vo.sysvbo.vo.SysLogininforVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 系统访问日志情况信息 服务层处理
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Slf4j
@Service
public class LogininforServiceImpl implements LogininforService {

    private final LogininforDao baseMapper;


    private String getBlock(Object msg) {
        if (msg == null) {
            msg = "";
        }
        return "[" + msg.toString() + "]";
    }

    @Override
    public TableDataInfo<SysLogininforVo> selectPageLogininforList(SysLogininforBo logininfor, PageQuery pageQuery) {
        String beginTime = "", endTime = "";
        if (CollectionUtil.isNotEmpty(logininfor.getDateParam()) && logininfor.getDateParam().size() == 2) {
            beginTime = logininfor.getDateParam().get(0) + " 00:00:00";
            endTime = logininfor.getDateParam().get(1) + " 23:59:59";
        }
        LambdaQueryWrapper<Logininfor> lqw = new LambdaQueryWrapper<Logininfor>()
                .like(CommonStringUtils.isNotBlank(logininfor.getIpaddr()), Logininfor::getIpaddr, logininfor.getIpaddr())
                .eq(CommonStringUtils.isNotBlank(logininfor.getStatus()), Logininfor::getStatus, logininfor.getStatus())
                .eq(CommonStringUtils.isNotBlank(logininfor.getMsg()), Logininfor::getMsg, logininfor.getMsg())
                .like(CommonStringUtils.isNotBlank(logininfor.getUserName()), Logininfor::getUserName, logininfor.getUserName())
                .between(CommonStringUtils.isNotEmpty(beginTime) && CommonStringUtils.isNotEmpty(endTime),
                        Logininfor::getLoginTime, beginTime, endTime);
        if (CommonStringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("login_time");
            pageQuery.setIsAsc("desc");
        }
        Page<SysLogininforVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 新增系统登录日志
     *
     * @param bo 访问日志对象
     */
    @Override
    public void insertLogininfor(SysLogininforBo bo) {
        Logininfor logininfor = MapstructUtils.convert(bo, Logininfor.class);
        logininfor.setLoginTime(new Date());
        baseMapper.insert(logininfor);
    }

    /**
     * 查询系统登录日志集合
     *
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    @Override
    public List<SysLogininforVo> selectLogininforList(SysLogininforBo logininfor) {
        String beginTime = "", endTime = "";
        if (CollectionUtil.isNotEmpty(logininfor.getDateParam()) && logininfor.getDateParam().size() == 2) {
            beginTime = logininfor.getDateParam().get(0) + " 00:00:00";
            endTime = logininfor.getDateParam().get(1) + " 23:59:59";
        }
        return baseMapper.selectVoList(new LambdaQueryWrapper<Logininfor>()
                .like(CommonStringUtils.isNotBlank(logininfor.getIpaddr()), Logininfor::getIpaddr, logininfor.getIpaddr())
                .eq(CommonStringUtils.isNotBlank(logininfor.getStatus()), Logininfor::getStatus, logininfor.getStatus())
                .like(CommonStringUtils.isNotBlank(logininfor.getUserName()), Logininfor::getUserName, logininfor.getUserName())
                .between(CommonStringUtils.isNotEmpty(beginTime) && CommonStringUtils.isNotEmpty(endTime),
                        Logininfor::getLoginTime, beginTime, endTime)
                .orderByDesc(Logininfor::getId));
    }

    /**
     * 批量删除系统登录日志
     *
     * @param infoIds 需要删除的登录日志ID
     * @return 结果
     */
    @Override
    public int deleteLogininforByIds(Long[] infoIds) {
        return baseMapper.deleteBatchIds(Arrays.asList(infoIds));
    }

    /**
     * 清空系统登录日志
     */
    @Override
    public void cleanLogininfor() {
        baseMapper.delete(new LambdaQueryWrapper<>());
    }
}
