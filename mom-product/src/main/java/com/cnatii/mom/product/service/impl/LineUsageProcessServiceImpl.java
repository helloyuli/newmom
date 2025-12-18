package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessItemQueryDto;
import com.cnatii.mom.product.biz.LineUsageProcessBiz;
import com.cnatii.mom.product.biz.LineUsageProcessItemBiz;
import com.cnatii.mom.product.dto.view.LineUsageProcessItemListViewDto;
import com.cnatii.mom.product.entity.LineUsageProcessItem;
import com.cnatii.mom.product.service.LineUsageProcessItemService;
import com.cnatii.mom.product.service.LineUsageProcessService;
import com.cnatii.mom.product.vo.input.LineUsageProcessImportVo;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemListPostVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * <p>
 * 线用量工序表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Slf4j
@Service
public class LineUsageProcessServiceImpl implements LineUsageProcessService {

    @Resource
    private LineUsageProcessBiz lineUsageProcessBiz;

    @Resource
    private LineUsageProcessItemBiz lineUsageProcessItemBiz;

    @Resource
    private LineUsageProcessItemService lineUsageProcessItemService;


    @Override
    public Map<String, Object> importValue(MultipartFile file, String lineUsageId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<LineUsageProcessImportVo> lineUsageProcessList = null;
        try {
            lineUsageProcessList = ExcelImportUtil.importExcel(fileStream, LineUsageProcessImportVo.class, params);
        } catch (Exception e) {
            log.error("线用量工序导入失败:{}", e.getMessage());
            throw new ServiceException("线用量工序导入失败");
        }

        //1. 校验导入数据
        if (CollUtil.isEmpty(lineUsageProcessList)) {
            throw new ServiceException("表格为空，无可导入的数据");
        }

        // 处理导入数据 - 逐行处理，统计成功和失败
        return processImportData(lineUsageProcessList, lineUsageId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(String lineUsageProcessId) {

        lineUsageProcessBiz.delete(lineUsageProcessId);

        List<LineUsageProcessItem> lineUsageProcessItemList = lineUsageProcessItemBiz.queryList(LineUsageProcessItemQueryDto.builder()
                .lineUsageProcessId(lineUsageProcessId)
                .build());
        if (CollUtil.isNotEmpty(lineUsageProcessItemList)) {
            lineUsageProcessItemBiz.removeBatchByIds(lineUsageProcessItemList);
        }
        return true;
    }

    /**
     * 处理导入数据 - 逐行处理，统计成功和失败
     *
     * @param lineUsageProcessList 线用量工序列表
     * @param lineUsageId          线用量主表ID
     * @return 处理结果
     */
    private Map<String, Object> processImportData(List<LineUsageProcessImportVo> lineUsageProcessList, String lineUsageId) {
        int totalCount = lineUsageProcessList.size();
        int successCount = 0;
        int failCount = 0;
        List<String> errorMessages = new ArrayList<>();

        // 逐行处理
        for (int i = 0; i < lineUsageProcessList.size(); i++) {
            LineUsageProcessImportVo importVo = lineUsageProcessList.get(i);
            try {
                // 逐行事务控制
                processSingleLine(importVo, lineUsageId, i + 1);
                successCount++;
            } catch (Exception e) {
                failCount++;
                String errorMsg = String.format("第%d行导入失败: %s", i + 1, e.getMessage());
                log.error(errorMsg, e);
                errorMessages.add(errorMsg);
                // 失败则跳过，继续处理下一行
            }
        }

        // 构建返回结果
        Map<String, Object> result = new HashMap<>();
        if (successCount > 0) {
            // 只要有成功的就算导入成功
            result.put("success", true);
            result.put("message", String.format("导入完成！成功：%d条，失败：%d条", successCount, failCount));
        } else {
            // 全部失败才算导入失败
            result.put("success", false);
            result.put("message", String.format("导入失败！成功：%d条，失败：%d条", successCount, failCount));
        }
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        result.put("totalCount", totalCount);
        result.put("errorMessages", errorMessages);

        return result;
    }

    /**
     * 处理单行数据 - 每行独立事务
     *
     * @param importVo    导入VO
     * @param lineUsageId 线用量主表ID
     * @param lineNumber  行号（用于错误日志）
     */
    protected void processSingleLine(LineUsageProcessImportVo importVo, String lineUsageId, int lineNumber) {
        // 1. 将导入VO转换为PostVO（只包含基础字段）
        LineUsageProcessItemListPostVo postVo = convertImportVoToPostVo(importVo, lineUsageId);

        // 2. 校验和转换数据（调用LineUsageProcessItemService的verifyAndConvert方法）
        List<LineUsageProcessItemListViewDto> convertedVoList = lineUsageProcessItemService.verifyAndConvert(Collections.singletonList(postVo));

        // 3. 保存数据（调用LineUsageProcessItemService的saveItemList方法）
        if (CollUtil.isNotEmpty(convertedVoList)) {
            // 需要将GetVo转换回PostVo才能调用saveItemList
            // 这里简化处理，直接使用转换后的数据
            List<LineUsageProcessItemListPostVo> saveVoList = convertGetVoToPostVoList(convertedVoList);
            Boolean saveResult = lineUsageProcessItemService.saveItemList(saveVoList);
            if (!Boolean.TRUE.equals(saveResult)) {
                throw new ServiceException("保存数据失败");
            }
        } else {
            throw new ServiceException("数据转换失败，返回结果为空");
        }
    }

    /**
     * 将导入VO转换为PostVO
     *
     * @param importVo    导入VO
     * @param lineUsageId 线用量主表ID
     * @return PostVO
     */
    private LineUsageProcessItemListPostVo convertImportVoToPostVo(LineUsageProcessImportVo importVo, String lineUsageId) {
        return LineUsageProcessItemListPostVo.builder()
                .lineUsageId(lineUsageId)
                .processName(importVo.getProcessName())
                .deviceTypeName(importVo.getDeviceTypeName())
                .workshopName(importVo.getWorkshopName())
                .componentName(importVo.getComponentName())
                .build();
    }

    /**
     * 将GetVo转换为PostVo列表
     *
     * @param getVoList GetVo列表
     * @return PostVo列表
     */
    private List<LineUsageProcessItemListPostVo> convertGetVoToPostVoList(List<LineUsageProcessItemListViewDto> getVoList) {
        return getVoList.stream().map(vo -> LineUsageProcessItemListPostVo.builder()
                .lineUsageId(vo.getLineUsageId())
                .lineUsageProcessId(vo.getLineUsageProcessId())
                .processName(vo.getProcessName())
                .deviceTypeId(vo.getDeviceTypeId())
                .deviceTypeName(vo.getDeviceTypeName())
                .workshop(vo.getWorkshop())
                .workshopName(vo.getWorkshopName())
                .component(vo.getComponent())
                .componentName(vo.getComponentName())
                .stitchType(vo.getStitchType())
                .stitchLength(vo.getStitchLength())
                .totalLength(vo.getTotalLength())
                .originalLength(vo.getOriginalLength())
                .faceLength(vo.getFaceLength())
                .faceColour(vo.getFaceColour())
                .faceMaterialType(vo.getFaceMaterialType())
                .bottomLength(vo.getBottomLength())
                .bottomColour(vo.getBottomColour())
                .bottomMaterialType(vo.getBottomMaterialType())
                .build()).toList();
    }

}
