package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.dao.RankProcessFlowDao;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.mapper.RankProcessFlowMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位工序流 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Service
public class RankProcessFlowBizImpl extends ServiceImpl<RankProcessFlowDao, RankProcessFlow> implements RankProcessFlowBiz {

    private final RankProcessFlowDao dao;

    @Autowired(required = false)
    public RankProcessFlowBizImpl(RankProcessFlowDao dao) {
        this.dao = dao;
    }

    /**
     * 新增人机排位工序流信息
     *
     * @param addRankProcessFlowDto 新增人机排位工序流信息
     * @return 新增人机排位工序流信息
     */
    @Override
    public Boolean add(RankProcessFlowAddDto addRankProcessFlowDto) {
        RankProcessFlow info = RankProcessFlowMapper.INSTANCE.addDto2Entity(addRankProcessFlowDto);
        if (addRankProcessFlowDto.getIsAutoFillSpecial() != null && addRankProcessFlowDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRankProcessFlowDto.getIsAutoFill() != null && addRankProcessFlowDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
        info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
        info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位工序流信息
     *
     * @param addRankProcessFlowDtoList 批量新增人机排位工序流信息
     * @return 批量新增人机排位工序流信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankProcessFlowAddDto> addRankProcessFlowDtoList) {
        List<RankProcessFlow> infoList = RankProcessFlowMapper.INSTANCE.addDtoList2Entity(addRankProcessFlowDtoList);
        if (addRankProcessFlowDtoList.get(0).getIsAutoFill() != null && addRankProcessFlowDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (RankProcessFlow info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
            info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
            info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setTenantId(TenantEnum.CHANGTING.getCode());
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新人机排位工序流信息
     *
     * @param modifyRankProcessFlowDto 更新人机排位工序流信息
     * @return 更新人机排位工序流信息
     */
    @Override
    public Boolean update(RankProcessFlowModifyDto modifyRankProcessFlowDto) {
        RankProcessFlow info = RankProcessFlowMapper.INSTANCE.modifyDto2Entity(modifyRankProcessFlowDto);
        if (modifyRankProcessFlowDto.getIsAutoFillSpecial() != null && modifyRankProcessFlowDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRankProcessFlowDto.getIsAutoFill() != null && modifyRankProcessFlowDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RankProcessFlow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankProcessFlow::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位工序流信息
     *
     * @param id 人机排位工序流Id
     * @return 删除人机排位工序流信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankProcessFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessFlow::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位工序流 信息
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流 信息
     */
    @Override
    public RankProcessFlow queryByModel(RankProcessFlowQueryDto queryRankProcessFlowDto) {
        QueryWrapper<RankProcessFlow> queryWrapper = buildQueryWrapper(queryRankProcessFlowDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位工序流ID查询人机排位工序流信息
     *
     * @param id 人机排位工序流ID
     * @return 根据人机排位工序流ID查询人机排位工序流信息
     */
    @Override
    public RankProcessFlow queryById(String id) {
        QueryWrapper<RankProcessFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessFlow::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流列表
     */
    @Override
    public List<RankProcessFlow> queryList(RankProcessFlowQueryDto queryRankProcessFlowDto) {

        // 1、查询人机排位工序流列表信息
        return dao.selectList(buildQueryWrapper(queryRankProcessFlowDto));
    }


    /**
     * 分页查询人机排位工序流列表
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流列表
     */
    @Override
    public PageInfo<RankProcessFlowViewDto> queryRankProcessFlowPage(RankProcessFlowQueryDto queryRankProcessFlowDto) {
        if (queryRankProcessFlowDto.getIndex() != null && queryRankProcessFlowDto.getSize() != null) {
            PageHelper.startPage(queryRankProcessFlowDto.getIndex(), queryRankProcessFlowDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位工序流列表信息
        List<RankProcessFlow> infoList = dao.selectList(buildQueryWrapper(queryRankProcessFlowDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankProcessFlow> srcPageInfo = new PageInfo<>(infoList);

        return RankProcessFlowMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询重要工序
     *
     * @param queryDto 查询dto
     * @return {@link RankProcessFlowViewDto }
     */
    @Override
    public RankProcessFlowViewDto queryImportantProcessModel(RankProcessFlowQueryDto queryDto) {
        QueryWrapper<RankProcessFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("b.user_id", queryDto.getUserId());
        }
        if (queryDto.getImportantProcessFlag() != null) {
            queryWrapper.eq("a.important_process_flag", queryDto.getImportantProcessFlag());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("a.article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getRankId())) {
            queryWrapper.eq("a.rank_id", queryDto.getRankId());
        }
        queryWrapper.last("limit 1");
        return dao.queryImportantProcessModel(queryWrapper);
    }


    /**
     * 组装查询人机排位工序流条件信息
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 查询人机排位工序流条件
     */
    private QueryWrapper<RankProcessFlow> buildQueryWrapper(RankProcessFlowQueryDto queryRankProcessFlowDto) {
        QueryWrapper<RankProcessFlow> queryWrapper = new QueryWrapper<>();

        extracted(queryRankProcessFlowDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getComponentCode())) {
            queryWrapper.like("component_code", queryRankProcessFlowDto.getComponentCode());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqComponentCode())) {
            queryWrapper.eq("component_code", queryRankProcessFlowDto.getEqComponentCode());
        }

        extracted1(queryRankProcessFlowDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getWorkshopName())) {
            queryWrapper.like("workshop_name", queryRankProcessFlowDto.getWorkshopName());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqWorkshopName())) {
            queryWrapper.eq("workshop_name", queryRankProcessFlowDto.getEqWorkshopName());
        }

        extracted2(queryRankProcessFlowDto, queryWrapper);

        extracted3(queryRankProcessFlowDto, queryWrapper);

        if (StrUtil.isBlank(queryRankProcessFlowDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRankProcessFlowDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted3(RankProcessFlowQueryDto queryRankProcessFlowDto, QueryWrapper<RankProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getCreator())) {
            queryWrapper.like("creator", queryRankProcessFlowDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRankProcessFlowDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getCreateName())) {
            queryWrapper.like("create_name", queryRankProcessFlowDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRankProcessFlowDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getUpdater())) {
            queryWrapper.like("updater", queryRankProcessFlowDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRankProcessFlowDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRankProcessFlowDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRankProcessFlowDto.getEqUpdateName());
        }


        if (queryRankProcessFlowDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRankProcessFlowDto.getUpdateTime());
        }


        if (queryRankProcessFlowDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRankProcessFlowDto.getDelFlag());
        }

        // 创建时间条件
        if (queryRankProcessFlowDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRankProcessFlowDto.getStartCreateTime());
        }
        if (queryRankProcessFlowDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRankProcessFlowDto.getEndCreateTime());
        }
    }

    private void extracted2(RankProcessFlowQueryDto queryRankProcessFlowDto, QueryWrapper<RankProcessFlow> queryWrapper) {
        if (queryRankProcessFlowDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryRankProcessFlowDto.getSortNum());
        }


        if (queryRankProcessFlowDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryRankProcessFlowDto.getLineType());
        }
        if (queryRankProcessFlowDto.getReflowFlag() != null) {
            queryWrapper.eq("reflow_flag", queryRankProcessFlowDto.getReflowFlag());
        }
        if (queryRankProcessFlowDto.getDisableFlag() != null) {
            queryWrapper.eq("disable_flag", queryRankProcessFlowDto.getDisableFlag());
        }

        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getNextComponentProcessId())) {
            queryWrapper.like("next_component_process_id", queryRankProcessFlowDto.getNextComponentProcessId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqNextComponentProcessId())) {
            queryWrapper.eq("next_component_process_id", queryRankProcessFlowDto.getEqNextComponentProcessId());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getNextProcessId())) {
            queryWrapper.like("next_process_id", queryRankProcessFlowDto.getNextProcessId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqNextProcessId())) {
            queryWrapper.eq("next_process_id", queryRankProcessFlowDto.getEqNextProcessId());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getBeforeProcessIdStr())) {
            queryWrapper.like("before_process_id_str", queryRankProcessFlowDto.getBeforeProcessIdStr());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqBeforeProcessIdStr())) {
            queryWrapper.eq("before_process_id_str", queryRankProcessFlowDto.getEqBeforeProcessIdStr());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getRankId())) {
            queryWrapper.eq("rank_id", queryRankProcessFlowDto.getRankId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqRankId())) {
            queryWrapper.eq("rank_id", queryRankProcessFlowDto.getEqRankId());
        }
        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getRankIdList())) {
            queryWrapper.in("rank_id", queryRankProcessFlowDto.getRankIdList());
        }
    }

    private void extracted1(RankProcessFlowQueryDto queryRankProcessFlowDto, QueryWrapper<RankProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getComponentName())) {
            queryWrapper.like("component_name", queryRankProcessFlowDto.getComponentName());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqComponentName())) {
            queryWrapper.eq("component_name", queryRankProcessFlowDto.getEqComponentName());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getProcessId())) {
            queryWrapper.like("process_id", queryRankProcessFlowDto.getProcessId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqProcessId())) {
            queryWrapper.eq("process_id", queryRankProcessFlowDto.getEqProcessId());
        }
        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getProcessIdList())) {
            queryWrapper.in("process_id", queryRankProcessFlowDto.getProcessIdList());
        }

        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getProcessCode())) {
            queryWrapper.like("process_code", queryRankProcessFlowDto.getProcessCode());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqProcessCode())) {
            queryWrapper.eq("process_code", queryRankProcessFlowDto.getEqProcessCode());
        }
        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getProcessCodeList())) {
            queryWrapper.in("process_code", queryRankProcessFlowDto.getProcessCodeList());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getProcessName())) {
            queryWrapper.like("process_name", queryRankProcessFlowDto.getProcessName());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqProcessName())) {
            queryWrapper.eq("process_name", queryRankProcessFlowDto.getEqProcessName());
        }


        if (queryRankProcessFlowDto.getStandTime() != null) {
            queryWrapper.eq("stand_time", queryRankProcessFlowDto.getStandTime());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getWorkshopId())) {
            queryWrapper.like("workshop_id", queryRankProcessFlowDto.getWorkshopId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqWorkshopId())) {
            queryWrapper.eq("workshop_id", queryRankProcessFlowDto.getEqWorkshopId());
        }
    }

    private void extracted(RankProcessFlowQueryDto queryRankProcessFlowDto, QueryWrapper<RankProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getId())) {
            queryWrapper.eq("id", queryRankProcessFlowDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getIdList())) {
            queryWrapper.in("id", queryRankProcessFlowDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRankProcessFlowDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRankProcessFlowDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getModelId())) {
            queryWrapper.eq("model_id", queryRankProcessFlowDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryRankProcessFlowDto.getEqModelId());
        }
        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getModelIdList())) {
            queryWrapper.in("model_id", queryRankProcessFlowDto.getModelIdList());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getModelCode())) {
            queryWrapper.like("model_code", queryRankProcessFlowDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryRankProcessFlowDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getArticleNo())) {
            queryWrapper.like("article_no", queryRankProcessFlowDto.getArticleNo());
        }
        if (CollUtil.isNotEmpty(queryRankProcessFlowDto.getArticleNoList())){
            queryWrapper.in("article_no", queryRankProcessFlowDto.getArticleNoList());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryRankProcessFlowDto.getEqArticleNo());
        }


        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getComponentId())) {
            queryWrapper.eq("component_id", queryRankProcessFlowDto.getComponentId());
        }
        if (StrUtil.isNotBlank(queryRankProcessFlowDto.getEqComponentId())) {
            queryWrapper.eq("component_id", queryRankProcessFlowDto.getEqComponentId());
        }
    }
}
