package com.cnatii.mom.system.service;


import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.sync.SystemFunctionSyncDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.system.vo.output.SystemFunctionMenuMapGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionMenuMapQueryVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 功能菜单映射 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
public interface SystemFunctionMenuMapService {


    /**
     * 查询列表（不分页）
     *
     * @param querySystemFunctionDto 查询dto
     * @return 列表
     */
    List<SystemFunctionMenuMapViewDto> queryList(SystemFunctionMenuMapQueryDto querySystemFunctionDto);

    /**
     * 新增
     *
     * @param dto 新增参数
     * @return 新增结果
     */
    Boolean add(SystemFunctionMenuMapPostDto dto);

    /**
     * 根据菜单id查询功能菜单映射列表
     *
     * @param querySystemFunctionMenuMapVo 查询参数
     * @return List<SystemFunctionMenuMap>
     */
    List<SystemFunctionMenuMapGetVo> queryListByMenuId(SystemFunctionMenuMapQueryVo querySystemFunctionMenuMapVo);

    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);

    /**
     * 同步系统功能和系统功能菜单映射
     *
     * @param syncDto 同步数据
     */
    void syncSystemFunctions(SystemFunctionSyncDto syncDto);

    /**
     * 根据 functionPath 和 menuCode 删除系统功能菜单映射
     *
     * @param functionPath 功能路径
     * @param menuCode     菜单代码
     */
    void deleteByFunctionPathAndMenuCode(String functionPath, String menuCode);
}
