package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.PatchworkPriceMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.PatchworkPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PatchworkPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PatchworkPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PatchworkPriceMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 补片单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface PatchworkPriceMaintainBiz extends IService<PatchworkPriceMaintain> {

        /**
         * 新增补片单价维护表信息
         *
         * @param addPatchworkPriceMaintainDto 新增补片单价维护表信息
         * @return 新增补片单价维护表信息
         */
        Boolean add(PatchworkPriceMaintainAddDto addPatchworkPriceMaintainDto);


        /**
         * 批量新增补片单价维护表信息
         *
         * @param addPatchworkPriceMaintainDtoList 批量新增补片单价维护表信息
         * @return 批量新增补片单价维护表信息
         */
        Boolean batchAdd(List<PatchworkPriceMaintainAddDto> addPatchworkPriceMaintainDtoList);


        /**
         * 更新补片单价维护表信息
         *
         * @param modifyPatchworkPriceMaintainDto 更新补片单价维护表信息
         * @return 更新补片单价维护表信息
         */
        Boolean update(PatchworkPriceMaintainModifyDto modifyPatchworkPriceMaintainDto);


        /**
         * 删除补片单价维护表信息
         *
         * @param id 补片单价维护表Id
         * @return 删除补片单价维护表信息
         */
        Boolean delete(String id);


        /**
         * 根据补片单价维护表ID查询补片单价维护表信息
         *
         * @param id 补片单价维护表ID
         * @return 根据补片单价维护表ID查询补片单价维护表信息
         */
    PatchworkPriceMaintain queryById(String id);


        /**
         * 根据条件查询补片单价维护表 信息
         *
         * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
         * @return 补片单价维护表 信息
         */
    PatchworkPriceMaintain queryByModel(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto);


        /**
         * 查询补片单价维护表列表（不分页）
         *
         * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
         * @return 补片单价维护表列表
         */
        List<PatchworkPriceMaintain> queryList(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto);


        /**
         * 分页查询补片单价维护表列表
         *
         * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
         * @return 补片单价维护表列表
         */
        PageInfo<PatchworkPriceMaintainViewDto> queryPatchworkPriceMaintainPage(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto);

        }
