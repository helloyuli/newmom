package com.cnatii.mom.hanger.service.impl;

import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowLogViewDto;
import com.cnatii.mom.hanger.biz.RankProcessFlowLogBiz;
import com.cnatii.mom.hanger.entity.RankProcessFlowLog;
import com.cnatii.mom.hanger.mapper.RankProcessFlowLogMapper;
import com.cnatii.mom.hanger.service.RankProcessFlowLogService;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 款式工序流日志表 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Service
public class RankProcessFlowLogServiceImpl implements RankProcessFlowLogService {
}
