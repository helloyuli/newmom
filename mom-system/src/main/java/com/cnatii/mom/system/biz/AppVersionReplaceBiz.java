package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.AppVersionReplace;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.common.system.dto.modify.AppVersionReplaceModifyDto;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.common.system.dto.view.AppVersionReplaceViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 应用版本更新表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
public interface AppVersionReplaceBiz extends IService<AppVersionReplace> {

    /**
     * 新增应用版本更新表信息
     *
     * @param addAppVersionReplaceDto 新增应用版本更新表信息
     * @return 新增应用版本更新表信息
     */
    Boolean add(AppVersionReplaceAddDto addAppVersionReplaceDto);


    /**
     * 批量新增应用版本更新表信息
     *
     * @param addAppVersionReplaceDtoList 批量新增应用版本更新表信息
     * @return 批量新增应用版本更新表信息
     */
    Boolean batchAdd(List<AppVersionReplaceAddDto> addAppVersionReplaceDtoList);


    /**
     * 更新应用版本更新表信息
     *
     * @param modifyAppVersionReplaceDto 更新应用版本更新表信息
     * @return 更新应用版本更新表信息
     */
    Boolean update(AppVersionReplaceModifyDto modifyAppVersionReplaceDto);


    /**
     * 删除应用版本更新表信息
     *
     * @param id 应用版本更新表Id
     * @return 删除应用版本更新表信息
     */
    Boolean delete(String id);


    /**
     * 根据应用版本更新表ID查询应用版本更新表信息
     *
     * @param id 应用版本更新表ID
     * @return 根据应用版本更新表ID查询应用版本更新表信息
     */
    AppVersionReplace queryById(String id);


    /**
     * 根据条件查询应用版本更新表 信息
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表 信息
     */
    AppVersionReplace queryByModel(AppVersionReplaceQueryDto queryAppVersionReplaceDto);


    /**
     * 查询应用版本更新表列表（不分页）
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表列表
     */
    List<AppVersionReplace> queryList(AppVersionReplaceQueryDto queryAppVersionReplaceDto);


    /**
     * 分页查询应用版本更新表列表
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表列表
     */
    PageInfo<AppVersionReplaceViewDto> queryAppVersionReplacePage(AppVersionReplaceQueryDto queryAppVersionReplaceDto);

}
