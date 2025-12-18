package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.DevelopCalendarAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopCalendarModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopCalendarViewDto;
import com.cnatii.mom.pdm.vo.input.DevelopCalendarPostVo;
import com.cnatii.mom.pdm.vo.output.DevelopCalendarSettingGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopCalendarQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 开发日历 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface DevelopCalendarService {

    /**
     * 按照条件-查询班组下面的日历-查询整个月
     * @param queryVo
     * @return
     */
    List<DevelopCalendarSettingGetVo> queryDeptCalendarMonth(DevelopCalendarQueryVo queryVo);

    /**
     * 按照条件-查询班组下面的日历-查询单个月
     * @param postVo
     * @return
     */
    boolean saveCalendarSettingDept(DevelopCalendarPostVo postVo);
}
