package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前任务 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
public interface PreJobService {


    /**
     * 分页查询产前任务
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link PreJobViewDto }>
     */
    PageInfo<PreJobViewDto> queryPage(PreJobQueryDto queryDto);


    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link PreJobViewDto }
     */
    PreJobViewDto queryById(String id);

    /**
     * 分页查询产前任务列表 (同安)
     * @param queryPreJobDto
     * @return
     */
    PageInfo<PreJobViewDto> taQueryPage(PreJobQueryDto queryPreJobDto);

    /**
     * 产前任务确认(同安)
     * @param preJobModifyDto 产前任务确认提交dto
     * @return
     */
    Boolean taPreTaskConfirmation(PreJobModifyDto preJobModifyDto);

    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     * @param preJobQueryDto
     * @return
     */
    PageInfo<PreJobViewDto> taAddInspectPage(PreJobQueryDto preJobQueryDto);

    /**
     * 更新产前任务(同安)
     * @param modifyDto
     * @return
     */
    Boolean taUpdate(PreJobModifyDto modifyDto);

    /**
     * 按照尺码分类-编辑产前尺码数据(同安)
     * @param param
     * @return
     */
    Boolean updatePrePlanSize(String param);

    /**
     * 查询字段更改记录
     * @param preJobQueryDto
     * @return
     */
    List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(PreJobQueryDto preJobQueryDto);
}
