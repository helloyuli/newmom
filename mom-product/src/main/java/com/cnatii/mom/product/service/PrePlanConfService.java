package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.product.vo.output.PrePlanConfGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前计划-计划配置 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanConfService {

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/16 11:10:31
     */
    Boolean update(PrePlanConfModifyDto modifyDto);

    /**
     * 查询列表
     *
     * @param queryPrePlanConfDto 查询预计划conf-dto
     * @return {@link List }<{@link PrePlanConfViewDto }>
     * @author lifuhao
     * @date 2024/10/16 13:44:28
     */
    List<PrePlanConfViewDto> queryList(PrePlanConfQueryDto queryPrePlanConfDto);

    /**
     * 移动端 我的代办 产前任务
     *
     * @param queryPrePlanConfVo 查询计划conf-vo
     * @return {@link RestResult }<{@link List }<{@link PrePlanConfGetVo }>>
     * @author lifuhao
     * @date 2024/10/18 09:48:15
     */
    PageInfo<PrePlanConfViewDto> myPrePlanConfTask(PrePlanConfQueryVo queryPrePlanConfVo);

    /**
     * 移动端 我的代办 产前任务标题
     *
     * @param prePlanConfQueryVo 在中查询计划配置文件
     * @return {@link RestResult }<{@link Object }>
     * @author lifuhao
     * @date 2024/10/18 10:25:50
     */
    RestResult<Object> myPrePlanConfTaskCount(PrePlanConfQueryVo prePlanConfQueryVo);

    /**
     * 我预计划会议确认
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/18 14:06:15
     */
    Boolean myPrePlanConfConfirm(PrePlanConfModifyDto modifyDto);
}
