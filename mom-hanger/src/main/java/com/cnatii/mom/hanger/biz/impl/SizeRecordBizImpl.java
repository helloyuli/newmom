package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.modify.SizeRecordModifyDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.SizeRecordBiz;
import com.cnatii.mom.hanger.dao.SizeRecordDao;
import com.cnatii.mom.hanger.entity.SizeRecord;
import com.cnatii.mom.hanger.mapper.SizeRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线外质检尺码记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Service
public class SizeRecordBizImpl extends ServiceImpl<SizeRecordDao, SizeRecord> implements SizeRecordBiz {

    private final SizeRecordDao dao;

    @Autowired(required = false)
    public SizeRecordBizImpl(SizeRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线外质检尺码记录表信息
     *
     * @param addSizeRecordDto 新增线外质检尺码记录表信息
     * @return 新增线外质检尺码记录表信息
     */
    @Override
    public Boolean add(SizeRecordAddDto addSizeRecordDto) {
        SizeRecord info = SizeRecordMapper.INSTANCE.addDto2Entity(addSizeRecordDto);
        if (addSizeRecordDto.getIsAutoFillSpecial() != null && addSizeRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSizeRecordDto.getIsAutoFill() != null && addSizeRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线外质检尺码记录表信息
     *
     * @param addSizeRecordDtoList 批量新增线外质检尺码记录表信息
     * @return 批量新增线外质检尺码记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SizeRecordAddDto> addSizeRecordDtoList) {
        List<SizeRecord> infoList = SizeRecordMapper.INSTANCE.addDtoList2Entity(addSizeRecordDtoList);
        if (addSizeRecordDtoList.get(0).getIsAutoFill() != null && addSizeRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSizeRecordDtoList.get(0).getIsAutoFillSpecial() != null && addSizeRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SizeRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线外质检尺码记录表信息
     *
     * @param modifySizeRecordDto 更新线外质检尺码记录表信息
     * @return 更新线外质检尺码记录表信息
     */
    @Override
    public Boolean update(SizeRecordModifyDto modifySizeRecordDto) {
        SizeRecord info = SizeRecordMapper.INSTANCE.modifyDto2Entity(modifySizeRecordDto);
        if (modifySizeRecordDto.getIsAutoFillSpecial() != null && modifySizeRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySizeRecordDto.getIsAutoFill() != null && modifySizeRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SizeRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SizeRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线外质检尺码记录表信息
     *
     * @param id 线外质检尺码记录表Id
     * @return 删除线外质检尺码记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SizeRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线外质检尺码记录表 信息
     *
     * @param querySizeRecordDto 查询线外质检尺码记录表dto
     * @return 线外质检尺码记录表 信息
     */
    @Override
    public SizeRecord queryByModel(SizeRecordQueryDto querySizeRecordDto) {
        QueryWrapper<SizeRecord> queryWrapper = buildQueryWrapper(querySizeRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线外质检尺码记录表ID查询线外质检尺码记录表信息
     *
     * @param id 线外质检尺码记录表ID
     * @return 根据线外质检尺码记录表ID查询线外质检尺码记录表信息
     */
    @Override
    public SizeRecord queryById(String id) {
        QueryWrapper<SizeRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线外质检尺码记录表列表（不分页）
     *
     * @param querySizeRecordDto 查询线外质检尺码记录表dto
     * @return 线外质检尺码记录表列表
     */
    @Override
    public List<SizeRecord> queryList(SizeRecordQueryDto querySizeRecordDto) {

        // 1、查询线外质检尺码记录表列表信息
        return dao.selectList(buildQueryWrapper(querySizeRecordDto));
    }


    /**
     * 分页查询线外质检尺码记录表列表
     *
     * @param querySizeRecordDto 查询线外质检尺码记录表dto
     * @return 线外质检尺码记录表列表
     */
    @Override
    public PageInfo<SizeRecordViewDto> querySizeRecordPage(SizeRecordQueryDto querySizeRecordDto) {
        if (querySizeRecordDto.getIndex() != null && querySizeRecordDto.getSize() != null) {
            PageHelper.startPage(querySizeRecordDto.getIndex(), querySizeRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线外质检尺码记录表列表信息
        List<SizeRecord> infoList = dao.selectList(buildQueryWrapper(querySizeRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SizeRecord> srcPageInfo = new PageInfo<>(infoList);

        return SizeRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询线外质检尺码记录表条件信息
     *
     * @param querySizeRecordDto 查询线外质检尺码记录表dto
     * @return 查询线外质检尺码记录表条件
     */
    private QueryWrapper<SizeRecord> buildQueryWrapper(SizeRecordQueryDto querySizeRecordDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySizeRecordDto);
    }
}
