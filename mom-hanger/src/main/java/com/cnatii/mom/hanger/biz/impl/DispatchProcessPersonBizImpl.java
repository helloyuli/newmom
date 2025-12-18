package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.DispatchProcessPersonBiz;
import com.cnatii.mom.hanger.dao.DispatchProcessPersonDao;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.cnatii.mom.hanger.mapper.DispatchProcessPersonMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 派工工序员工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchProcessPersonBizImpl extends ServiceImpl<DispatchProcessPersonDao, DispatchProcessPerson> implements DispatchProcessPersonBiz {

    private final DispatchProcessPersonDao dao;

    @Autowired(required = false)
    public DispatchProcessPersonBizImpl(DispatchProcessPersonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增派工工序员工表信息
     *
     * @param addDispatchProcessPersonDto 新增派工工序员工表信息
     * @return 新增派工工序员工表信息
     */
    @Override
    public Boolean add(DispatchProcessPersonAddDto addDispatchProcessPersonDto) {
        DispatchProcessPerson info = DispatchProcessPersonMapper.INSTANCE.addDto2Entity(addDispatchProcessPersonDto);
        if (addDispatchProcessPersonDto.getIsAutoFillSpecial() != null && addDispatchProcessPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDispatchProcessPersonDto.getIsAutoFill() != null && addDispatchProcessPersonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setDispatchProcessId(StringUtils.defaultString(info.getDispatchProcessId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setUserWorkNo(StringUtils.defaultString(info.getUserWorkNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增派工工序员工表信息
     *
     * @param addDispatchProcessPersonDtoList 批量新增派工工序员工表信息
     * @return 批量新增派工工序员工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DispatchProcessPersonAddDto> addDispatchProcessPersonDtoList) {
        List<DispatchProcessPerson> infoList = DispatchProcessPersonMapper.INSTANCE.addDtoList2Entity(addDispatchProcessPersonDtoList);
        if (addDispatchProcessPersonDtoList.get(0).getIsAutoFill() != null && addDispatchProcessPersonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDispatchProcessPersonDtoList.get(0).getIsAutoFillSpecial() != null && addDispatchProcessPersonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DispatchProcessPerson info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setDispatchProcessId(StringUtils.defaultString(info.getDispatchProcessId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setUserWorkNo(StringUtils.defaultString(info.getUserWorkNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新派工工序员工表信息
     *
     * @param modifyDispatchProcessPersonDto 更新派工工序员工表信息
     * @return 更新派工工序员工表信息
     */
    @Override
    public Boolean update(DispatchProcessPersonModifyDto modifyDispatchProcessPersonDto) {
        DispatchProcessPerson info = DispatchProcessPersonMapper.INSTANCE.modifyDto2Entity(modifyDispatchProcessPersonDto);
        if (modifyDispatchProcessPersonDto.getIsAutoFillSpecial() != null && modifyDispatchProcessPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDispatchProcessPersonDto.getIsAutoFill() != null && modifyDispatchProcessPersonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DispatchProcessPerson> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DispatchProcessPerson::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除派工工序员工表信息
     *
     * @param id 派工工序员工表Id
     * @return 删除派工工序员工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DispatchProcessPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchProcessPerson::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询派工工序员工表 信息
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表 信息
     */
    @Override
    public DispatchProcessPerson queryByModel(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto) {
        QueryWrapper<DispatchProcessPerson> queryWrapper = buildQueryWrapper(queryDispatchProcessPersonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据派工工序员工表ID查询派工工序员工表信息
     *
     * @param id 派工工序员工表ID
     * @return 根据派工工序员工表ID查询派工工序员工表信息
     */
    @Override
    public DispatchProcessPerson queryById(String id) {
        QueryWrapper<DispatchProcessPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchProcessPerson::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询派工工序员工表列表（不分页）
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表列表
     */
    @Override
    public List<DispatchProcessPerson> queryList(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto) {

        // 1、查询派工工序员工表列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchProcessPersonDto));
    }


    /**
     * 分页查询派工工序员工表列表
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表列表
     */
    @Override
    public PageInfo<DispatchProcessPersonViewDto> queryDispatchProcessPersonPage(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto) {
        if (queryDispatchProcessPersonDto.getIndex() != null && queryDispatchProcessPersonDto.getSize() != null) {
            PageHelper.startPage(queryDispatchProcessPersonDto.getIndex(), queryDispatchProcessPersonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询派工工序员工表列表信息
        List<DispatchProcessPerson> infoList = dao.selectList(buildQueryWrapper(queryDispatchProcessPersonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DispatchProcessPerson> srcPageInfo = new PageInfo<>(infoList);

        return DispatchProcessPersonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询工序下分配的员工名单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchProcessPersonViewDto }>
     */
    @Override
    public List<DispatchProcessPersonViewDto> queryProcessExistsPersonList(DispatchProcessPersonQueryDto queryDto) {
        QueryWrapper<DispatchProcessPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", BooleanEnum.NO.getIntCode());
        if (CollUtil.isNotEmpty(queryDto.getUserIdList())) {
            queryWrapper.in("a.user_id", queryDto.getUserIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("a.user_id", queryDto.getUserId());
        }
        if (StrUtil.isNotBlank(queryDto.getNeProcessCode())) {
            queryWrapper.eq("b.process_code", queryDto.getNeProcessCode());
        }
        if (queryDto.getImportantProcessFlag() != null) {
            queryWrapper.eq("b.important_process_flag", queryDto.getImportantProcessFlag());
        }
        return dao.queryProcessExistsPersonList(queryWrapper);
    }


    /**
     * 组装查询派工工序员工表条件信息
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 查询派工工序员工表条件
     */
    private QueryWrapper<DispatchProcessPerson> buildQueryWrapper(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto) {
        QueryWrapper<DispatchProcessPerson> queryWrapper = new QueryWrapper<>();

        if (CollUtil.isNotEmpty(queryDispatchProcessPersonDto.getIdList())) {
            queryWrapper.in("id", queryDispatchProcessPersonDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryDispatchProcessPersonDto.getTenantId());
        }

        extracted(queryDispatchProcessPersonDto, queryWrapper);

        // 创建时间条件
        if (queryDispatchProcessPersonDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDispatchProcessPersonDto.getStartCreateTime());
        }
        if (queryDispatchProcessPersonDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDispatchProcessPersonDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryDispatchProcessPersonDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDispatchProcessPersonDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto, QueryWrapper<DispatchProcessPerson> queryWrapper) {
        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getDispatchId())) {
            queryWrapper.eq("dispatch_id", queryDispatchProcessPersonDto.getDispatchId());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getDispatchProcessId())) {
            queryWrapper.eq("dispatch_process_id", queryDispatchProcessPersonDto.getDispatchProcessId());
        }


        if (queryDispatchProcessPersonDto.getOpenFlag() != null) {
            queryWrapper.eq("open_flag", queryDispatchProcessPersonDto.getOpenFlag());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getUserId())) {
            queryWrapper.eq("user_id", queryDispatchProcessPersonDto.getUserId());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getUserName())) {
            queryWrapper.eq("user_name", queryDispatchProcessPersonDto.getUserName());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getUserWorkNo())) {
            queryWrapper.eq("user_work_no", queryDispatchProcessPersonDto.getUserWorkNo());
        }


        if (queryDispatchProcessPersonDto.getAllocationRatio() != null) {
            queryWrapper.eq("allocation_ratio", queryDispatchProcessPersonDto.getAllocationRatio());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getCreator())) {
            queryWrapper.eq("creator", queryDispatchProcessPersonDto.getCreator());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getCreateName())) {
            queryWrapper.eq("create_name", queryDispatchProcessPersonDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getUpdater())) {
            queryWrapper.eq("updater", queryDispatchProcessPersonDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessPersonDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryDispatchProcessPersonDto.getUpdateName());
        }


        if (queryDispatchProcessPersonDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryDispatchProcessPersonDto.getUpdateTime());
        }


        if (queryDispatchProcessPersonDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryDispatchProcessPersonDto.getDelFlag());
        }
    }
}
