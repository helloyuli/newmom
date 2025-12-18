package com.cnatii.mom.hanger.remote;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.utils.ListBeanUtil;
import com.cnatii.mom.common.hanger.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.hanger.biz.ReceiveLogBiz;
import com.cnatii.mom.hanger.dao.ReceiveLogDao;
import com.cnatii.mom.hanger.entity.ReceiveLog;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 领裁记录
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/receiveLog")
public class ReceiveLogRemote {

    @Resource
    private ReceiveLogBiz biz;
    @Resource
    private ReceiveLogDao dao;

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getList")
    List<ReceiveLogViewDto> getList(@RequestBody ReceiveLogQueryDto queryDto) {
        List<ReceiveLog> list = biz.list(new LambdaQueryWrapper<ReceiveLog>()
                .eq(ReceiveLog::getTenantId, queryDto.getTenantId())
                .gt(ReceiveLog::getCreateTime, queryDto.getStartCreateTime())
                .le(ReceiveLog::getCreateTime, queryDto.getEndCreateTime()));
        return ListBeanUtil.copyListProperties(list, ReceiveLogViewDto::new);
    }

    /**
     * 查询领裁数量
     *
     * @param lineId    产线ID
     * @param articleNo 货号
     * @return 领裁数量
     */
    @GetMapping("/querySum")
    Integer querySum(@RequestParam("lineId") String lineId, @RequestParam("articleNo") String articleNo) {
        return dao.querySum(lineId, articleNo);
    }
}
