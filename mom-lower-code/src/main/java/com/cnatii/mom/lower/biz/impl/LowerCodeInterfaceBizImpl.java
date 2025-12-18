package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodeInterfaceAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeInterfaceModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeInterfaceQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeInterfaceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodeInterfaceBiz;
import com.cnatii.mom.lower.dao.LowerCodeInterfaceDao;
import com.cnatii.mom.lower.entity.CodeInterface;
import com.cnatii.mom.lower.mapper.LowerCodeInterfaceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 页面接口表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodeInterfaceBizImpl extends ServiceImpl<LowerCodeInterfaceDao, CodeInterface> implements LowerCodeInterfaceBiz {

    private final LowerCodeInterfaceDao dao;

    @Autowired(required = false)
    public LowerCodeInterfaceBizImpl(LowerCodeInterfaceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面接口表信息
     *
     * @param addLowerCodeInterfaceDto 新增页面接口表信息
     * @return 新增页面接口表信息
     */
    @Override
    public Boolean add(LowerCodeInterfaceAddDto addLowerCodeInterfaceDto) {
        CodeInterface info = LowerCodeInterfaceMapper.INSTANCE.addDto2Entity(addLowerCodeInterfaceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setUrl(StringUtils.defaultString(info.getUrl()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面接口表信息
     *
     * @param addLowerCodeInterfaceDtoList 批量新增页面接口表信息
     * @return 批量新增页面接口表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodeInterfaceAddDto> addLowerCodeInterfaceDtoList) {
        List<CodeInterface> infoList = LowerCodeInterfaceMapper.INSTANCE.addDtoList2Entity(addLowerCodeInterfaceDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodeInterface info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setUrl(StringUtils.defaultString(info.getUrl()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面接口表信息
     *
     * @param modifyLowerCodeInterfaceDto 更新页面接口表信息
     * @return 更新页面接口表信息
     */
    @Override
    public Boolean update(LowerCodeInterfaceModifyDto modifyLowerCodeInterfaceDto) {
        CodeInterface info = LowerCodeInterfaceMapper.INSTANCE.modifyDto2Entity(modifyLowerCodeInterfaceDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodeInterface> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodeInterface::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面接口表信息
     *
     * @param id 页面接口表Id
     * @return 删除页面接口表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodeInterface> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeInterface::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面接口表 信息
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表 信息
     */
    @Override
    public CodeInterface queryByModel(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto) {
        QueryWrapper<CodeInterface> queryWrapper = buildQueryWrapper(queryLowerCodeInterfaceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面接口表ID查询页面接口表信息
     *
     * @param id 页面接口表ID
     * @return 根据页面接口表ID查询页面接口表信息
     */
    @Override
    public CodeInterface queryById(Long id) {
        QueryWrapper<CodeInterface> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeInterface::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面接口表列表（不分页）
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表列表
     */
    @Override
    public List<CodeInterface> queryList(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto) {

        // 1、查询页面接口表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodeInterfaceDto));
    }


    /**
     * 分页查询页面接口表列表
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表列表
     */
    @Override
    public PageInfo<LowerCodeInterfaceViewDto> queryLowerCodeInterfacePage(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto) {
        if (queryLowerCodeInterfaceDto.getIndex() != null && queryLowerCodeInterfaceDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodeInterfaceDto.getIndex(), queryLowerCodeInterfaceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面接口表列表信息
        List<CodeInterface> infoList = dao.selectList(buildQueryWrapper(queryLowerCodeInterfaceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodeInterface> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodeInterfaceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面接口表条件信息
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 查询页面接口表条件
     */
    private QueryWrapper<CodeInterface> buildQueryWrapper(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodeInterfaceDto);
    }
}
