package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
public interface BrandStandardRatioService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/04/03 19:00:54
     */
    Boolean add(BrandStandardRatioAddDto addDto);

    /**
     * 同安-添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author csy
     * @date 2025/04/03 19:00:54
     */
    Boolean taAdd(BrandStandardRatioAddDto addDto);

    /**
     * 根据ID查询信息
     *
     * @param id
     * @return
     */
    BrandStandardRatioViewDto queryById(String id);

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author csy
     * @date 2025/04/03 19:00:54
     */
    Boolean update(BrandStandardRatioModifyDto modifyDto);

    /**
     * 查询列表
     *
     * @param queryBrandStandardRatioDto 查询VO
     * @return {@link Boolean }
     * @author csy
     * @date 2025/04/03 19:00:54
     */
    List<BrandStandardRatioViewDto> queryList(BrandStandardRatioQueryDto queryBrandStandardRatioDto);
}
