package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.core.utils.ListBeanUtil;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.product.biz.ReportGroupBiz;
import com.cnatii.mom.product.entity.ReportGroup;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.service.ReportGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/productReportGroup")
public class ReportGroupRemote {

    private final ReportGroupService reportGroupService;
    private final ReportGroupBiz biz;

    /**
     * 统计报工记录数据
     *
     * @param date
     * @return
     */
    @GetMapping(value = "/recordGroup")
    public Boolean recordGroup(@RequestParam("date") String date) {
        boolean flag = reportGroupService.recordGroup(date);
        flag = reportGroupService.recordGroupCrop(date);
        return flag;
    }

    /**
     * 获取统计报工记录数据
     *
     * @param queryReportGroupDto
     * @return
     */
    @PostMapping("/queryList")
    public List<ReportGroupViewDto> queryList(@RequestBody ReportGroupQueryDto queryReportGroupDto) {
        return ReportGroupMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryReportGroupDto));

    }

    /**
     * @param list
     * @return
     */
    @PostMapping("/batchUpdate")
    public Boolean batchUpdate(@RequestBody List<ReportGroupViewDto> list) {
        var entityList = ListBeanUtil.copyListProperties(list, ReportGroup::new);
        return biz.updateBatchById(entityList);
    }
}
