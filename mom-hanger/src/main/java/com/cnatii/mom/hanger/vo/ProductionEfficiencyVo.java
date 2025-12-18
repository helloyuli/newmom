package com.cnatii.mom.hanger.vo;

import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.hanger.entity.KanbanMaintain;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * @program: mom_git
 * @description: 生产效率
 * @author: sxm
 * @create: 2024-08-09 09:58
 **/
@Data
public class ProductionEfficiencyVo {
    /**
     * 日期+班组
     *
     * @Description: 出勤人数 按产线分组1
     * @Author: sxm
     * @Date: 2024/8/9 9:59
     */
    Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap;

    /**
     * @Description: 目标、SAH 按产线分组
     * @Author: sxm
     * @Date: 2024/8/9 9:59
     */
    Map<String, List<KanbanMaintainDetail>> maintainDetailByLineMap;

    /**
     * @Description: 目标 按日分组
     * @Author: sxm
     * @Date: 2024/8/9 9:59
     */
    Map<LocalDate, List<KanbanMaintainDetail>> maintainDetailByDayMap;

    /**
     * 产线 ——> 日期1
     *
     * @Description: 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
     * @Author: sxm
     * @Date: 2024/8/9 9:59
     */
    Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap;
    /**
     * 日期+班组-> modelId1
     *
     * @Description: SAH 按产线与款分组
     * @Author: sxm
     * @Date: 2024/8/9 13:32
     */
    Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap;
}
