package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.YearProductionDetailBiz;
import com.cnatii.mom.report.dao.YearProductionDetailDao;
import com.cnatii.mom.report.entity.YearProductionDetail;
import com.cnatii.mom.report.mapper.YearProductionDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Service
public class YearProductionDetailBizImpl extends ServiceImpl<YearProductionDetailDao, YearProductionDetail> implements YearProductionDetailBiz {

    private final YearProductionDetailDao dao;

    @Autowired(required = false)
    public YearProductionDetailBizImpl(YearProductionDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param addYearProductionDetailDto 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @Override
    public Boolean add(YearProductionDetailAddDto addYearProductionDetailDto) {
        YearProductionDetail info = YearProductionDetailMapper.INSTANCE.addDto2Entity(addYearProductionDetailDto);

        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setReportYearProductionId(StringUtils.defaultString(info.getReportYearProductionId()));
        info.setTenantId(TenantEnum.CHANGTING.getCode());
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param addYearProductionDetailDtoList 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 批量新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YearProductionDetailAddDto> addYearProductionDetailDtoList) {
        List<YearProductionDetail> infoList = YearProductionDetailMapper.INSTANCE.addDtoList2Entity(addYearProductionDetailDtoList);

        for (YearProductionDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setReportYearProductionId(StringUtils.defaultString(info.getReportYearProductionId()));
            info.setTenantId(TenantEnum.CHANGTING.getCode());
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param modifyYearProductionDetailDto 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     * @return 更新年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @Override
    public Boolean update(YearProductionDetailModifyDto modifyYearProductionDetailDto) {
        YearProductionDetail info = YearProductionDetailMapper.INSTANCE.modifyDto2Entity(modifyYearProductionDetailDto);

        UpdateWrapper<YearProductionDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(YearProductionDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据Id
     * @return 删除年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YearProductionDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YearProductionDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 信息
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 信息
     */
    @Override
    public YearProductionDetail queryByModel(YearProductionDetailQueryDto queryYearProductionDetailDto) {
        QueryWrapper<YearProductionDetail> queryWrapper = buildQueryWrapper(queryYearProductionDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     *
     * @param id 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID
     * @return 根据年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据ID查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据信息
     */
    @Override
    public YearProductionDetail queryById(String id) {
        QueryWrapper<YearProductionDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YearProductionDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表（不分页）
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    @Override
    public List<YearProductionDetail> queryList(YearProductionDetailQueryDto queryYearProductionDetailDto) {

        // 1、查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表信息
        return dao.selectList(buildQueryWrapper(queryYearProductionDetailDto));
    }


    /**
     * 分页查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     *
     * @param queryYearProductionDetailDto 查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据dto
     * @return 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表
     */
    @Override
    public PageInfo<YearProductionDetailViewDto> queryYearProductionDetailPage(YearProductionDetailQueryDto queryYearProductionDetailDto) {
        if (queryYearProductionDetailDto.getIndex() != null && queryYearProductionDetailDto.getSize() != null) {
            PageHelper.startPage(queryYearProductionDetailDto.getIndex(), queryYearProductionDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据列表信息
        List<YearProductionDetail> infoList = dao.selectList(buildQueryWrapper(queryYearProductionDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YearProductionDetail> srcPageInfo = new PageInfo<>(infoList);

        return YearProductionDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public void batchDel(List<String> parentIdList) {
        QueryWrapper<YearProductionDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(YearProductionDetail::getReportYearProductionId, parentIdList);
        dao.delete(queryWrapper);
    }

    @Override
    public Integer allCompleteOrderCount() {

        return dao.allCompleteOrderCount();
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YearProductionDetail> buildQueryWrapper(YearProductionDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
