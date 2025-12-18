package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.AccountingDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.AccountingDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.AccountingDetailBiz;
import com.cnatii.mom.report.dao.AccountingDetailDao;
import com.cnatii.mom.report.entity.AccountingDetail;
import com.cnatii.mom.report.mapper.AccountingDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 核算明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class AccountingDetailBizImpl extends ServiceImpl<AccountingDetailDao, AccountingDetail> implements AccountingDetailBiz {

    private final AccountingDetailDao dao;

    @Autowired(required = false)
    public AccountingDetailBizImpl(AccountingDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增核算明细表信息
     *
     * @param addAccountingDetailDto 新增核算明细表信息
     * @return 新增核算明细表信息
     */
    @Override
    public Boolean add(AccountingDetailAddDto addAccountingDetailDto) {
        AccountingDetail info = AccountingDetailMapper.INSTANCE.addDto2Entity(addAccountingDetailDto);
        if (addAccountingDetailDto.getIsAutoFillSpecial() != null && addAccountingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAccountingDetailDto.getIsAutoFill() != null && addAccountingDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增核算明细表信息
     *
     * @param addAccountingDetailDtoList 批量新增核算明细表信息
     * @return 批量新增核算明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountingDetailAddDto> addAccountingDetailDtoList) {
        List<AccountingDetail> infoList = AccountingDetailMapper.INSTANCE.addDtoList2Entity(addAccountingDetailDtoList);
        if (addAccountingDetailDtoList.get(0).getIsAutoFill() != null && addAccountingDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAccountingDetailDtoList.get(0).getIsAutoFillSpecial() != null && addAccountingDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AccountingDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新核算明细表信息
     *
     * @param modifyAccountingDetailDto 更新核算明细表信息
     * @return 更新核算明细表信息
     */
    @Override
    public Boolean update(AccountingDetailModifyDto modifyAccountingDetailDto) {
        AccountingDetail info = AccountingDetailMapper.INSTANCE.modifyDto2Entity(modifyAccountingDetailDto);
        if (modifyAccountingDetailDto.getIsAutoFillSpecial() != null && modifyAccountingDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyAccountingDetailDto.getIsAutoFill() != null && modifyAccountingDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AccountingDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AccountingDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除核算明细表信息
     *
     * @param id 核算明细表Id
     * @return 删除核算明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AccountingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountingDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询核算明细表 信息
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表 信息
     */
    @Override
    public AccountingDetail queryByModel(AccountingDetailQueryDto queryAccountingDetailDto) {
        QueryWrapper<AccountingDetail> queryWrapper = buildQueryWrapper(queryAccountingDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据核算明细表ID查询核算明细表信息
     *
     * @param id 核算明细表ID
     * @return 根据核算明细表ID查询核算明细表信息
     */
    @Override
    public AccountingDetail queryById(String id) {
        QueryWrapper<AccountingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountingDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询核算明细表列表（不分页）
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表列表
     */
    @Override
    public List<AccountingDetail> queryList(AccountingDetailQueryDto queryAccountingDetailDto) {

        // 1、查询核算明细表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountingDetailDto));
    }


    /**
     * 分页查询核算明细表列表
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表列表
     */
    @Override
    public PageInfo<AccountingDetailViewDto> queryAccountingDetailPage(AccountingDetailQueryDto queryAccountingDetailDto) {
        if (queryAccountingDetailDto.getIndex() != null && queryAccountingDetailDto.getSize() != null) {
            PageHelper.startPage(queryAccountingDetailDto.getIndex(), queryAccountingDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询核算明细表列表信息
        List<AccountingDetail> infoList = dao.selectList(buildQueryWrapper(queryAccountingDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AccountingDetail> srcPageInfo = new PageInfo<>(infoList);

        return AccountingDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<AccountingDetail> buildQueryWrapper(AccountingDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
