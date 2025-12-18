package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.query.OutInDetailsQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 出入库明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
public interface OutInDetailsService {

    /**
     * 入库明细查询
     *
     * @param queryOutInDetailsDto 详细查询dto
     * @return {@link PageInfo }<{@link OutInDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/13 19:21:57
     */
    PageInfo<OutInDetailsViewDto> queryInPage(OutInDetailsQueryDto queryOutInDetailsDto);

    /**
     * 出库明细查询
     *
     * @param queryOutInDetailsDto 详细查询dto
     * @return {@link PageInfo }<{@link OutInDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/13 19:21:44
     */
    PageInfo<OutInDetailsViewDto> queryOutPage(OutInDetailsQueryDto queryOutInDetailsDto);

    /**
     * 导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/06/13 19:21:39
     */
    void export(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response);

    /**
     * 出库明细导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/04 09:24:21
     */
    void outExport(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response);

    /**
     * 入库明细导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/04 09:24:21
     */
    void inExport(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response);
}
