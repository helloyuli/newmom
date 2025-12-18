package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS松布管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
public interface RelaxClothService {

    /**
     * 查询松弛布料页面
     *
     * @param queryRelaxClothDto 查询松弛布料dto
     * @return {@link PageInfo }<{@link RelaxClothDetailViewDto }>
     * @author lifuhao
     * @date 2024/06/18 15:42:41
     */
    PageInfo<RelaxClothViewDto> queryRelaxClothPage(RelaxClothQueryDto queryRelaxClothDto);

    /**
     * 确认松弛布
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/19 11:12:09
     */
    Boolean confirmRelaxCloth(RelaxClothModifyDto modifyDto);


    /**
     * 导出
     *
     * @param relaxClothQueryDto 导出查询dto
     * @param response           导出
     * @author lifuhao
     * @date 2024/06/19 17:21:55
     */
    void export(RelaxClothQueryDto relaxClothQueryDto, HttpServletResponse response);

    /**
     * 按id扫描码查询
     *
     * @param id 身份证件
     * @return {@link RelaxClothDetail }
     * @author lifuhao
     * @date 2024/06/20 09:04:57
     */
    RelaxClothDetail scanCodeQueryById(String id);

    /**
     * 查询列表
     *
     * @param queryRelaxClothDto 查询松弛布dto
     * @return {@link List }<{@link RelaxClothViewDto }>
     * @author lifuhao
     * @date 2024/07/23 14:28:40
     */
    List<RelaxClothViewDto> queryList(RelaxClothQueryDto queryRelaxClothDto);

    /**
     * 扫描码查询
     *
     * @param queryRelaxClothDto 查询松弛布dto
     * @return {@link ShippingOrderDetailsViewDto }
     * @author lifuhao
     * @date 2024/07/23 15:58:21
     */
    ShippingOrderDetailsViewDto scanCodeQuery(RelaxClothQueryDto queryRelaxClothDto);

    PageInfo<RelaxClothDetailViewDto> scanRelaxCloth(RelaxClothQueryDto queryRelaxClothDto);

    Boolean update(RelaxClothModifyDto modifyDto);
}
