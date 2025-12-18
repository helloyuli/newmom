package com.cnatii.mom.product.service;

/**
 * <p>
 * 报工汇总查询表 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
public interface ReportGroupPrintService {

    /**
     * 统计车缝线外的数据
     * @param date
     * @return
     */
    boolean recordGroup(String date);

    /**
     * 统计车缝线内的数据
     * @param date
     * @return
     */
    boolean recordGroupInner(String date);
}
