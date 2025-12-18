package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.query.DeliveryStatisticQueryDto;
import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.DeliveryStatisticBiz;
import com.cnatii.mom.report.dao.DeliveryStatisticDao;
import com.cnatii.mom.report.entity.DeliveryStatistic;
import com.cnatii.mom.report.mapper.DeliveryStatisticMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Service
public class DeliveryStatisticBizImpl extends ServiceImpl<DeliveryStatisticDao, DeliveryStatistic> implements DeliveryStatisticBiz {

    private final DeliveryStatisticDao dao;

    @Autowired(required = false)
    public DeliveryStatisticBizImpl(DeliveryStatisticDao dao) {
        this.dao = dao;
    }


    @Override
    public List<DeliveryStatistic> queryList(DeliveryStatisticQueryDto queryDeliveryStatisticDto) {
        return  dao.selectList(buildQueryWrapper(queryDeliveryStatisticDto));
    }

    /**
     * 分页查询报工记录表列表
     *
     * @param queryDeliveryStatisticDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    @Override
    public PageInfo<DeliveryStatisticViewDto> queryDeliveryStatisticPage(DeliveryStatisticQueryDto queryDeliveryStatisticDto) {
        if (queryDeliveryStatisticDto.getIndex() != null && queryDeliveryStatisticDto.getSize() != null) {
            PageHelper.startPage(queryDeliveryStatisticDto.getIndex(), queryDeliveryStatisticDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工记录表列表信息
        List<DeliveryStatistic> infoList = dao.selectList(buildQueryWrapper(queryDeliveryStatisticDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeliveryStatistic> srcPageInfo = new PageInfo<>(infoList);

        return DeliveryStatisticMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<DeliveryStatistic> buildQueryWrapper(DeliveryStatisticQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
