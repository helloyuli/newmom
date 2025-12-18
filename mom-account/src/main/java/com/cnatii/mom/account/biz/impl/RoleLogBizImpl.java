package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.RoleLogBiz;
import com.cnatii.mom.account.dao.RoleLogDao;
import com.cnatii.mom.account.entity.RoleLog;
import com.cnatii.mom.account.mapper.RoleLogMapper;
import com.cnatii.mom.common.account.dto.add.RoleLogAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleLogModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 角色调整记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@Service
public class RoleLogBizImpl extends ServiceImpl<RoleLogDao, RoleLog> implements RoleLogBiz {

    private final RoleLogDao dao;

    @Autowired(required = false)
    public RoleLogBizImpl(RoleLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增角色调整记录表信息
     *
     * @param addRoleLogDto 新增角色调整记录表信息
     * @return 新增角色调整记录表信息
     */
    @Override
    public Boolean add(RoleLogAddDto addRoleLogDto) {
        RoleLog info = RoleLogMapper.INSTANCE.addDto2Entity(addRoleLogDto);
        if (addRoleLogDto.getIsAutoFillSpecial() != null && addRoleLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRoleLogDto.getIsAutoFill() != null && addRoleLogDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRoleId(StringUtils.defaultString(info.getRoleId()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增角色调整记录表信息
     *
     * @param addRoleLogDtoList 批量新增角色调整记录表信息
     * @return 批量新增角色调整记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RoleLogAddDto> addRoleLogDtoList) {
        List<RoleLog> infoList = RoleLogMapper.INSTANCE.addDtoList2Entity(addRoleLogDtoList);
        if (addRoleLogDtoList.get(0).getIsAutoFill() != null && addRoleLogDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRoleLogDtoList.get(0).getIsAutoFillSpecial() != null && addRoleLogDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RoleLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRoleId(StringUtils.defaultString(info.getRoleId()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新角色调整记录表信息
     *
     * @param modifyRoleLogDto 更新角色调整记录表信息
     * @return 更新角色调整记录表信息
     */
    @Override
    public Boolean update(RoleLogModifyDto modifyRoleLogDto) {
        RoleLog info = RoleLogMapper.INSTANCE.modifyDto2Entity(modifyRoleLogDto);
        if (modifyRoleLogDto.getIsAutoFillSpecial() != null && modifyRoleLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRoleLogDto.getIsAutoFill() != null && modifyRoleLogDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RoleLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RoleLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除角色调整记录表信息
     *
     * @param id 角色调整记录表Id
     * @return 删除角色调整记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RoleLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询角色调整记录表 信息
     *
     * @param queryRoleLogDto 查询角色调整记录表dto
     * @return 角色调整记录表 信息
     */
    @Override
    public RoleLog queryByModel(RoleLogQueryDto queryRoleLogDto) {
        QueryWrapper<RoleLog> queryWrapper = buildQueryWrapper(queryRoleLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据角色调整记录表ID查询角色调整记录表信息
     *
     * @param id 角色调整记录表ID
     * @return 根据角色调整记录表ID查询角色调整记录表信息
     */
    @Override
    public RoleLog queryById(String id) {
        QueryWrapper<RoleLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询角色调整记录表列表（不分页）
     *
     * @param queryRoleLogDto 查询角色调整记录表dto
     * @return 角色调整记录表列表
     */
    @Override
    public List<RoleLog> queryList(RoleLogQueryDto queryRoleLogDto) {

        // 1、查询角色调整记录表列表信息
        return dao.selectList(buildQueryWrapper(queryRoleLogDto));
    }


    /**
     * 分页查询角色调整记录表列表
     *
     * @param queryRoleLogDto 查询角色调整记录表dto
     * @return 角色调整记录表列表
     */
    @Override
    public PageInfo<RoleLogViewDto> queryRoleLogPage(RoleLogQueryDto queryRoleLogDto) {
        if (queryRoleLogDto.getIndex() != null && queryRoleLogDto.getSize() != null) {
            PageHelper.startPage(queryRoleLogDto.getIndex(), queryRoleLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询角色调整记录表列表信息
        List<RoleLog> infoList = dao.selectList(buildQueryWrapper(queryRoleLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RoleLog> srcPageInfo = new PageInfo<>(infoList);

        return RoleLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询角色调整记录表条件信息
     *
     * @param queryRoleLogDto 查询角色调整记录表dto
     * @return 查询角色调整记录表条件
     */
    private QueryWrapper<RoleLog> buildQueryWrapper(RoleLogQueryDto queryRoleLogDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryRoleLogDto);
    }
}
