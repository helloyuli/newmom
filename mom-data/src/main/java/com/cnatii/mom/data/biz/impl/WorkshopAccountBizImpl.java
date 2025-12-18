package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.WorkshopAccountBiz;
import com.cnatii.mom.data.dao.WorkshopAccountDao;
import com.cnatii.mom.data.entity.WorkshopAccount;
import com.cnatii.mom.data.mapper.WorkshopAccountMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工段用户关联表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Service
public class WorkshopAccountBizImpl extends ServiceImpl<WorkshopAccountDao, WorkshopAccount> implements WorkshopAccountBiz {

    private final WorkshopAccountDao dao;

    @Autowired(required = false)
    public WorkshopAccountBizImpl(WorkshopAccountDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工段用户关联表信息
     *
     * @param addWorkshopAccountDto 新增工段用户关联表信息
     * @return 新增工段用户关联表信息
     */
    @Override
    public Boolean add(WorkshopAccountAddDto addWorkshopAccountDto) {
        WorkshopAccount info = WorkshopAccountMapper.INSTANCE.addDto2Entity(addWorkshopAccountDto);
        if (addWorkshopAccountDto.getIsAutoFillSpecial() != null && addWorkshopAccountDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWorkshopAccountDto.getIsAutoFill() != null && addWorkshopAccountDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDataWorkshopCode(StringUtils.defaultString(info.getDataWorkshopCode()));
        info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
        info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
        info.setAccountUserId(StringUtils.defaultString(info.getAccountUserId()));
        info.setAccountUserName(StringUtils.defaultString(info.getAccountUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工段用户关联表信息
     *
     * @param addWorkshopAccountDtoList 批量新增工段用户关联表信息
     * @return 批量新增工段用户关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WorkshopAccountAddDto> addWorkshopAccountDtoList) {
        List<WorkshopAccount> infoList = WorkshopAccountMapper.INSTANCE.addDtoList2Entity(addWorkshopAccountDtoList);
        if (addWorkshopAccountDtoList.get(0).getIsAutoFill() != null && addWorkshopAccountDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWorkshopAccountDtoList.get(0).getIsAutoFillSpecial() != null && addWorkshopAccountDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WorkshopAccount info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDataWorkshopCode(StringUtils.defaultString(info.getDataWorkshopCode()));
            info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
            info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
            info.setAccountUserId(StringUtils.defaultString(info.getAccountUserId()));
            info.setAccountUserName(StringUtils.defaultString(info.getAccountUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工段用户关联表信息
     *
     * @param modifyWorkshopAccountDto 更新工段用户关联表信息
     * @return 更新工段用户关联表信息
     */
    @Override
    public Boolean update(WorkshopAccountModifyDto modifyWorkshopAccountDto) {
        WorkshopAccount info = WorkshopAccountMapper.INSTANCE.modifyDto2Entity(modifyWorkshopAccountDto);
        if (modifyWorkshopAccountDto.getIsAutoFillSpecial() != null && modifyWorkshopAccountDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWorkshopAccountDto.getIsAutoFill() != null && modifyWorkshopAccountDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WorkshopAccount> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WorkshopAccount::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工段用户关联表信息
     *
     * @param id 工段用户关联表Id
     * @return 删除工段用户关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WorkshopAccount> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkshopAccount::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工段用户关联表 信息
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表 信息
     */
    @Override
    public WorkshopAccount queryByModel(WorkshopAccountQueryDto queryWorkshopAccountDto) {
        QueryWrapper<WorkshopAccount> queryWrapper = buildQueryWrapper(queryWorkshopAccountDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工段用户关联表ID查询工段用户关联表信息
     *
     * @param id 工段用户关联表ID
     * @return 根据工段用户关联表ID查询工段用户关联表信息
     */
    @Override
    public WorkshopAccount queryById(String id) {
        QueryWrapper<WorkshopAccount> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkshopAccount::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工段用户关联表列表（不分页）
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表列表
     */
    @Override
    public List<WorkshopAccount> queryList(WorkshopAccountQueryDto queryWorkshopAccountDto) {

        // 1、查询工段用户关联表列表信息
        return dao.selectList(buildQueryWrapper(queryWorkshopAccountDto));
    }


    /**
     * 分页查询工段用户关联表列表
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表列表
     */
    @Override
    public PageInfo<WorkshopAccountViewDto> queryWorkshopAccountPage(WorkshopAccountQueryDto queryWorkshopAccountDto) {
        if (queryWorkshopAccountDto.getIndex() != null && queryWorkshopAccountDto.getSize() != null) {
            PageHelper.startPage(queryWorkshopAccountDto.getIndex(), queryWorkshopAccountDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工段用户关联表列表信息
        List<WorkshopAccount> infoList = dao.selectList(buildQueryWrapper(queryWorkshopAccountDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkshopAccount> srcPageInfo = new PageInfo<>(infoList);

        return WorkshopAccountMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工段用户关联表条件信息
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 查询工段用户关联表条件
     */
    private QueryWrapper<WorkshopAccount> buildQueryWrapper(WorkshopAccountQueryDto queryWorkshopAccountDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryWorkshopAccountDto);
    }
}
