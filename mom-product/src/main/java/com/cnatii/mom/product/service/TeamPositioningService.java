package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingLineDateViewDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.github.pagehelper.PageInfo;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 班组定位 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface TeamPositioningService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 14:30:01
     */
    Boolean add(TeamPositioningAddDto addDto);

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 15:40:12
     */
    Boolean update(TeamPositioningModifyDto modifyDto);


    /**
     * 查询 分页
     *
     * @param queryTeamPositioningDto 查询 分页dto
     * @return {@link PageInfo }<{@link TeamPositioningViewDto }>
     * @author lifuhao
     * @date 2024/05/24 19:18:54
     */
    PageInfo<TeamPositioningViewDto> queryTeamPositioningPage(TeamPositioningQueryDto queryTeamPositioningDto);


    /**
     * 查询班组排版设置日期
     * @param queryTeamPositioningDto
     * @return
     */
    List<SchedulingLineDateViewDto> querySchedulingList(TeamPositioningQueryDto queryTeamPositioningDto);

    /**
     * 保存班组排产日期设置表
     * @param modifyDtoList
     * @return
     */
    Boolean saveSchedulingList(List<TeamPositioningModifyDto> modifyDtoList);

    /**
     *
     * @param productionCapacity
     * @param dataStyleClassifyIdSet
     * @param quarterDictionaryDetailCodeSet
     * @return
     */
    List<TeamPositioning> queryOptionList(
            @NotNull(message = "生产产能不能为空") BigDecimal productionCapacity,
            @Size(min = 1, message = "款式品类主键集合不能为空") @NotNull(message = "款式品类主键集合不能为空") Set<String> dataStyleClassifyIdSet,
            @Size(min = 1, message = "季度代码集合不能为空") @NotNull(message = "季度代码集合不能为空") Set<String> quarterDictionaryDetailCodeSet);
}
