package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.SupermarketDetailBiz;
import com.cnatii.mom.crop.dao.SupermarketDetailDao;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import com.cnatii.mom.crop.mapper.SupermarketDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * <p>
 * 裁片超市详情 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Slf4j
@Service
public class SupermarketDetailBizImpl extends ServiceImpl<SupermarketDetailDao, SupermarketDetail> implements SupermarketDetailBiz {

    /**
     * 时间转换格式
     **/
    private static DateTimeFormatter TIME_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final SupermarketDetailDao dao;

    @Autowired(required = false)
    public SupermarketDetailBizImpl(SupermarketDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片超市详情信息
     *
     * @param addSupermarketDetailDto 新增裁片超市详情信息
     * @return 新增裁片超市详情信息
     */
    @Override
    public Boolean add(CropSupermarketDetailAddDto addSupermarketDetailDto) {
        SupermarketDetail info = SupermarketDetailMapper.INSTANCE.addDto2Entity(addSupermarketDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setSupermarketId(StringUtils.defaultString(info.getSupermarketId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片超市详情信息
     *
     * @param addSupermarketDetailDtoList 批量新增裁片超市详情信息
     * @return 批量新增裁片超市详情信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropSupermarketDetailAddDto> addSupermarketDetailDtoList) {
        List<SupermarketDetail> infoList = SupermarketDetailMapper.INSTANCE.addDtoList2Entity(addSupermarketDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSupermarketId(StringUtils.defaultString(info.getSupermarketId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁片超市详情信息
     *
     * @param modifySupermarketDetailDto 更新裁片超市详情信息
     * @return 更新裁片超市详情信息
     */
    @Override
    public Boolean update(CropSupermarketDetailModifyDto modifySupermarketDetailDto) {
        SupermarketDetail info = SupermarketDetailMapper.INSTANCE.modifyDto2Entity(modifySupermarketDetailDto);

        UpdateWrapper<SupermarketDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SupermarketDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片超市详情信息
     *
     * @param id 裁片超市详情Id
     * @return 删除裁片超市详情信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SupermarketDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片超市详情 信息
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情 信息
     */
    @Override
    public SupermarketDetail queryByModel(CropSupermarketDetailQueryDto querySupermarketDetailDto) {
        QueryWrapper<SupermarketDetail> queryWrapper = buildQueryWrapper(querySupermarketDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片超市详情ID查询裁片超市详情信息
     *
     * @param id 裁片超市详情ID
     * @return 根据裁片超市详情ID查询裁片超市详情信息
     */
    @Override
    public SupermarketDetail queryById(String id) {
        QueryWrapper<SupermarketDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片超市详情列表（不分页）
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情列表
     */
    @Override
    public List<SupermarketDetail> queryList(CropSupermarketDetailQueryDto querySupermarketDetailDto) {

        // 1、查询裁片超市详情列表信息
        return dao.selectList(buildQueryWrapper(querySupermarketDetailDto));
    }


    /**
     * 分页查询裁片超市详情列表
     *
     * @param queryDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情列表
     */
    @Override
    public PageInfo<CropSupermarketDetailViewDto> querySupermarketDetailPage(CropSupermarketDetailQueryDto queryDetailDto) {
        if (queryDetailDto.getIndex() != null && queryDetailDto.getSize() != null) {
            PageHelper.startPage(queryDetailDto.getIndex(), queryDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1.处理前端时间组查询
        if (CollUtil.isNotEmpty(queryDetailDto.getCreateTimes())) {
            String startCreateTime = queryDetailDto.getCreateTimes().get(0);
            String endCreateTime = queryDetailDto.getCreateTimes().get(1);

            if (StrUtil.isNotBlank(startCreateTime)) {
                queryDetailDto.setStartCreateTime(LocalDateTimeUtil.parse(startCreateTime + " 00:00:00", TIME_TTER));
            }

            if (StrUtil.isNotBlank(endCreateTime)) {
                queryDetailDto.setEndCreateTime(LocalDateTimeUtil.parse(endCreateTime + " 23:59:59", TIME_TTER));
            }
        }

        // 2、查询裁片超市详情列表信息(查询逻辑在自定义SQL里面)
//        List<CropSupermarketDetailViewDto> infoList = dao.selectListComb(queryDetailDto);
        List<SupermarketDetail> infoList = dao.selectList(buildQueryWrapper(queryDetailDto));
        log.info("infoList:{}", JsonUtils.toJsonString(infoList));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        PageInfo<SupermarketDetail> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * @param queryDetailDto
     * @return
     */
    @Override
    public List<CropSupermarketDetailViewDto> selectListComb(CropSupermarketDetailQueryDto queryDetailDto) {
        if (CollUtil.isNotEmpty(queryDetailDto.getCreateTimes())) {
            String startCreateTime = queryDetailDto.getCreateTimes().get(0);
            String endCreateTime = queryDetailDto.getCreateTimes().get(1);

            if (StrUtil.isNotBlank(startCreateTime)) {
                queryDetailDto.setStartCreateTime(LocalDateTimeUtil.parse(startCreateTime, TIME_TTER));
            }

            if (StrUtil.isNotBlank(endCreateTime)) {
                queryDetailDto.setEndCreateTime(LocalDateTimeUtil.parse(endCreateTime, TIME_TTER));
            }
        }

        // 2、查询裁片超市详情列表信息(查询逻辑在自定义SQL里面)

        return dao.selectListComb(queryDetailDto);
    }


    /**
     * 组装查询裁片超市详情条件信息
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 查询裁片超市详情条件
     */
    private QueryWrapper<SupermarketDetail> buildQueryWrapper(CropSupermarketDetailQueryDto querySupermarketDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySupermarketDetailDto);
    }
}
