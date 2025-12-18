package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.modify.ClassMeteModifyDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.crop.entity.ClassMete;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪班组分配 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
public interface ClassMeteBiz extends IService<ClassMete> {

    /**
     * 新增裁剪班组分配信息
     *
     * @param addClassMeteDto 新增裁剪班组分配信息
     * @return 新增裁剪班组分配信息
     */
    Boolean add(ClassMeteAddDto addClassMeteDto);


    /**
     * 批量新增裁剪班组分配信息
     *
     * @param addClassMeteDtoList 批量新增裁剪班组分配信息
     * @return 批量新增裁剪班组分配信息
     */
    Boolean batchAdd(List<ClassMeteAddDto> addClassMeteDtoList);


    /**
     * 更新裁剪班组分配信息
     *
     * @param modifyClassMeteDto 更新裁剪班组分配信息
     * @return 更新裁剪班组分配信息
     */
    Boolean update(ClassMeteModifyDto modifyClassMeteDto);


    /**
     * 删除裁剪班组分配信息
     *
     * @param id 裁剪班组分配Id
     * @return 删除裁剪班组分配信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪班组分配ID查询裁剪班组分配信息
     *
     * @param id 裁剪班组分配ID
     * @return 根据裁剪班组分配ID查询裁剪班组分配信息
     */
    ClassMete queryById(String id);


    /**
     * 根据条件查询裁剪班组分配 信息
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配 信息
     */
    ClassMete queryByModel(ClassMeteQueryDto queryClassMeteDto);


    /**
     * 查询裁剪班组分配列表（不分页）
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配列表
     */
    List<ClassMete> queryList(ClassMeteQueryDto queryClassMeteDto);


    /**
     * 分页查询裁剪班组分配列表
     *
     * @param queryClassMeteDto 查询裁剪班组分配dto
     * @return 裁剪班组分配列表
     */
    PageInfo<ClassMeteViewDto> queryClassMetePage(ClassMeteQueryDto queryClassMeteDto);

    /**
     * 批量分配班组
     * @param idList
     * @param deptId
     * @param deptName
     * @return
     */
    Boolean batchClassMete(List<String> idList, String deptId, String deptName);

    /**
     * 根据裁剪id删除
     * @param cropPlanId
     * @return {@link Boolean}
     */
    Boolean delByCropPlanId(String cropPlanId);

}
