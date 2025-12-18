package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.dao.DispatchDao;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 派工主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchBizImpl extends ServiceImpl<DispatchDao, Dispatch> implements DispatchBiz {

    private final DispatchDao dao;

    @Autowired(required = false)
    public DispatchBizImpl(DispatchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增派工主表信息
     *
     * @param addDispatchDto 新增派工主表信息
     * @return 新增派工主表信息
     */
    @Override
    public Boolean add(DispatchAddDto addDispatchDto) {
        Dispatch info = DispatchMapper.INSTANCE.addDto2Entity(addDispatchDto);
        if (addDispatchDto.getIsAutoFillSpecial() != null && addDispatchDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDispatchDto.getIsAutoFill() != null && addDispatchDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增派工主表信息
     *
     * @param addDispatchDtoList 批量新增派工主表信息
     * @return 批量新增派工主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DispatchAddDto> addDispatchDtoList) {
        List<Dispatch> infoList = DispatchMapper.INSTANCE.addDtoList2Entity(addDispatchDtoList);
        if (addDispatchDtoList.get(0).getIsAutoFill() != null && addDispatchDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDispatchDtoList.get(0).getIsAutoFillSpecial() != null && addDispatchDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Dispatch info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新派工主表信息
     *
     * @param modifyDispatchDto 更新派工主表信息
     * @return 更新派工主表信息
     */
    @Override
    public Boolean update(DispatchModifyDto modifyDispatchDto) {
        Dispatch info = DispatchMapper.INSTANCE.modifyDto2Entity(modifyDispatchDto);
        if (modifyDispatchDto.getIsAutoFillSpecial() != null && modifyDispatchDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDispatchDto.getIsAutoFill() != null && modifyDispatchDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Dispatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Dispatch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除派工主表信息
     *
     * @param id 派工主表Id
     * @return 删除派工主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dispatch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询派工主表 信息
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表 信息
     */
    @Override
    public Dispatch queryByModel(DispatchQueryDto queryDispatchDto) {
        QueryWrapper<Dispatch> queryWrapper = buildQueryWrapper(queryDispatchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据派工主表ID查询派工主表信息
     *
     * @param id 派工主表ID
     * @return 根据派工主表ID查询派工主表信息
     */
    @Override
    public Dispatch queryById(String id) {
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dispatch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询派工主表列表（不分页）
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表列表
     */
    @Override
    public List<Dispatch> queryList(DispatchQueryDto queryDispatchDto) {

        // 1、查询派工主表列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchDto));
    }


    /**
     * 分页查询派工主表列表
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表列表
     */
    @Override
    public PageInfo<DispatchViewDto> queryDispatchPage(DispatchQueryDto queryDispatchDto) {
        if (queryDispatchDto.getIndex() != null && queryDispatchDto.getSize() != null) {
            PageHelper.startPage(queryDispatchDto.getIndex(), queryDispatchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询派工主表列表信息
        List<Dispatch> infoList = dao.selectList(buildQueryWrapper(queryDispatchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Dispatch> srcPageInfo = new PageInfo<>(infoList);

        return DispatchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询报工列表界面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    @Override
    public PageInfo<DispatchViewDto> queryReportPage(DispatchQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<DispatchViewDto> infoList = this.queryReportList(queryDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        return new PageInfo<>(infoList);
    }

    /**
     * 查询报工列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @Override
    public List<DispatchViewDto> queryReportList(DispatchQueryDto queryDto) {
        // 1、查询派工主表列表信息
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("c.user_id", queryDto.getUserId());
        }
        if (StrUtil.isNotBlank(queryDto.getProcessCode())) {
            queryWrapper.eq("b.process_code", queryDto.getProcessCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getProcessCodeList())) {
            queryWrapper.in("b.process_code", queryDto.getProcessCodeList());
        }
        if (CollUtil.isNotEmpty(queryDto.getNeProcessCodeList())) {
            queryWrapper.notIn("b.process_code", queryDto.getNeProcessCodeList());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("a.article_no", queryDto.getArticleNo());
        }
        if (queryDto.getImportantProcessFlag() != null) {
            queryWrapper.eq("b.important_process_flag", queryDto.getImportantProcessFlag());
        }
        if (StrUtil.isNotBlank(queryDto.getSelectParam())) {
            queryWrapper.like("a.select_param", queryDto.getSelectParam());
        }
        if (StrUtil.isNotBlank(queryDto.getDeptId())) {
            queryWrapper.eq("a.dept_id", queryDto.getDeptId());
        }
        if (StrUtil.isNotBlank(queryDto.getRankProcessFlowId())) {
            queryWrapper.eq("b.id", queryDto.getRankProcessFlowId());
        }
        return dao.queryReportList(queryWrapper);
    }


    /**
     * 组装查询派工主表条件信息
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 查询派工主表条件
     */
    private QueryWrapper<Dispatch> buildQueryWrapper(DispatchQueryDto queryDispatchDto) {
        QueryWrapper<Dispatch> queryWrapper = new QueryWrapper<>();

        extracted(queryDispatchDto, queryWrapper);

        extracted1(queryDispatchDto, queryWrapper);

        // 创建时间条件
        if (queryDispatchDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDispatchDto.getStartCreateTime());
        }
        if (queryDispatchDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDispatchDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryDispatchDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDispatchDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(DispatchQueryDto queryDispatchDto, QueryWrapper<Dispatch> queryWrapper) {
        if (queryDispatchDto.getStatus() != null) {
            queryWrapper.eq("status", queryDispatchDto.getStatus());
        }
        if (queryDispatchDto.getNeStatus() != null) {
            queryWrapper.ne("status", queryDispatchDto.getNeStatus());
        }
        if (CollUtil.isNotEmpty(queryDispatchDto.getStatusList())) {
            queryWrapper.in("status", queryDispatchDto.getStatusList());
        }

        if (queryDispatchDto.getProductStartDate() != null) {
            queryWrapper.eq("product_start_date", queryDispatchDto.getProductStartDate());
        }
        if (queryDispatchDto.getLeProductStartDate() != null) {
            queryWrapper.le("product_start_date", queryDispatchDto.getLeProductStartDate());
        }


        if (queryDispatchDto.getProductEndDate() != null) {
            queryWrapper.eq("product_end_date", queryDispatchDto.getProductEndDate());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getCreator())) {
            queryWrapper.eq("creator", queryDispatchDto.getCreator());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getCreateName())) {
            queryWrapper.eq("create_name", queryDispatchDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getUpdater())) {
            queryWrapper.eq("updater", queryDispatchDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryDispatchDto.getUpdateName());
        }


        if (queryDispatchDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryDispatchDto.getUpdateTime());
        }


        if (queryDispatchDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryDispatchDto.getDelFlag());
        }

        if (queryDispatchDto.getBrandId() != null) {
            queryWrapper.eq("brand_id", queryDispatchDto.getBrandId());
        }
        if (queryDispatchDto.getQuarterCode() != null) {
            queryWrapper.eq("quarter_code", queryDispatchDto.getQuarterCode());
        }
    }

    private void extracted(DispatchQueryDto queryDispatchDto, QueryWrapper<Dispatch> queryWrapper) {
        if (CollUtil.isNotEmpty(queryDispatchDto.getIdList())) {
            queryWrapper.in("id", queryDispatchDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryDispatchDto.getTenantId());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getDeptId())) {
            queryWrapper.eq("dept_id", queryDispatchDto.getDeptId());
        }

        if (CollUtil.isNotEmpty(queryDispatchDto.getDeptIdList())) {
            queryWrapper.in("dept_id", queryDispatchDto.getDeptIdList());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getDeptName())) {
            queryWrapper.eq("dept_name", queryDispatchDto.getDeptName());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getModelId())) {
            queryWrapper.eq("model_id", queryDispatchDto.getModelId());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDispatchDto.getModelCode());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getStyleClassifyId())) {
            queryWrapper.eq("style_classify_id", queryDispatchDto.getStyleClassifyId());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getStyleClassifyName())) {
            queryWrapper.eq("style_classify_name", queryDispatchDto.getStyleClassifyName());
        }


        if (StrUtil.isNotBlank(queryDispatchDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryDispatchDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDispatchDto.getArticleNoLike())) {
            queryWrapper.like("article_no", queryDispatchDto.getArticleNoLike());
        }

        if (StrUtil.isNotBlank(queryDispatchDto.getColor())) {
            queryWrapper.eq("color", queryDispatchDto.getColor());
        }
        if (StrUtil.isNotBlank(queryDispatchDto.getSelectParam())) {
            queryWrapper.likeRight("select_param", queryDispatchDto.getSelectParam());
        }
    }
}
