package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SewingPickMaterial;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SewingPickMaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SewingPickMaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SewingPickMaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SewingPickMaterialViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 领料缝制表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SewingPickMaterialBiz extends IService<SewingPickMaterial> {

    /**
     * 新增领料缝制表信息
     *
     * @param addSewingPickMaterialDto 新增领料缝制表信息
     * @return 新增领料缝制表信息
     */
    Boolean add(SewingPickMaterialAddDto addSewingPickMaterialDto);


    /**
     * 批量新增领料缝制表信息
     *
     * @param addSewingPickMaterialDtoList 批量新增领料缝制表信息
     * @return 批量新增领料缝制表信息
     */
    Boolean batchAdd(List<SewingPickMaterialAddDto> addSewingPickMaterialDtoList);


    /**
     * 更新领料缝制表信息
     *
     * @param modifySewingPickMaterialDto 更新领料缝制表信息
     * @return 更新领料缝制表信息
     */
    Boolean update(SewingPickMaterialModifyDto modifySewingPickMaterialDto);


    /**
     * 删除领料缝制表信息
     *
     * @param id 领料缝制表Id
     * @return 删除领料缝制表信息
     */
    Boolean delete(String id);


    /**
     * 根据领料缝制表ID查询领料缝制表信息
     *
     * @param id 领料缝制表ID
     * @return 根据领料缝制表ID查询领料缝制表信息
     */
    SewingPickMaterial queryById(String id);


    /**
     * 根据条件查询领料缝制表 信息
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表 信息
     */
    SewingPickMaterial queryByModel(SewingPickMaterialQueryDto querySewingPickMaterialDto);


    /**
     * 查询领料缝制表列表（不分页）
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表列表
     */
    List<SewingPickMaterial> queryList(SewingPickMaterialQueryDto querySewingPickMaterialDto);


    /**
     * 分页查询领料缝制表列表
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表列表
     */
    PageInfo<SewingPickMaterialViewDto> querySewingPickMaterialPage(SewingPickMaterialQueryDto querySewingPickMaterialDto);

}
