package com.cnatii.mom.report.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.utils.ListBeanUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 领裁记录
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/hangerReceiveSummary")
public class HangerReceiveSummaryRemote {

    @Resource
    private HangerReceiveSummaryService service;
    @Resource
    private HangerReceiveSummaryBiz biz;

    /**
     * @param list
     * @return
     */
    @PostMapping("/addOrUpdate")
    void addOrUpdate(@RequestBody List<HangerReceiveSummaryViewDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        var entityList = ListBeanUtil.copyListProperties(list, HangerReceiveSummary::new);
        List<HangerReceiveSummary> addList = new ArrayList<>();
        List<HangerReceiveSummary> updateList = new ArrayList<>();
        for (HangerReceiveSummary data : entityList) {
            HangerReceiveSummary one = biz.getOne(new LambdaQueryWrapper<HangerReceiveSummary>()
                    .eq(HangerReceiveSummary::getLineId, data.getLineId())
                    .eq(HangerReceiveSummary::getArticleNo, data.getArticleNo()));
            if (one != null) {
                data.setId(one.getId());
                updateList.add(data);
            } else {
                addList.add(data);
            }
            service.fillData(data);
        }
        if (CollUtil.isNotEmpty(addList)) {
            VOUtil.fillCreateListSpecial(addList);
            biz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            VOUtil.fillUpdateListSpecial(addList);
            biz.updateBatchById(updateList);
        }
    }

    /**
     * 根据条件查询领裁汇总
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<HangerReceiveSummaryViewDto> queryList(@RequestBody HangerReceiveSummaryQueryDto queryDto) {
        return biz.queryList(queryDto);
    }
}
