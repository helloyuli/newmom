package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeDetailViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.JumpYardSizeDetailBiz;
import com.cnatii.mom.data.dao.JumpYardSizeDetailDao;
import com.cnatii.mom.data.entity.JumpYardSizeDetail;
import com.cnatii.mom.data.mapper.JumpYardSizeDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码详情表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Service
public class JumpYardSizeDetailBizImpl extends ServiceImpl<JumpYardSizeDetailDao, JumpYardSizeDetail> implements JumpYardSizeDetailBiz {

    private final JumpYardSizeDetailDao dao;

    @Autowired(required = false)
    public JumpYardSizeDetailBizImpl(JumpYardSizeDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 更新跳码配置基础码详情表信息
     *
     * @param modifyJumpYardSizeDetailDto 更新跳码配置基础码详情表信息
     * @return 更新跳码配置基础码详情表信息
     */
    @Override
    public Boolean update(JumpYardSizeDetailModifyDto modifyJumpYardSizeDetailDto) {
        JumpYardSizeDetail info = JumpYardSizeDetailMapper.INSTANCE.modifyDto2Entity(modifyJumpYardSizeDetailDto);
        if (modifyJumpYardSizeDetailDto.getIsAutoFillSpecial() != null && modifyJumpYardSizeDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<JumpYardSizeDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(JumpYardSizeDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表Id
     * @return 删除跳码配置基础码详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<JumpYardSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYardSizeDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置基础码详情表 信息
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表 信息
     */
    @Override
    public JumpYardSizeDetail queryByModel(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto) {
        QueryWrapper<JumpYardSizeDetail> queryWrapper = buildQueryWrapper(queryJumpYardSizeDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表ID
     * @return 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     */
    @Override
    public JumpYardSizeDetail queryById(String id) {
        QueryWrapper<JumpYardSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYardSizeDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置基础码详情表列表（不分页）
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    @Override
    public List<JumpYardSizeDetail> queryList(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto) {

        // 1、查询跳码配置基础码详情表列表信息
        return dao.selectList(buildQueryWrapper(queryJumpYardSizeDetailDto));
    }


    /**
     * 分页查询跳码配置基础码详情表列表
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    @Override
    public PageInfo<DataJumpYardSizeDetailViewDto> queryJumpYardSizeDetailPage(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto) {
        if (queryJumpYardSizeDetailDto.getIndex() != null && queryJumpYardSizeDetailDto.getSize() != null) {
            PageHelper.startPage(queryJumpYardSizeDetailDto.getIndex(), queryJumpYardSizeDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置基础码详情表列表信息
        List<JumpYardSizeDetail> infoList = dao.selectList(buildQueryWrapper(queryJumpYardSizeDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<JumpYardSizeDetail> srcPageInfo = new PageInfo<>(infoList);

        return JumpYardSizeDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置基础码详情表条件信息
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 查询跳码配置基础码详情表条件
     */
    private QueryWrapper<JumpYardSizeDetail> buildQueryWrapper(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryJumpYardSizeDetailDto);
    }
}
