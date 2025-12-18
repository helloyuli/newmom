package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountMenuClient;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.sync.SystemFunctionSyncDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.mapper.SystemFunctionMapper;
import com.cnatii.mom.system.mapper.SystemFunctionMenuMapMapper;
import com.cnatii.mom.system.service.SystemFunctionMenuMapService;
import com.cnatii.mom.system.vo.input.poi.EasyPoiSystemFunctionVo;
import com.cnatii.mom.system.vo.output.SystemFunctionMenuMapGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionMenuMapQueryVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 功能菜单映射 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Service
@Slf4j
public class SystemFunctionMenuMapServiceImpl implements SystemFunctionMenuMapService {
    @Resource
    private SystemFunctionBiz functionBiz;
    @Resource
    private SystemFunctionMenuMapBiz functionMenuMapBiz;
    @Resource
    private AccountMenuClient accountMenuClient;

    @Override
    public List<SystemFunctionMenuMapViewDto> queryList(SystemFunctionMenuMapQueryDto querySystemFunctionDto) {
        List<SystemFunctionMenuMap> dataList = functionMenuMapBiz.queryList(SystemFunctionMenuMapQueryDto.builder()
                .functionPath(querySystemFunctionDto.getFunctionPath()).build());
        List<SystemFunctionMenuMapViewDto> list = SystemFunctionMenuMapMapper.INSTANCE.entityList2ViewDtoList(dataList);
        List<String> idList = list.stream().map(SystemFunctionMenuMapViewDto::getFunctionId).toList();
        List<SystemFunction> systemFunctions = functionBiz.queryList(SystemFunctionQueryDto.builder().idList(idList).build());
        for (SystemFunctionMenuMapViewDto data : list) {
            systemFunctions.stream()
                    .filter(s -> s.getId().equals(data.getFunctionId()))
                    .findFirst()
                    .ifPresent(systemFunction -> data.setFunctionName(systemFunction.getFunctionName()));
        }
        return list;
    }

    @Override
    public Boolean add(SystemFunctionMenuMapPostDto dto) {
        SystemFunction function = functionBiz.getOne(new LambdaQueryWrapper<SystemFunction>()
                .eq(SystemFunction::getFunctionPath, dto.getFunctionPath()), false);
        if (function == null) {
            throw new ServiceException("新增失败,功能不存在，请重新检查功能代码");
        }
        AccountMenuViewDto menu = accountMenuClient.queryMenu(AccountMenuQueryDto.builder().id(dto.getMenuId()).build());
        if (menu == null) {
            throw new CheckedException("菜单不存在,请检查参数");
        }
        long count = functionMenuMapBiz.count(new LambdaQueryWrapper<SystemFunctionMenuMap>()
                .eq(SystemFunctionMenuMap::getFunctionPath, dto.getFunctionPath())
                .eq(SystemFunctionMenuMap::getMenuCode, menu.getTargetId()));
        if (count != 0L) {
            return true;
        }

        return functionMenuMapBiz.add(SystemFunctionMenuMapAddDto.builder()
                .functionId(function.getId())
                .functionPath(function.getFunctionPath())
                .menuCode(menu.getTargetId())
                .menuName(menu.getTitle())
                .statisticsEnabled(dto.getStatisticsEnabled())
                .build());
    }

    @Override
    public List<SystemFunctionMenuMapGetVo> queryListByMenuId(SystemFunctionMenuMapQueryVo querySystemFunctionMenuMapVo) {
        AccountMenuViewDto accountMenuViewDto = accountMenuClient.queryMenu(AccountMenuQueryDto.builder()
                .id(querySystemFunctionMenuMapVo.getMenuId()).build());
        List<SystemFunctionMenuMapGetVo> list = new ArrayList<>();
        if (accountMenuViewDto != null) {
            List<SystemFunctionMenuMap> dataList = functionMenuMapBiz.queryList(SystemFunctionMenuMapQueryDto.builder()
                    .menuCode(accountMenuViewDto.getTargetId()).build());
            if (CollUtil.isEmpty(dataList)) {
                return list;
            }
            list = SystemFunctionMenuMapMapper.INSTANCE.entityList2VoList(dataList);

            List<String> idList = list.stream().map(SystemFunctionMenuMapGetVo::getFunctionId).toList();
            List<SystemFunction> systemFunctions = functionBiz.listByIds(idList);
            for (SystemFunctionMenuMapGetVo map : list) {
                if (map.getStatisticsEnabled()) {
                    map.setStatisticsEnabledName("是");
                }
                SystemFunction systemFunction = systemFunctions.stream().filter(s -> s.getId().equals(map.getFunctionId())).findFirst().orElse(null);
                if (systemFunction != null) {
                    map.setFunctionName(systemFunction.getFunctionName());
                }
            }
        }
        return list;
    }

    @Override
    public void importExcel(MultipartFile file) {
        List<EasyPoiSystemFunctionVo> importList = getImportList(file);
        List<AccountMenuViewDto> menyList = accountMenuClient.queryList(AccountMenuQueryDto.builder().build());

        List<SystemFunctionMenuMap> addList = new ArrayList<>();
        for (EasyPoiSystemFunctionVo data : importList) {
            SystemFunction function = functionBiz.getOne(new LambdaQueryWrapper<SystemFunction>()
                    .eq(SystemFunction::getFunctionPath, data.getFunctionPath()), false);
            if (function == null) {
                String[] split = data.getFunctionPath().split(":");
                function = new SystemFunction().builder()
                        .functionPath(data.getFunctionPath())
                        .functionName(data.getFunctionName())
                        .moduleType(split[0])
                        .build();
                functionBiz.save(function);
            }
            AccountMenuViewDto menu = menyList.stream().filter(m -> data.getMenuCode().equals(m.getTargetId())).findFirst().orElse(null);
            if (menu == null) {
                throw new CheckedException("菜单主键为：" + data.getMenuCode() + "不存在");
            }
            // 删除已存在的关联关系，重新添加
            functionMenuMapBiz.remove(new LambdaQueryWrapper<SystemFunctionMenuMap>()
                    .eq(SystemFunctionMenuMap::getFunctionId, function.getId())
                    .eq(SystemFunctionMenuMap::getMenuCode, menu.getTargetId()));

            addList.add(SystemFunctionMenuMap.builder()
                    .functionId(function.getId())
                    .functionPath(function.getFunctionPath())
                    .menuCode(menu.getTargetId())
                    .statisticsEnabled(data.getStatisticsEnabled())
                    .menuName(menu.getTitle()).build());
        }
        if (!addList.isEmpty()) {
            VOUtil.fillCreateList(addList);
            functionMenuMapBiz.saveBatch(addList);
        }
    }

    private static List<EasyPoiSystemFunctionVo> getImportList(MultipartFile file) {
        List<EasyPoiSystemFunctionVo> importList = ExcelUtil.getImportExcelList(file, EasyPoiSystemFunctionVo.class);
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getFunctionPath()) && StrUtil.isNotBlank(i.getMenuCode())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        for (EasyPoiSystemFunctionVo data : importList) {
            data.setMenuCode(data.getMenuCode().trim());
            data.setFunctionPath(data.getFunctionPath().trim());
            data.setFunctionPath(data.getFunctionPath().replaceAll(":", "/"));
            if (!data.getFunctionPath().startsWith("/")) {
                data.setFunctionPath("/" + data.getFunctionPath());
            }
        }
        return importList;
    }

    @Override
    public void syncSystemFunctions(SystemFunctionSyncDto syncDto) {
        if (syncDto == null) {
            return;
        }

        // 同步系统功能
        if (CollUtil.isNotEmpty(syncDto.getSystemFunctions())) {
            syncSystemFunctionList(syncDto.getSystemFunctions());
        }

        // 同步系统功能菜单映射
        if (CollUtil.isNotEmpty(syncDto.getSystemFunctionMenuMaps()) && StrUtil.isNotBlank(syncDto.getMenuCode())) {
            syncSystemFunctionMenuMapList(syncDto.getSystemFunctionMenuMaps(), syncDto.getMenuCode());
        }
    }

    /**
     * 同步系统功能列表
     *
     * @param sourceFunctions 源系统功能列表
     */
    private void syncSystemFunctionList(List<SystemFunctionViewDto> sourceFunctions) {
        // 查询目标环境已有的系统功能（通过functionPath查询）
        List<String> idList = sourceFunctions.stream()
                .map(SystemFunctionViewDto::getId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        List<SystemFunction> targetFunctionList = new ArrayList<>();
        if (CollUtil.isNotEmpty(idList)) {
            targetFunctionList = functionBiz.queryList(
                    SystemFunctionQueryDto.builder()
                            .idList(idList)
                            .build());
        }

        List<String> targetFunctionIdList = targetFunctionList.stream()
                .map(SystemFunction::getId)
                .toList();
        List<String> sourceFunctionIdList = sourceFunctions.stream()
                .map(SystemFunctionViewDto::getId)
                .toList();

        // 找出需要新增的系统功能（通过ID对比，保留传入数据的ID）
        List<SystemFunction> addFunctionList = new ArrayList<>();
        for (SystemFunctionViewDto sourceFunction : sourceFunctions) {
            if (!targetFunctionIdList.contains(sourceFunction.getId())) {
                addFunctionList.add(SystemFunctionMapper.INSTANCE.viewDto2Entity(sourceFunction));
            }
        }

        // 找出需要删除的系统功能
        List<String> deleteFunctionIdList = new ArrayList<>();
        for (String targetFunctionId : targetFunctionIdList) {
            if (!sourceFunctionIdList.contains(targetFunctionId)) {
                deleteFunctionIdList.add(targetFunctionId);
            }
        }

        // 批量新增系统功能（保留传入数据的ID）
        if (CollUtil.isNotEmpty(addFunctionList)) {
            functionBiz.saveBatch(addFunctionList);
        }

        // 批量删除系统功能
        if (CollUtil.isNotEmpty(deleteFunctionIdList)) {
            functionBiz.removeBatchByIds(deleteFunctionIdList);
        }
    }

    /**
     * 同步系统功能菜单映射列表
     *
     * @param sourceMaps 源系统功能菜单映射列表
     * @param menuCode   菜单代码
     */
    private void syncSystemFunctionMenuMapList(List<SystemFunctionMenuMapViewDto> sourceMaps, String menuCode) {
        // 查询目标环境已有的系统功能菜单映射（通过menuCode查询）
        List<SystemFunctionMenuMap> targetMapList = functionMenuMapBiz.queryList(
                SystemFunctionMenuMapQueryDto.builder()
                        .menuCode(menuCode)
                        .build());

        List<String> targetMapIdList = targetMapList.stream()
                .map(SystemFunctionMenuMap::getId)
                .toList();
        List<String> sourceMapIdList = sourceMaps.stream()
                .map(SystemFunctionMenuMapViewDto::getId)
                .toList();

        // 找出需要新增的映射（通过ID对比，保留传入数据的ID）
        List<SystemFunctionMenuMap> addMapList = new ArrayList<>();
        for (SystemFunctionMenuMapViewDto sourceMap : sourceMaps) {
            if (!targetMapIdList.contains(sourceMap.getId())) {
                addMapList.add(SystemFunctionMenuMapMapper.INSTANCE.viewDto2Entity(sourceMap));
            }
        }


        // 批量新增映射（保留传入数据的ID）
        if (CollUtil.isNotEmpty(addMapList)) {
            functionMenuMapBiz.saveBatch(addMapList);
        }

        // 找出需要删除的映射
        List<String> deleteMapIdList = new ArrayList<>();
        for (String targetMapId : targetMapIdList) {
            if (!sourceMapIdList.contains(targetMapId)) {
                deleteMapIdList.add(targetMapId);
            }
        }
        // 批量删除映射
        if (CollUtil.isNotEmpty(deleteMapIdList)) {
            functionMenuMapBiz.removeBatchByIds(deleteMapIdList);
        }
    }

    @Override
    public void deleteByFunctionPathAndMenuCode(String functionPath, String menuCode) {
        if (StrUtil.isBlank(functionPath) || StrUtil.isBlank(menuCode)) {
            return;
        }
        // 查询 SystemFunctionMenuMap 是否存在
        List<SystemFunctionMenuMap> existingMaps = functionMenuMapBiz.queryList(
                SystemFunctionMenuMapQueryDto.builder()
                        .functionPath(functionPath)
                        .menuCode(menuCode)
                        .build());
        // 如果存在则删除
        if (CollUtil.isNotEmpty(existingMaps)) {
            List<String> deleteIdList = existingMaps.stream()
                    .map(SystemFunctionMenuMap::getId)
                    .toList();
            functionMenuMapBiz.removeBatchByIds(deleteIdList);
        }
    }
}
