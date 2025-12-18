package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessPersonBiz;
import com.cnatii.mom.product.dao.ModelAnalysisDispatchProcessPersonDao;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessPersonMapper;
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
 * 工序派工员工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchProcessPersonBizImpl extends ServiceImpl<ModelAnalysisDispatchProcessPersonDao, ModelAnalysisDispatchProcessPerson> implements ModelAnalysisDispatchProcessPersonBiz {

    private final ModelAnalysisDispatchProcessPersonDao dao;

    @Autowired(required = false)
    public ModelAnalysisDispatchProcessPersonBizImpl(ModelAnalysisDispatchProcessPersonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序派工员工表信息
     *
     * @param addModelAnalysisDispatchProcessPersonDto 新增工序派工员工表信息
     * @return 新增工序派工员工表信息
     */
    @Override
    public Boolean add(ModelAnalysisDispatchProcessPersonAddDto addModelAnalysisDispatchProcessPersonDto) {
        ModelAnalysisDispatchProcessPerson info = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.addDto2Entity(addModelAnalysisDispatchProcessPersonDto);
        if (addModelAnalysisDispatchProcessPersonDto.getIsAutoFillSpecial() != null && addModelAnalysisDispatchProcessPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setDispatchProcessId(StringUtils.defaultString(info.getDispatchProcessId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setUserWorkNo(StringUtils.defaultString(info.getUserWorkNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序派工员工表信息
     *
     * @param addModelAnalysisDispatchProcessPersonDtoList 批量新增工序派工员工表信息
     * @return 批量新增工序派工员工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisDispatchProcessPersonAddDto> addModelAnalysisDispatchProcessPersonDtoList) {
        List<ModelAnalysisDispatchProcessPerson> infoList = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.addDtoList2Entity(addModelAnalysisDispatchProcessPersonDtoList);
        if (addModelAnalysisDispatchProcessPersonDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisDispatchProcessPersonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelAnalysisDispatchProcessPerson info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setDispatchProcessId(StringUtils.defaultString(info.getDispatchProcessId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setUserWorkNo(StringUtils.defaultString(info.getUserWorkNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工序派工员工表信息
     *
     * @param modifyModelAnalysisDispatchProcessPersonDto 更新工序派工员工表信息
     * @return 更新工序派工员工表信息
     */
    @Override
    public Boolean update(ModelAnalysisDispatchProcessPersonModifyDto modifyModelAnalysisDispatchProcessPersonDto) {
        ModelAnalysisDispatchProcessPerson info = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisDispatchProcessPersonDto);
        if (modifyModelAnalysisDispatchProcessPersonDto.getIsAutoFillSpecial() != null && modifyModelAnalysisDispatchProcessPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisDispatchProcessPerson> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisDispatchProcessPerson::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序派工员工表信息
     *
     * @param id 工序派工员工表Id
     * @return 删除工序派工员工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisDispatchProcessPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatchProcessPerson::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序派工员工表 信息
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表 信息
     */
    @Override
    public ModelAnalysisDispatchProcessPerson queryByModel(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto) {
        QueryWrapper<ModelAnalysisDispatchProcessPerson> queryWrapper = buildQueryWrapper(queryModelAnalysisDispatchProcessPersonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序派工员工表ID查询工序派工员工表信息
     *
     * @param id 工序派工员工表ID
     * @return 根据工序派工员工表ID查询工序派工员工表信息
     */
    @Override
    public ModelAnalysisDispatchProcessPerson queryById(String id) {
        QueryWrapper<ModelAnalysisDispatchProcessPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatchProcessPerson::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序派工员工表列表（不分页）
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表列表
     */
    @Override
    public List<ModelAnalysisDispatchProcessPerson> queryList(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto) {

        // 1、查询工序派工员工表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchProcessPersonDto));
    }


    /**
     * 分页查询工序派工员工表列表
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表列表
     */
    @Override
    public PageInfo<ModelAnalysisDispatchProcessPersonViewDto> queryModelAnalysisDispatchProcessPersonPage(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto) {
        if (queryModelAnalysisDispatchProcessPersonDto.getIndex() != null && queryModelAnalysisDispatchProcessPersonDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisDispatchProcessPersonDto.getIndex(), queryModelAnalysisDispatchProcessPersonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序派工员工表列表信息
        List<ModelAnalysisDispatchProcessPerson> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchProcessPersonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisDispatchProcessPerson> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisDispatchProcessPersonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序派工员工表条件信息
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 查询工序派工员工表条件
     */
    private QueryWrapper<ModelAnalysisDispatchProcessPerson> buildQueryWrapper(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisDispatchProcessPersonDto);
    }
}
