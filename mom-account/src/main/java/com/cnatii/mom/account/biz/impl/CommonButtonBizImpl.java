package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.CommonButtonBiz;
import com.cnatii.mom.account.dao.CommonButtonDao;
import com.cnatii.mom.account.entity.CommonButton;
import com.cnatii.mom.account.mapper.CommonButtonMapper;
import com.cnatii.mom.common.account.dto.add.CommonButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.CommonButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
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
 * 公共按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Service
public class CommonButtonBizImpl extends ServiceImpl<CommonButtonDao, CommonButton> implements CommonButtonBiz {

    private final CommonButtonDao dao;

    @Autowired(required = false)
    public CommonButtonBizImpl(CommonButtonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增公共按钮表信息
     *
     * @param addCommonButtonDto 新增公共按钮表信息
     * @return 新增公共按钮表信息
     */
    @Override
    public Boolean add(CommonButtonAddDto addCommonButtonDto) {
        //检查code是否重复
        Long count = dao.selectCount(new LambdaQueryWrapper<CommonButton>()
                .eq(CommonButton::getCommonButtonCode, addCommonButtonDto.getCommonButtonCode())
        );
        if (count != null && count > 0) {
            throw new ServiceException("公共按钮编码已存在，不能重复添加");
        }

        CommonButton info = CommonButtonMapper.INSTANCE.addDto2Entity(addCommonButtonDto);
        if (addCommonButtonDto.getIsAutoFillSpecial() != null && addCommonButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCommonButtonDto.getIsAutoFill() != null && addCommonButtonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCommonButtonCode(StringUtils.defaultString(info.getCommonButtonCode()));
        info.setCommonButtonName(StringUtils.defaultString(info.getCommonButtonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增公共按钮表信息
     *
     * @param addCommonButtonDtoList 批量新增公共按钮表信息
     * @return 批量新增公共按钮表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CommonButtonAddDto> addCommonButtonDtoList) {
        List<CommonButton> infoList = CommonButtonMapper.INSTANCE.addDtoList2Entity(addCommonButtonDtoList);
        if (addCommonButtonDtoList.get(0).getIsAutoFill() != null && addCommonButtonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCommonButtonDtoList.get(0).getIsAutoFillSpecial() != null && addCommonButtonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CommonButton info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCommonButtonCode(StringUtils.defaultString(info.getCommonButtonCode()));
            info.setCommonButtonName(StringUtils.defaultString(info.getCommonButtonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新公共按钮表信息
     *
     * @param modifyCommonButtonDto 更新公共按钮表信息
     * @return 更新公共按钮表信息
     */
    @Override
    public Boolean update(CommonButtonModifyDto modifyCommonButtonDto) {
        CommonButton info = CommonButtonMapper.INSTANCE.modifyDto2Entity(modifyCommonButtonDto);
        if (modifyCommonButtonDto.getIsAutoFillSpecial() != null && modifyCommonButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCommonButtonDto.getIsAutoFill() != null && modifyCommonButtonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }
        CommonButton old = dao.selectById(modifyCommonButtonDto.getId());
        if (old == null) {
            throw new ServiceException("公共按钮表信息不存在，无法更新");
        }
        if (!old.getCommonButtonCode().equals(modifyCommonButtonDto.getCommonButtonCode())) {
            throw new ServiceException("公共按钮代码不允许修改");
        }

        UpdateWrapper<CommonButton> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CommonButton::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除公共按钮表信息
     *
     * @param id 公共按钮表Id
     * @return 删除公共按钮表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CommonButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommonButton::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询公共按钮表 信息
     *
     * @param queryCommonButtonDto 查询公共按钮表dto
     * @return 公共按钮表 信息
     */
    @Override
    public CommonButton queryByModel(CommonButtonQueryDto queryCommonButtonDto) {
        QueryWrapper<CommonButton> queryWrapper = buildQueryWrapper(queryCommonButtonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据公共按钮表ID查询公共按钮表信息
     *
     * @param id 公共按钮表ID
     * @return 根据公共按钮表ID查询公共按钮表信息
     */
    @Override
    public CommonButton queryById(String id) {
        QueryWrapper<CommonButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommonButton::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询公共按钮表列表（不分页）
     *
     * @param queryCommonButtonDto 查询公共按钮表dto
     * @return 公共按钮表列表
     */
    @Override
    public List<CommonButton> queryList(CommonButtonQueryDto queryCommonButtonDto) {

        // 1、查询公共按钮表列表信息
        return dao.selectList(buildQueryWrapper(queryCommonButtonDto));
    }


    /**
     * 分页查询公共按钮表列表
     *
     * @param queryCommonButtonDto 查询公共按钮表dto
     * @return 公共按钮表列表
     */
    @Override
    public PageInfo<CommonButtonViewDto> queryCommonButtonPage(CommonButtonQueryDto queryCommonButtonDto) {
        if (queryCommonButtonDto.getIndex() != null && queryCommonButtonDto.getSize() != null) {
            PageHelper.startPage(queryCommonButtonDto.getIndex(), queryCommonButtonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询公共按钮表列表信息
        List<CommonButton> infoList = dao.selectList(buildQueryWrapper(queryCommonButtonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CommonButton> srcPageInfo = new PageInfo<>(infoList);

        return CommonButtonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询公共按钮表条件信息
     *
     * @param queryCommonButtonDto 查询公共按钮表dto
     * @return 查询公共按钮表条件
     */
    private QueryWrapper<CommonButton> buildQueryWrapper(CommonButtonQueryDto queryCommonButtonDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryCommonButtonDto);
    }
}
