package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.QualityReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.wms.dao.QualityReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.mapper.QualityReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS检验单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Service
public class QualityReceiptBizImpl extends ServiceImpl<QualityReceiptDao, QualityReceipt> implements QualityReceiptBiz {

    private final QualityReceiptDao dao;

    @Autowired(required = false)
    public QualityReceiptBizImpl(QualityReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS检验单信息
     *
     * @param addQualityReceiptDto 新增WMS检验单信息
     * @return 新增WMS检验单信息
     */
    @Override
    public Boolean add(QualityReceiptAddDto addQualityReceiptDto) {
        QualityReceipt info = QualityReceiptMapper.INSTANCE.addDto2Entity(addQualityReceiptDto);
        if (addQualityReceiptDto.getIsAutoFillSpecial() != null && addQualityReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addQualityReceiptDto.getIsAutoFill() != null && addQualityReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setQualityCode(StringUtils.defaultString(info.getQualityCode()));
        info.setDeliveryId(StringUtils.defaultString(info.getDeliveryId()));
        info.setAppearanceQualityDispose(StringUtils.defaultString(info.getAppearanceQualityDispose()));
        info.setAppearanceQualityUser(StringUtils.defaultString(info.getAppearanceQualityUser()));
        info.setAppearanceRemarks(StringUtils.defaultString(info.getAppearanceRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS检验单信息
     *
     * @param addQualityReceiptDtoList 批量新增WMS检验单信息
     * @return 批量新增WMS检验单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityReceiptAddDto> addQualityReceiptDtoList) {
        List<QualityReceipt> infoList = QualityReceiptMapper.INSTANCE.addDtoList2Entity(addQualityReceiptDtoList);
        if (addQualityReceiptDtoList.get(0).getIsAutoFill() != null && addQualityReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (QualityReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setQualityCode(StringUtils.defaultString(info.getQualityCode()));
            info.setDeliveryId(StringUtils.defaultString(info.getDeliveryId()));
            info.setAppearanceQualityDispose(StringUtils.defaultString(info.getAppearanceQualityDispose()));
            info.setAppearanceQualityUser(StringUtils.defaultString(info.getAppearanceQualityUser()));
            info.setAppearanceRemarks(StringUtils.defaultString(info.getAppearanceRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS检验单信息
     *
     * @param modifyQualityReceiptDto 更新WMS检验单信息
     * @return 更新WMS检验单信息
     */
    @Override
    public Boolean update(QualityReceiptModifyDto modifyQualityReceiptDto) {
        QualityReceipt info = QualityReceiptMapper.INSTANCE.modifyDto2Entity(modifyQualityReceiptDto);
        if (modifyQualityReceiptDto.getIsAutoFillSpecial() != null && modifyQualityReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyQualityReceiptDto.getIsAutoFill() != null && modifyQualityReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<QualityReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS检验单信息
     *
     * @param id WMS检验单Id
     * @return 删除WMS检验单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS检验单 信息
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单 信息
     */
    @Override
    public QualityReceipt queryByModel(QualityReceiptQueryDto queryQualityReceiptDto) {
        QueryWrapper<QualityReceipt> queryWrapper = buildQueryWrapper(queryQualityReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS检验单ID查询WMS检验单信息
     *
     * @param id WMS检验单ID
     * @return 根据WMS检验单ID查询WMS检验单信息
     */
    @Override
    public QualityReceipt queryById(String id) {
        QueryWrapper<QualityReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS检验单列表（不分页）
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单列表
     */
    @Override
    public List<QualityReceipt> queryList(QualityReceiptQueryDto queryQualityReceiptDto) {

        // 1、查询WMS检验单列表信息
        return dao.selectList(buildQueryWrapper(queryQualityReceiptDto));
    }


    /**
     * 分页查询WMS检验单列表
     *
     * @param queryQualityReceiptDto 查询WMS检验单dto
     * @return WMS检验单列表
     */
    @Override
    public PageInfo<QualityReceiptViewDto> queryQualityReceiptPage(QualityReceiptQueryDto queryQualityReceiptDto) {
        if (queryQualityReceiptDto.getIndex() != null && queryQualityReceiptDto.getSize() != null) {
            PageHelper.startPage(queryQualityReceiptDto.getIndex(), queryQualityReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS检验单列表信息
        List<QualityReceipt> infoList = dao.selectList(buildQueryWrapper(queryQualityReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityReceipt> srcPageInfo = new PageInfo<>(infoList);

        return QualityReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<QualityReceipt> buildQueryWrapper(QualityReceiptQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
