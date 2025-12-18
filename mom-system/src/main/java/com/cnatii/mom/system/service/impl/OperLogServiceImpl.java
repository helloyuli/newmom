package com.cnatii.mom.system.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.MapstructUtils;
import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.system.dao.OperLogDao;
import com.cnatii.mom.system.entity.OperLog;
import com.cnatii.mom.system.service.OperLogService;
import com.cnatii.mom.system.vo.sysvbo.bo.SysOperLogBo;
import com.cnatii.mom.system.vo.sysvbo.vo.SysOperLogVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 操作日志 服务层处理
 *
 * @author Lion Li
 */
@Service
public class OperLogServiceImpl implements OperLogService {

    @Resource
    private OperLogDao baseMapper;


    @Override
    public TableDataInfo<SysOperLogVo> selectPageOperLogList(SysOperLogBo operLog, PageQuery pageQuery) {
        String beginTime = "", endTime = "";
        if (CollectionUtil.isNotEmpty(operLog.getDateParam()) && operLog.getDateParam().size() == 2) {
            beginTime = operLog.getDateParam().get(0);
            endTime = operLog.getDateParam().get(1);
        }
        LambdaQueryWrapper<OperLog> lqw = new LambdaQueryWrapper<OperLog>()
                .like(CommonStringUtils.isNotBlank(operLog.getTitle()), OperLog::getTitle, operLog.getTitle())
                .eq(operLog.getBusinessType() != null && operLog.getBusinessType() > 0,
                        OperLog::getBusinessType, operLog.getBusinessType())
                .func(f -> {
                    if (ArrayUtil.isNotEmpty(operLog.getBusinessTypes())) {
                        f.in(OperLog::getBusinessType, Arrays.asList(operLog.getBusinessTypes()));
                    }
                })
                .eq(operLog.getStatus() != null,
                        OperLog::getStatus, operLog.getStatus())
                .like(CommonStringUtils.isNotBlank(operLog.getOperName()), OperLog::getOperName, operLog.getOperName())
                .between(CommonStringUtils.isNotEmpty(beginTime) && CommonStringUtils.isNotEmpty(endTime),
                        OperLog::getOperTime, beginTime, endTime);
        if (CommonStringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("oper_time");
            pageQuery.setIsAsc("desc");
        }
        Page<SysOperLogVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 新增操作日志
     *
     * @param bo 操作日志对象
     */
    @Override
    public void insertOperlog(SysOperLogBo bo) {
        OperLog operLog = MapstructUtils.convert(bo, OperLog.class);
        operLog.setOperTime(LocalDateTime.now());
        baseMapper.insert(operLog);
    }

    /**
     * 查询系统操作日志集合
     *
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    @Override
    public List<SysOperLogVo> selectOperLogList(SysOperLogBo operLog) {
        Map<String, Object> params = operLog.getParams();
        return baseMapper.selectVoList(new LambdaQueryWrapper<OperLog>()
                .like(CommonStringUtils.isNotBlank(operLog.getTitle()), OperLog::getTitle, operLog.getTitle())
                .eq(operLog.getBusinessType() != null && operLog.getBusinessType() > 0,
                        OperLog::getBusinessType, operLog.getBusinessType())
                .func(f -> {
                    if (ArrayUtil.isNotEmpty(operLog.getBusinessTypes())) {
                        f.in(OperLog::getBusinessType, Arrays.asList(operLog.getBusinessTypes()));
                    }
                })
                .eq(operLog.getStatus() != null && operLog.getStatus() > 0,
                        OperLog::getStatus, operLog.getStatus())
                .like(CommonStringUtils.isNotBlank(operLog.getOperName()), OperLog::getOperName, operLog.getOperName())
                .between(params.get("beginTime") != null && params.get("endTime") != null,
                        OperLog::getOperTime, params.get("beginTime"), params.get("endTime"))
                .orderByDesc(OperLog::getOperId));
    }

    /**
     * 批量删除系统操作日志
     *
     * @param operIds 需要删除的操作日志ID
     * @return 结果
     */
    @Override
    public int deleteOperLogByIds(Long[] operIds) {
        return baseMapper.deleteBatchIds(Arrays.asList(operIds));
    }

    /**
     * 查询操作日志详细
     *
     * @param operId 操作ID
     * @return 操作日志对象
     */
    @Override
    public SysOperLogVo selectOperLogById(Long operId) {
        return baseMapper.selectVoById(operId);
    }

    /**
     * 清空操作日志
     */
    @Override
    public void cleanOperLog() {
        baseMapper.delete(new LambdaQueryWrapper<>());
    }
}
