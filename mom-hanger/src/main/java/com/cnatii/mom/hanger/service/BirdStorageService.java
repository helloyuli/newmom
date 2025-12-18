package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
public interface BirdStorageService {

    /**
     * 库存管理导出
     *
     * @param queryBirdStorageDto
     * @param response
     */
    void exportReport(BirdStorageQueryDto queryBirdStorageDto, HttpServletResponse response);


    /**
     * 出入库方案查询
     *
     * @param queryBirdStorageDto
     * @return
     */
    PageInfo<BirdStorageViewDto> queryOutPutBound(BirdStorageQueryDto queryBirdStorageDto);

    /**
     * 出入库汇总统计导出
     * @param queryBirdStorageDto
     * @param response
     */
    void outPutBoundeExport(BirdStorageQueryDto queryBirdStorageDto, HttpServletResponse response);
}
