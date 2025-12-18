package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.DeptBiz;
import com.cnatii.mom.account.dao.DeptDao;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.mapper.DeptMapper;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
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
 * 部门表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Service
public class DeptBizImpl extends ServiceImpl<DeptDao, Dept> implements DeptBiz {

    private final DeptDao dao;

    @Autowired(required = false)
    public DeptBizImpl(DeptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增部门表信息
     *
     * @param addAccountDeptDto 新增部门表信息
     * @return 新增部门表信息
     */
    @Override
    public String add(AccountDeptAddDto addAccountDeptDto) {
        Dept info = DeptMapper.INSTANCE.addDto2Entity(addAccountDeptDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
        info.setParentId(StringUtils.defaultString(info.getParentId()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增部门表信息
     *
     * @param addAccountDeptDtoList 批量新增部门表信息
     * @return 批量新增部门表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountDeptAddDto> addAccountDeptDtoList) {
        List<Dept> infoList = DeptMapper.INSTANCE.addDtoList2Entity(addAccountDeptDtoList);
        for (Dept info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
            info.setParentId(StringUtils.defaultString(info.getParentId()));
        }
        VOUtil.fillCreateList(infoList);
        saveBatch(infoList);
        return true;
    }


    /**
     * 更新部门表信息
     *
     * @param modifyAccountDeptDto 更新部门表信息
     * @return 更新部门表信息
     */
    @Override
    public Boolean update(AccountDeptModifyDto modifyAccountDeptDto) {
        Dept info = DeptMapper.INSTANCE.modifyDto2Entity(modifyAccountDeptDto);

        UpdateWrapper<Dept> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Dept::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除部门表信息
     *
     * @param id 部门表Id
     * @return 删除部门表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Dept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dept::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询部门表 信息
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表 信息
     */
    @Override
    public Dept queryByModel(AccountDeptQueryDto queryAccountDeptDto) {
        QueryWrapper<Dept> queryWrapper = buildQueryWrapper(queryAccountDeptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据部门表ID查询部门表信息
     *
     * @param id 部门表ID
     * @return 根据部门表ID查询部门表信息
     */
    @Override
    public Dept queryById(String id) {
        QueryWrapper<Dept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dept::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询部门表列表（不分页）
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表列表
     */
    @Override
    public List<Dept> queryList(AccountDeptQueryDto queryAccountDeptDto) {

        // 1、查询部门表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountDeptDto));
    }


    /**
     * 分页查询部门表列表
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表列表
     */
    @Override
    public PageInfo<AccountDeptViewDto> queryAccountDeptPage(AccountDeptQueryDto queryAccountDeptDto) {
        if (queryAccountDeptDto.getIndex() != null && queryAccountDeptDto.getSize() != null) {
            PageHelper.startPage(queryAccountDeptDto.getIndex(), queryAccountDeptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询部门表列表信息
        List<Dept> infoList = dao.selectList(buildQueryWrapper(queryAccountDeptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Dept> srcPageInfo = new PageInfo<>(infoList);

        return DeptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询部门表条件信息
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 查询部门表条件
     */
    private QueryWrapper<Dept> buildQueryWrapper(AccountDeptQueryDto queryAccountDeptDto) {
        QueryWrapper<Dept> qw = QueryWrapperUtil.buildQueryWrapper(queryAccountDeptDto);
        if (StrUtil.isNotBlank(queryAccountDeptDto.getRightWholeCode())) {
            qw.likeRight("whole_code", queryAccountDeptDto.getRightWholeCode());
        }
        if (CollUtil.isNotEmpty(queryAccountDeptDto.getNeIdList())) {
            qw.notIn("id", queryAccountDeptDto.getNeIdList());
        }
        if (CollUtil.isNotEmpty(queryAccountDeptDto.getWholeCodeList())) {
            for (int i = 0; i < queryAccountDeptDto.getWholeCodeList().size(); i++) {
                if (i == queryAccountDeptDto.getWholeCodeList().size() - 1) {
                    qw.like("whole_code", queryAccountDeptDto.getWholeCodeList().get(i));
                } else {
                    qw.like("whole_code", queryAccountDeptDto.getWholeCodeList().get(i)).or();
                }
            }
        }
        if (Boolean.TRUE.equals(queryAccountDeptDto.getParentIdNullFlag())) {
            qw.eq("parent_id", "");
        }
        if (Boolean.FALSE.equals(queryAccountDeptDto.getParentIdNullFlag())) {
            qw.ne("parent_id", "");
        }
        qw.orderByDesc("id");
        return qw;
    }
}
