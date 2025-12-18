package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.WorkshopAccount;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工段用户关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
public interface WorkshopAccountBiz extends IService<WorkshopAccount> {

    /**
     * 新增工段用户关联表信息
     *
     * @param addWorkshopAccountDto 新增工段用户关联表信息
     * @return 新增工段用户关联表信息
     */
    Boolean add(WorkshopAccountAddDto addWorkshopAccountDto);


    /**
     * 批量新增工段用户关联表信息
     *
     * @param addWorkshopAccountDtoList 批量新增工段用户关联表信息
     * @return 批量新增工段用户关联表信息
     */
    Boolean batchAdd(List<WorkshopAccountAddDto> addWorkshopAccountDtoList);


    /**
     * 更新工段用户关联表信息
     *
     * @param modifyWorkshopAccountDto 更新工段用户关联表信息
     * @return 更新工段用户关联表信息
     */
    Boolean update(WorkshopAccountModifyDto modifyWorkshopAccountDto);


    /**
     * 删除工段用户关联表信息
     *
     * @param id 工段用户关联表Id
     * @return 删除工段用户关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据工段用户关联表ID查询工段用户关联表信息
     *
     * @param id 工段用户关联表ID
     * @return 根据工段用户关联表ID查询工段用户关联表信息
     */
    WorkshopAccount queryById(String id);


    /**
     * 根据条件查询工段用户关联表 信息
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表 信息
     */
    WorkshopAccount queryByModel(WorkshopAccountQueryDto queryWorkshopAccountDto);


    /**
     * 查询工段用户关联表列表（不分页）
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表列表
     */
    List<WorkshopAccount> queryList(WorkshopAccountQueryDto queryWorkshopAccountDto);


    /**
     * 分页查询工段用户关联表列表
     *
     * @param queryWorkshopAccountDto 查询工段用户关联表dto
     * @return 工段用户关联表列表
     */
    PageInfo<WorkshopAccountViewDto> queryWorkshopAccountPage(WorkshopAccountQueryDto queryWorkshopAccountDto);

}
