package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ComponentBiz;
import com.cnatii.mom.data.dao.ComponentDao;
import com.cnatii.mom.data.entity.Component;
import com.cnatii.mom.data.mapper.ComponentMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 部件 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ComponentBizImpl extends ServiceImpl<ComponentDao, Component> implements ComponentBiz {

    private final ComponentDao dao;

    @Autowired(required = false)
    public ComponentBizImpl(ComponentDao dao) {
        this.dao = dao;
    }


    /**
     * 新增部件信息
     *
     * @param addComponentDto 新增部件信息
     * @return 新增部件信息
     */
    @Override
    public Boolean add(DataComponentAddDto addComponentDto) {
        Component info = ComponentMapper.INSTANCE.addDto2Entity(addComponentDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增部件信息
     *
     * @param addComponentDtoList 批量新增部件信息
     * @return 批量新增部件信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataComponentAddDto> addComponentDtoList) {
        List<Component> infoList = ComponentMapper.INSTANCE.addDtoList2Entity(addComponentDtoList);

        int size = infoList.size();
        int count = 0;
        for (Component info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新部件信息
     *
     * @param modifyComponentDto 更新部件信息
     * @return 更新部件信息
     */
    @Override
    public Boolean update(DataComponentModifyDto modifyComponentDto) {
        Component info = ComponentMapper.INSTANCE.modifyDto2Entity(modifyComponentDto);


        UpdateWrapper<Component> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Component::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除部件信息
     *
     * @param id 部件Id
     * @return 删除部件信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Component> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Component::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询部件 信息
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件 信息
     */
    @Override
    public Component queryByModel(DataComponentQueryDto queryComponentDto) {
        QueryWrapper<Component> queryWrapper = buildQueryWrapper(queryComponentDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据部件ID查询部件信息
     *
     * @param id 部件ID
     * @return 根据部件ID查询部件信息
     */
    @Override
    public Component queryById(String id) {
        QueryWrapper<Component> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Component::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询部件列表（不分页）
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件列表
     */
    @Override
    public List<Component> queryList(DataComponentQueryDto queryComponentDto) {

        // 1、查询部件列表信息
        return dao.selectList(buildQueryWrapper(queryComponentDto));
    }


    /**
     * 分页查询部件列表
     *
     * @param queryComponentDto 查询部件dto
     * @return 部件列表
     */
    @Override
    public PageInfo<DataComponentViewDto> queryComponentPage(DataComponentQueryDto queryComponentDto) {
        if (queryComponentDto.getIndex() != null && queryComponentDto.getSize() != null) {
            PageHelper.startPage(queryComponentDto.getIndex(), queryComponentDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询部件列表信息
        List<Component> infoList = dao.selectList(buildQueryWrapper(queryComponentDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Component> srcPageInfo = new PageInfo<>(infoList);

        return ComponentMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询部件条件信息
     *
     * @param queryComponentDto 查询部件dto
     * @return 查询部件条件
     */
    private QueryWrapper<Component> buildQueryWrapper(DataComponentQueryDto queryComponentDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryComponentDto);
    }
}
