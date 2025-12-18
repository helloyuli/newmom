package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerSingleFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.dao.SingleFlowDao;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.mapper.SingleFlowMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁片上架单件流表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Service
public class SingleFlowBizImpl extends ServiceImpl<SingleFlowDao, SingleFlow> implements SingleFlowBiz {

    private final SingleFlowDao dao;

    @Autowired(required = false)
    public SingleFlowBizImpl(SingleFlowDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片上架单件流表信息
     *
     * @param addSingleFlowDto 新增裁片上架单件流表信息
     * @return 新增裁片上架单件流表信息
     */
    @Override
    public Boolean add(HangerSingleFlowAddDto addSingleFlowDto) {
        SingleFlow info = SingleFlowMapper.INSTANCE.addDto2Entity(addSingleFlowDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setMinPackageId(StringUtils.defaultString(info.getMinPackageId()));
        info.setMaxPackageId(StringUtils.defaultString(info.getMaxPackageId()));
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

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片上架单件流表信息
     *
     * @param addSingleFlowDtoList 批量新增裁片上架单件流表信息
     * @return 批量新增裁片上架单件流表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerSingleFlowAddDto> addSingleFlowDtoList) {
        List<SingleFlow> infoList = SingleFlowMapper.INSTANCE.addDtoList2Entity(addSingleFlowDtoList);

        for (SingleFlow info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setMinPackageId(StringUtils.defaultString(info.getMinPackageId()));
            info.setMaxPackageId(StringUtils.defaultString(info.getMaxPackageId()));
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
        }
        VOUtil.fillCreateList(infoList);
        saveBatch(infoList);
        return true;
    }


    /**
     * 更新裁片上架单件流表信息
     *
     * @param modifySingleFlowDto 更新裁片上架单件流表信息
     * @return 更新裁片上架单件流表信息
     */
    @Override
    public Boolean update(HangerSingleFlowModifyDto modifySingleFlowDto) {
        SingleFlow info = SingleFlowMapper.INSTANCE.modifyDto2Entity(modifySingleFlowDto);

        UpdateWrapper<SingleFlow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SingleFlow::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片上架单件流表信息
     *
     * @param id 裁片上架单件流表Id
     * @return 删除裁片上架单件流表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SingleFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SingleFlow::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片上架单件流表 信息
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表 信息
     */
    @Override
    public SingleFlow queryByModel(HangerSingleFlowQueryDto querySingleFlowDto) {
        QueryWrapper<SingleFlow> queryWrapper = buildQueryWrapper(querySingleFlowDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片上架单件流表ID查询裁片上架单件流表信息
     *
     * @param id 裁片上架单件流表ID
     * @return 根据裁片上架单件流表ID查询裁片上架单件流表信息
     */
    @Override
    public SingleFlow queryById(String id) {
        QueryWrapper<SingleFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SingleFlow::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片上架单件流表列表（不分页）
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表列表
     */
    @Override
    public List<SingleFlow> queryList(HangerSingleFlowQueryDto querySingleFlowDto) {

        // 1、查询裁片上架单件流表列表信息
        return dao.selectList(buildQueryWrapper(querySingleFlowDto));
    }


    /**
     * 分页查询裁片上架单件流表列表
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表列表
     */
    @Override
    public PageInfo<HangerSingleFlowViewDto> querySingleFlowPage(HangerSingleFlowQueryDto querySingleFlowDto) {
        if (querySingleFlowDto.getIndex() != null && querySingleFlowDto.getSize() != null) {
            PageHelper.startPage(querySingleFlowDto.getIndex(), querySingleFlowDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片上架单件流表列表信息
        List<SingleFlow> infoList = dao.selectList(buildQueryWrapper(querySingleFlowDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SingleFlow> srcPageInfo = new PageInfo<>(infoList);

        return SingleFlowMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片上架单件流表条件信息
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 查询裁片上架单件流表条件
     */
    private QueryWrapper<SingleFlow> buildQueryWrapper(HangerSingleFlowQueryDto querySingleFlowDto) {
        QueryWrapper<SingleFlow> queryWrapper = new QueryWrapper<>();

        extracted(querySingleFlowDto, queryWrapper);

        extracted1(querySingleFlowDto, queryWrapper);

        extracted2(querySingleFlowDto, queryWrapper);

        extracted3(querySingleFlowDto, queryWrapper);

        if (querySingleFlowDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", querySingleFlowDto.getUpdateTime());
        }

        // 更新时间条件
        if (querySingleFlowDto.getStartUpdateTime() != null) {
            queryWrapper.ge("update_time", querySingleFlowDto.getStartUpdateTime());
        }
        if (querySingleFlowDto.getEndUpdateTime() != null) {
            queryWrapper.le("update_time", querySingleFlowDto.getEndUpdateTime());
        }

        if (querySingleFlowDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", querySingleFlowDto.getDelFlag());
        }

        // 创建时间条件
        if (querySingleFlowDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", querySingleFlowDto.getStartCreateTime());
        }
        if (querySingleFlowDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", querySingleFlowDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(querySingleFlowDto.getSortColumn())) {
            queryWrapper.orderByDesc("update_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(querySingleFlowDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted3(HangerSingleFlowQueryDto querySingleFlowDto, QueryWrapper<SingleFlow> queryWrapper) {
        if (StrUtil.isNotBlank(querySingleFlowDto.getPgNumber())) {
            queryWrapper.like("pg_number", querySingleFlowDto.getPgNumber());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqPgNumber())) {
            queryWrapper.eq("pg_number", querySingleFlowDto.getEqPgNumber());
        }


        if (querySingleFlowDto.getNumber() != null) {
            queryWrapper.eq("number", querySingleFlowDto.getNumber());
        }


        if (querySingleFlowDto.getSort() != null) {
            queryWrapper.eq("sort", querySingleFlowDto.getSort());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getCode())) {
            queryWrapper.eq("code", querySingleFlowDto.getCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqCode())) {
            queryWrapper.eq("code", querySingleFlowDto.getEqCode());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getCreator())) {
            queryWrapper.eq("creator", querySingleFlowDto.getCreator());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqCreator())) {
            queryWrapper.eq("creator", querySingleFlowDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getCreateName())) {
            queryWrapper.like("create_name", querySingleFlowDto.getCreateName());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqCreateName())) {
            queryWrapper.eq("create_name", querySingleFlowDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getUpdater())) {
            queryWrapper.eq("updater", querySingleFlowDto.getUpdater());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqUpdater())) {
            queryWrapper.eq("updater", querySingleFlowDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getUpdateName())) {
            queryWrapper.like("update_name", querySingleFlowDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", querySingleFlowDto.getEqUpdateName());
        }
    }

    private void extracted2(HangerSingleFlowQueryDto querySingleFlowDto, QueryWrapper<SingleFlow> queryWrapper) {
        if (querySingleFlowDto.getCropTimes() != null) {
            queryWrapper.eq("crop_times", querySingleFlowDto.getCropTimes());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getPartCode())) {
            queryWrapper.eq("part_code", querySingleFlowDto.getPartCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqPartCode())) {
            queryWrapper.eq("part_code", querySingleFlowDto.getEqPartCode());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getMaterialCode())) {
            queryWrapper.eq("material_code", querySingleFlowDto.getMaterialCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqMaterialCode())) {
            queryWrapper.eq("material_code", querySingleFlowDto.getEqMaterialCode());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getMaterialName())) {
            queryWrapper.like("material_name", querySingleFlowDto.getMaterialName());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqMaterialName())) {
            queryWrapper.eq("material_name", querySingleFlowDto.getEqMaterialName());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getStyleClassifyName())) {
            queryWrapper.like("style_classify_name", querySingleFlowDto.getStyleClassifyName());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqStyleClassifyName())) {
            queryWrapper.eq("style_classify_name", querySingleFlowDto.getEqStyleClassifyName());
        }


        if (querySingleFlowDto.getBedNumber() != null) {
            queryWrapper.eq("bed_number", querySingleFlowDto.getBedNumber());
        }


        if (querySingleFlowDto.getNextId() != null) {
            queryWrapper.eq("next_id", querySingleFlowDto.getNextId());
        }


        if (querySingleFlowDto.getPackageNumber() != null) {
            queryWrapper.eq("package_number", querySingleFlowDto.getPackageNumber());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getPiecesCopy())) {
            queryWrapper.like("pieces_copy", querySingleFlowDto.getPiecesCopy());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqPiecesCopy())) {
            queryWrapper.eq("pieces_copy", querySingleFlowDto.getEqPiecesCopy());
        }
    }

    private void extracted1(HangerSingleFlowQueryDto querySingleFlowDto, QueryWrapper<SingleFlow> queryWrapper) {
        if (StrUtil.isNotBlank(querySingleFlowDto.getMinPackageId())) {
            queryWrapper.eq("min_package_id", querySingleFlowDto.getMinPackageId());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqMinPackageId())) {
            queryWrapper.eq("min_package_id", querySingleFlowDto.getEqMinPackageId());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getMaxPackageId())) {
            queryWrapper.eq("max_package_id", querySingleFlowDto.getMaxPackageId());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqMaxPackageId())) {
            queryWrapper.eq("max_package_id", querySingleFlowDto.getEqMaxPackageId());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getModelId())) {
            queryWrapper.eq("model_id", querySingleFlowDto.getModelId());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqModelId())) {
            queryWrapper.eq("model_id", querySingleFlowDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getModelCode())) {
            queryWrapper.eq("model_code", querySingleFlowDto.getModelCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqModelCode())) {
            queryWrapper.eq("model_code", querySingleFlowDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getArticleNo())) {
            queryWrapper.eq("article_no", querySingleFlowDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", querySingleFlowDto.getEqArticleNo());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getMeasures())) {
            queryWrapper.like("measures", querySingleFlowDto.getMeasures());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqMeasures())) {
            queryWrapper.eq("measures", querySingleFlowDto.getEqMeasures());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getColor())) {
            queryWrapper.like("color", querySingleFlowDto.getColor());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqColor())) {
            queryWrapper.eq("color", querySingleFlowDto.getEqColor());
        }
    }

    private void extracted(HangerSingleFlowQueryDto querySingleFlowDto, QueryWrapper<SingleFlow> queryWrapper) {
        if (StrUtil.isNotBlank(querySingleFlowDto.getId())) {
            queryWrapper.eq("id", querySingleFlowDto.getId());
        }

        if (CollUtil.isNotEmpty(querySingleFlowDto.getIdList())) {
            queryWrapper.in("id", querySingleFlowDto.getIdList());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getTenantId())) {
            queryWrapper.eq("tenant_id", querySingleFlowDto.getTenantId());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", querySingleFlowDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getSingleFlowCode())) {
            queryWrapper.eq("single_flow_code", querySingleFlowDto.getSingleFlowCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqSingleFlowCode())) {
            queryWrapper.eq("single_flow_code", querySingleFlowDto.getEqSingleFlowCode());
        }

        if (StrUtil.isNotBlank(querySingleFlowDto.getLineId())) {
            queryWrapper.eq("line_id", querySingleFlowDto.getLineId());
        }

        if (querySingleFlowDto.getSingleFlowStatus() != null) {
            queryWrapper.eq("single_flow_status", querySingleFlowDto.getSingleFlowStatus());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getModelPartId())) {
            queryWrapper.eq("model_part_id", querySingleFlowDto.getModelPartId());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqModelPartId())) {
            queryWrapper.eq("model_part_id", querySingleFlowDto.getEqModelPartId());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getModelPartCode())) {
            queryWrapper.eq("model_part_code", querySingleFlowDto.getModelPartCode());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqModelPartCode())) {
            queryWrapper.eq("model_part_code", querySingleFlowDto.getEqModelPartCode());
        }


        if (StrUtil.isNotBlank(querySingleFlowDto.getModelPartName())) {
            queryWrapper.like("model_part_name", querySingleFlowDto.getModelPartName());
        }
        if (StrUtil.isNotBlank(querySingleFlowDto.getEqModelPartName())) {
            queryWrapper.eq("model_part_name", querySingleFlowDto.getEqModelPartName());
        }
    }
}
