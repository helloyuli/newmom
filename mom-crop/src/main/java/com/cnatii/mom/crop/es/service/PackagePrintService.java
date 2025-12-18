package com.cnatii.mom.crop.es.service;

import com.cnatii.mom.crop.es.entity.PackagePrint;

import java.util.List;

/**
 * @ClassName DocumentPrintService
 * @Description
 * @Author fyname
 * @Date 2023-11-05 10:40
 * @Version 1.0
 */

public interface PackagePrintService {

    /**
     * 批量保存
     * @param packagePrintList
     * @return
     */
    Integer insertBatch(List<PackagePrint> packagePrintList);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    PackagePrint selectById(String id);

    /**
     * 批量查询
     * @param ids
     * @return
     */
    List<PackagePrint> selectBatchById(List<String> ids);

    /**
     * 批量更新
     * @param packagePrintList
     * @return
     */
    Integer updateBatchById(List<PackagePrint> packagePrintList);
}
