package com.cnatii.mom.system.remote;

import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.delete.DeleteFunctionMenuMapDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.mapper.SystemFunctionMenuMapMapper;
import com.cnatii.mom.system.service.SystemFunctionMenuMapService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统功能菜单映射远程接口
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/systemFunctionMenuMap")
public class SystemFunctionMenuMapRemote {

    @Resource
    private SystemFunctionMenuMapBiz systemFunctionMenuMapBiz;

    @Resource
    private SystemFunctionMenuMapService systemFunctionMenuMapService;

    /**
     * 查询系统功能菜单映射列表
     *
     * @param queryDto 查询条件
     * @return 系统功能菜单映射列表
     */
    @PostMapping("/queryList")
    public List<SystemFunctionMenuMapViewDto> queryList(@RequestBody SystemFunctionMenuMapQueryDto queryDto) {
        List<SystemFunctionMenuMap> list = systemFunctionMenuMapBiz.queryList(queryDto);
        return SystemFunctionMenuMapMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    /**
     * 批量新增系统功能菜单映射
     *
     * @param addDtoList 新增列表
     * @return 新增结果
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<SystemFunctionMenuMapAddDto> addDtoList) {
        return systemFunctionMenuMapBiz.batchAdd(addDtoList);
    }

    /**
     * 批量新增系统功能菜单映射（保留ID）
     *
     * @param viewDtoList 系统功能菜单映射列表（包含ID）
     * @return 新增结果
     */
    @PostMapping("/batchAddWithId")
    public Boolean batchAddWithId(@RequestBody List<SystemFunctionMenuMapViewDto> viewDtoList) {
        List<SystemFunctionMenuMap> infoList = new ArrayList<>();
        for (SystemFunctionMenuMapViewDto viewDto : viewDtoList) {
            SystemFunctionMenuMap map = SystemFunctionMenuMap.builder()
                    .id(viewDto.getId())
                    .functionId(viewDto.getFunctionId())
                    .functionPath(viewDto.getFunctionPath())
                    .menuCode(viewDto.getMenuCode())
                    .menuName(viewDto.getMenuName())
                    .statisticsEnabled(viewDto.getStatisticsEnabled())
                    .build();
            infoList.add(map);
        }
        return systemFunctionMenuMapBiz.saveBatch(infoList);
    }

    /**
     * 删除系统功能菜单映射
     *
     * @param id 映射ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    public Boolean delete(@RequestBody String id) {
        return systemFunctionMenuMapBiz.delete(id);
    }

    /**
     * 新增功能菜单映射（内部包含存在性检查）
     *
     * @param dto 新增参数
     * @return 新增结果
     */
    @PostMapping("/addFunctionMenuMap")
    public Boolean addFunctionMenuMap(@RequestBody SystemFunctionMenuMapPostDto dto) {
        return systemFunctionMenuMapService.add(dto);
    }

    /**
     * 根据 functionPath 和 menuCode 删除系统功能菜单映射
     *
     * @param dto 删除参数
     */
    @PostMapping("/deleteFunctionMenuMap")
    public void deleteFunctionMenuMap(@RequestBody DeleteFunctionMenuMapDto dto) {
        systemFunctionMenuMapService.deleteByFunctionPathAndMenuCode(dto.getFunctionPath(), dto.getMenuCode());
    }
}

