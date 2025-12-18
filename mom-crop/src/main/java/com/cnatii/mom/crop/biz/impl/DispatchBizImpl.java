package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.DispatchBiz;
import com.cnatii.mom.crop.dao.DispatchDao;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.mapper.DispatchMapper;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片收发 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Slf4j
@Service
public class DispatchBizImpl extends ServiceImpl<DispatchDao, Dispatch> implements DispatchBiz {

    private final DispatchDao dao;

    @Autowired(required = false)
    public DispatchBizImpl(DispatchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片收发信息
     *
     * @param addDispatchDto 新增裁片收发信息
     * @return 新增裁片收发信息
     */
    @Override
    public Boolean add(CropDispatchAddDto addDispatchDto) {
        Dispatch info = DispatchMapper.INSTANCE.addDto2Entity(addDispatchDto);

        // 裁片外发自动赋值默认数据
        info.setDeliveryer(LoginHelper.getNickname());
        info.setDeliveryStatus(Boolean.TRUE);
        info.setDeliveryTime(LocalDateTime.now());
        info.setDeliveryNumber(info.getNumber());

        // 初始化默认字段处理
        initDispatch(info);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片收发信息
     *
     * @param addDispatchDtoList 批量新增裁片收发信息
     * @return 批量新增裁片收发信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropDispatchAddDto> addDispatchDtoList) {
        List<Dispatch> infoList = DispatchMapper.INSTANCE.addDtoList2Entity(addDispatchDtoList);

        int size = infoList.size();
        int count = 0;
        for (Dispatch info : infoList) {
            // 裁片外发自动赋值默认数据
            info.setDeliveryer(LoginHelper.getNickname());
            info.setDeliveryStatus(Boolean.TRUE);
            info.setDeliveryTime(LocalDateTime.now());
            info.setDeliveryNumber(info.getNumber());

            // 初始化默认字段处理
            initDispatch(info);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁片收发信息
     *
     * @param modifyDispatchDto 更新裁片收发信息
     * @return 更新裁片收发信息
     */
    @Override
    public Boolean update(CropDispatchModifyDto modifyDispatchDto) {
        Dispatch info = DispatchMapper.INSTANCE.modifyDto2Entity(modifyDispatchDto);

        // 裁片回收自动赋值默认数据
        info.setReceiver(LoginHelper.getUserId());
        info.setReceiveStatus(Boolean.TRUE);
        info.setReceiveTime(LocalDateTime.now());

        UpdateWrapper<Dispatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Dispatch::getId, info.getId());
        updateWrapper.lambda().eq(Dispatch::getReceiveStatus, Boolean.FALSE);
        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 批量裁片回收
     *
     * @param modifyDtos
     * @return
     */
    @Override
    public Boolean batchUpdate(List<CropDispatchModifyDto> modifyDtos) {
        List<Dispatch> infos = DispatchMapper.INSTANCE.modifyDtoList2Entity(modifyDtos);

        for (Dispatch dispatch : infos) {
            // 裁片回收自动赋值默认数据
            dispatch.setReceiver(LoginHelper.getUserId());
            dispatch.setReceiveStatus(Boolean.TRUE);
            dispatch.setReceiveTime(LocalDateTime.now());

            UpdateWrapper<Dispatch> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(Dispatch::getId, dispatch.getId());
            updateWrapper.lambda().eq(Dispatch::getReceiveStatus, Boolean.FALSE);

            dao.update(dispatch, updateWrapper);
        }

        return Boolean.TRUE;
    }

    /**
     * 删除裁片收发信息
     *
     * @param id 裁片收发Id
     * @return 删除裁片收发信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dispatch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片收发 信息
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发 信息
     */
    @Override
    public Dispatch queryByModel(CropDispatchQueryDto queryDispatchDto) {
        QueryWrapper<Dispatch> queryWrapper = buildQueryWrapper(queryDispatchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片收发ID查询裁片收发信息
     *
     * @param id 裁片收发ID
     * @return 根据裁片收发ID查询裁片收发信息
     */
    @Override
    public Dispatch queryById(String id) {
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dispatch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片收发列表（不分页）
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发列表
     */
    @Override
    public List<Dispatch> queryList(CropDispatchQueryDto queryDispatchDto) {

        // 1、查询裁片收发列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchDto));
    }

    @Override
    public DispatchListSummaryVo queryListSummary(CropDispatchQueryDto queryDispatchDto) {
        //复制参数，去除group by，避免影响统计结果
        CropDispatchQueryDto clone = new CropDispatchQueryDto();
        BeanUtils.copyProperties(queryDispatchDto, clone);
        clone.setGroupByColumns(null);
        QueryWrapper<Dispatch> dispatchQueryWrapper = buildQueryWrapper(clone);
        return dao.queryListSummary(dispatchQueryWrapper);
    }


    /**
     * 分页查询裁片收发列表
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发列表
     */
    @Override
    public PageInfo<CropDispatchViewDto> queryDispatchPage(CropDispatchQueryDto queryDispatchDto) {
        if (queryDispatchDto.getIndex() != null && queryDispatchDto.getSize() != null) {
            PageHelper.startPage(queryDispatchDto.getIndex(), queryDispatchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片收发列表信息
        List<Dispatch> infoList = dao.selectList(buildQueryWrapper(queryDispatchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Dispatch> srcPageInfo = new PageInfo<>(infoList);

        return DispatchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 初始化默认字段处理
     *
     * @param info
     */
    private void initDispatch(Dispatch info) {
        info.setId(StringUtils.defaultString(info.getId()));
        info.setReceiver(StringUtils.defaultString(info.getReceiver()));
        info.setDeliveryer(StringUtils.defaultString(info.getDeliveryer()));
        info.setCraftDictionaryDetailCode(StringUtils.defaultString(info.getCraftDictionaryDetailCode()));
        info.setCraftDictionaryDetailName(StringUtils.defaultString(info.getCraftDictionaryDetailName()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
        info.setInstructFormPrintMaxId(StringUtils.defaultString(info.getInstructFormPrintMaxId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setCreator(StringUtils.defaultString(info.getCreator()));
        info.setCreateName(StringUtils.defaultString(info.getCreateName()));
        info.setUpdater(StringUtils.defaultString(info.getUpdater()));
        info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
    }

    /**
     * 组装查询裁片收发条件信息
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 查询裁片收发条件
     */
    private QueryWrapper<Dispatch> buildQueryWrapper(CropDispatchQueryDto queryDispatchDto) {
        QueryWrapper<Dispatch> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDispatchDto, false);

        if (CollUtil.isNotEmpty(queryDispatchDto.getSelectColumns())) {
            queryWrapper.select(queryDispatchDto.getSelectColumns());
        }
        //因为下面分组原因，这边排序就按照状态排序了
        if (queryDispatchDto.getSortStatus() == null || queryDispatchDto.getSortStatus()) {
            if (StrUtil.isNotBlank(queryDispatchDto.getSortColumn())) {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDispatchDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            } else {
                queryWrapper.orderByDesc("id");
            }
        }

        if (CollUtil.isNotEmpty(queryDispatchDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryDispatchDto.getGroupByColumns());
        }

        return queryWrapper;
    }
}
