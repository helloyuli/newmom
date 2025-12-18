package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.SalaryDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.SalaryDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.SalaryDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.SalaryDetailViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.SalaryDetailBiz;
import com.cnatii.mom.report.dao.SalaryDetailDao;
import com.cnatii.mom.report.entity.SalaryDetail;
import com.cnatii.mom.report.mapper.SalaryDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 财务工资表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class SalaryDetailBizImpl extends ServiceImpl<SalaryDetailDao, SalaryDetail> implements SalaryDetailBiz {

    private final SalaryDetailDao dao;

    @Autowired(required = false)
    public SalaryDetailBizImpl(SalaryDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增财务工资表信息
     *
     * @param addSalaryDetailDto 新增财务工资表信息
     * @return 新增财务工资表信息
     */
    @Override
    public Boolean add(SalaryDetailAddDto addSalaryDetailDto) {
        SalaryDetail info = SalaryDetailMapper.INSTANCE.addDto2Entity(addSalaryDetailDto);
        if (addSalaryDetailDto.getIsAutoFillSpecial() != null && addSalaryDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSalaryDetailDto.getIsAutoFill() != null && addSalaryDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setSalaryType(StringUtils.defaultString(info.getSalaryType()));
        info.setDept(StringUtils.defaultString(info.getDept()));
        info.setBankAccountNumber(StringUtils.defaultString(info.getBankAccountNumber()));
        info.setSignature(StringUtils.defaultString(info.getSignature()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增财务工资表信息
     *
     * @param addSalaryDetailDtoList 批量新增财务工资表信息
     * @return 批量新增财务工资表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SalaryDetailAddDto> addSalaryDetailDtoList) {
        List<SalaryDetail> infoList = SalaryDetailMapper.INSTANCE.addDtoList2Entity(addSalaryDetailDtoList);
        if (addSalaryDetailDtoList.get(0).getIsAutoFill() != null && addSalaryDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSalaryDetailDtoList.get(0).getIsAutoFillSpecial() != null && addSalaryDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SalaryDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setSalaryType(StringUtils.defaultString(info.getSalaryType()));
            info.setDept(StringUtils.defaultString(info.getDept()));
            info.setBankAccountNumber(StringUtils.defaultString(info.getBankAccountNumber()));
            info.setSignature(StringUtils.defaultString(info.getSignature()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新财务工资表信息
     *
     * @param modifySalaryDetailDto 更新财务工资表信息
     * @return 更新财务工资表信息
     */
    @Override
    public Boolean update(SalaryDetailModifyDto modifySalaryDetailDto) {
        SalaryDetail info = SalaryDetailMapper.INSTANCE.modifyDto2Entity(modifySalaryDetailDto);
        if (modifySalaryDetailDto.getIsAutoFillSpecial() != null && modifySalaryDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySalaryDetailDto.getIsAutoFill() != null && modifySalaryDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SalaryDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SalaryDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除财务工资表信息
     *
     * @param id 财务工资表Id
     * @return 删除财务工资表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SalaryDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SalaryDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询财务工资表 信息
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表 信息
     */
    @Override
    public SalaryDetail queryByModel(SalaryDetailQueryDto querySalaryDetailDto) {
        QueryWrapper<SalaryDetail> queryWrapper = buildQueryWrapper(querySalaryDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据财务工资表ID查询财务工资表信息
     *
     * @param id 财务工资表ID
     * @return 根据财务工资表ID查询财务工资表信息
     */
    @Override
    public SalaryDetail queryById(String id) {
        QueryWrapper<SalaryDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SalaryDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询财务工资表列表（不分页）
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表列表
     */
    @Override
    public List<SalaryDetail> queryList(SalaryDetailQueryDto querySalaryDetailDto) {

        // 1、查询财务工资表列表信息
        return dao.selectList(buildQueryWrapper(querySalaryDetailDto));
    }


    /**
     * 分页查询财务工资表列表
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表列表
     */
    @Override
    public PageInfo<SalaryDetailViewDto> querySalaryDetailPage(SalaryDetailQueryDto querySalaryDetailDto) {
        if (querySalaryDetailDto.getIndex() != null && querySalaryDetailDto.getSize() != null) {
            PageHelper.startPage(querySalaryDetailDto.getIndex(), querySalaryDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询财务工资表列表信息
        List<SalaryDetail> infoList = dao.selectList(buildQueryWrapper(querySalaryDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SalaryDetail> srcPageInfo = new PageInfo<>(infoList);

        return SalaryDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<SalaryDetail> buildQueryWrapper(SalaryDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
