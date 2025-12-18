package com.cnatii.mom.third.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.third.biz.ThirdApiKeyBiz;
import com.cnatii.mom.third.dao.ThirdApiKeyDao;
import com.cnatii.mom.third.entity.ThirdApiKey;
import com.cnatii.mom.third.mapper.ThirdApiKeyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 三方API密钥表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Service
public class ThirdApiKeyBizImpl extends ServiceImpl<ThirdApiKeyDao, ThirdApiKey> implements ThirdApiKeyBiz {

    private final ThirdApiKeyDao dao;

    @Autowired(required = false)
    public ThirdApiKeyBizImpl(ThirdApiKeyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增三方API密钥表信息
     *
     * @param addThirdApiKeyDto 新增三方API密钥表信息
     * @return 新增三方API密钥表信息
     */
    @Override
    public Boolean add(ThirdApiKeyAddDto addThirdApiKeyDto) {
        ThirdApiKey info = ThirdApiKeyMapper.INSTANCE.addDto2Entity(addThirdApiKeyDto);
        if (addThirdApiKeyDto.getIsAutoFillSpecial() != null && addThirdApiKeyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addThirdApiKeyDto.getIsAutoFill() != null && addThirdApiKeyDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAppId(StringUtils.defaultString(info.getAppId()));
        info.setAppName(StringUtils.defaultString(info.getAppName()));
        info.setAppSecret(StringUtils.defaultString(info.getAppSecret()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增三方API密钥表信息
     *
     * @param addThirdApiKeyDtoList 批量新增三方API密钥表信息
     * @return 批量新增三方API密钥表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ThirdApiKeyAddDto> addThirdApiKeyDtoList) {
        List<ThirdApiKey> infoList = ThirdApiKeyMapper.INSTANCE.addDtoList2Entity(addThirdApiKeyDtoList);
        if (addThirdApiKeyDtoList.get(0).getIsAutoFill() != null && addThirdApiKeyDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addThirdApiKeyDtoList.get(0).getIsAutoFillSpecial() != null && addThirdApiKeyDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ThirdApiKey info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAppId(StringUtils.defaultString(info.getAppId()));
            info.setAppName(StringUtils.defaultString(info.getAppName()));
            info.setAppSecret(StringUtils.defaultString(info.getAppSecret()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新三方API密钥表信息
     *
     * @param modifyThirdApiKeyDto 更新三方API密钥表信息
     * @return 更新三方API密钥表信息
     */
    @Override
    public Boolean update(ThirdApiKeyModifyDto modifyThirdApiKeyDto) {
        ThirdApiKey info = ThirdApiKeyMapper.INSTANCE.modifyDto2Entity(modifyThirdApiKeyDto);
        if (modifyThirdApiKeyDto.getIsAutoFillSpecial() != null && modifyThirdApiKeyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyThirdApiKeyDto.getIsAutoFill() != null && modifyThirdApiKeyDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ThirdApiKey> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ThirdApiKey::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除三方API密钥表信息
     *
     * @param id 三方API密钥表Id
     * @return 删除三方API密钥表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ThirdApiKey> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ThirdApiKey::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询三方API密钥表 信息
     *
     * @param queryThirdApiKeyDto 查询三方API密钥表dto
     * @return 三方API密钥表 信息
     */
    @Override
    public ThirdApiKey queryByModel(ThirdApiKeyQueryDto queryThirdApiKeyDto) {
        QueryWrapper<ThirdApiKey> queryWrapper = buildQueryWrapper(queryThirdApiKeyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据三方API密钥表ID查询三方API密钥表信息
     *
     * @param id 三方API密钥表ID
     * @return 根据三方API密钥表ID查询三方API密钥表信息
     */
    @Override
    public ThirdApiKey queryById(String id) {
        QueryWrapper<ThirdApiKey> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ThirdApiKey::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询三方API密钥表列表（不分页）
     *
     * @param queryThirdApiKeyDto 查询三方API密钥表dto
     * @return 三方API密钥表列表
     */
    @Override
    public List<ThirdApiKey> queryList(ThirdApiKeyQueryDto queryThirdApiKeyDto) {

        // 1、查询三方API密钥表列表信息
        return dao.selectList(buildQueryWrapper(queryThirdApiKeyDto));
    }


    /**
     * 分页查询三方API密钥表列表
     *
     * @param queryThirdApiKeyDto 查询三方API密钥表dto
     * @return 三方API密钥表列表
     */
    @Override
    public PageInfo<ThirdApiKeyViewDto> queryThirdApiKeyPage(ThirdApiKeyQueryDto queryThirdApiKeyDto) {
        if (queryThirdApiKeyDto.getIndex() != null && queryThirdApiKeyDto.getSize() != null) {
            PageHelper.startPage(queryThirdApiKeyDto.getIndex(), queryThirdApiKeyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询三方API密钥表列表信息
        List<ThirdApiKey> infoList = dao.selectList(buildQueryWrapper(queryThirdApiKeyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ThirdApiKey> srcPageInfo = new PageInfo<>(infoList);

        return ThirdApiKeyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ThirdApiKey> buildQueryWrapper(ThirdApiKeyQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
