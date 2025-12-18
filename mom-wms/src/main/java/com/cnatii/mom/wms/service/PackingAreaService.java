package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.query.PackingAreaQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 成品仓装箱区表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface PackingAreaService {

    /**
     *  通过excel表格导入成品仓装箱区表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    Boolean importArea(MultipartFile file);

    /**
     * 导出成品仓装箱区表
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @param response 响应
     */
    void exportArea( PackingAreaQueryDto queryPackingAreaDto, HttpServletResponse response);

    /**
     *  查询成品仓装箱区表分页
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表DTO
     * @return {@link PageInfo }<{@link PackingAreaViewDto }>
     */
    PageInfo<PackingAreaViewDto> queryPackingAreaPage(PackingAreaQueryDto queryPackingAreaDto);

    /**
     *  装箱出库
     *
     * @param modifyDto 修改DTO
     * @return {@link Boolean }
     */
    Boolean packingShipment(PackingAreaModifyDto modifyDto);

    /**
     *  查询成品仓装箱区表列表
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表DTO
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    List<PackingAreaViewDto> queryCaseCodeList(PackingAreaQueryDto queryPackingAreaDto);

    /**
     *  PDA-成品仓入库
     *
     * @param modifyDto 修改DTO
     * @return {@link Boolean }
     */
    Boolean finishedWarehouse(PackingAreaModifyDto modifyDto);

    /**
     *  PDA-成品仓调拨
     *
     * @param modifyDto 修改DTO
     * @return {@link String }
     */
    String finishedTransfer(PackingAreaModifyDto modifyDto);

    /**
     *  查询成品出库对应仓装箱区表列表
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表DTO
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    List<PackingAreaViewDto> queryFinishDeliveryList(PackingAreaQueryDto queryPackingAreaDto);

    /**
     *  PAD报工查询-查询成品仓装箱区表列表
     *
     * @param queryDto 查询DTO
     * @return {@link List }<{@link PackingAreaReportBHGetVo }>
     */
    List<PackingAreaReportBHGetVo> queryPackingAreaReportList(PackingAreaQueryDto queryDto);

    /**
     *  查询成品仓装箱区表列表
     *
     * @param queryDto 查询DTO
     * @return {@link PageInfo }<{@link PackingAreaViewDto }>
     */
    PageInfo<PackingAreaViewDto> queryFinishReportPage(PackingAreaQueryDto queryDto);
}
