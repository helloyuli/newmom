package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.delete.DeleteFunctionMenuMapDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/systemFunctionMenuMap", contextId = "SystemFunctionMenuMapClient")
public interface SystemFunctionMenuMapClient {
    /**
     * 查询系统功能
     */
    @PostMapping("/queryList")
    List<SystemFunctionMenuMapViewDto> queryList(@RequestBody SystemFunctionMenuMapQueryDto queryDto);

    /**
     * 批量新增系统功能菜单映射
     *
     * @param addDtoList 新增列表
     * @return 新增结果
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<SystemFunctionMenuMapAddDto> addDtoList);

    /**
     * 批量新增系统功能菜单映射（保留ID）
     *
     * @param viewDtoList 系统功能菜单映射列表（包含ID）
     * @return 新增结果
     */
    @PostMapping("/batchAddWithId")
    Boolean batchAddWithId(@RequestBody List<SystemFunctionMenuMapViewDto> viewDtoList);

    /**
     * 删除系统功能菜单映射
     *
     * @param id 映射ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    Boolean delete(@RequestBody String id);

    /**
     * 新增功能菜单映射（内部包含存在性检查）
     *
     * @param dto 新增参数
     * @return 新增结果
     */
    @PostMapping("/addFunctionMenuMap")
    Boolean addFunctionMenuMap(@RequestBody SystemFunctionMenuMapPostDto dto);

    /**
     * 根据 functionPath 和 menuCode 删除系统功能菜单映射
     *
     * @param dto 删除参数
     */
    @PostMapping("/deleteFunctionMenuMap")
    void deleteFunctionMenuMap(@RequestBody DeleteFunctionMenuMapDto dto);
}
