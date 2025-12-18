package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.service.SingleFlowService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片上架单件流表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Service
public class SingleFlowServiceImpl implements SingleFlowService {
    @Resource
    private SingleFlowBiz singleFlowBiz;

    /**
     * 根据日期和产线统计挂片数量
     *
     * @param dateTime
     * @param lineId
     * @return
     */
    @Override
    public Integer sumSingleFlowByDateLine(LocalDateTime dateTime, String lineId) {
        HangerSingleFlowQueryDto queryDto = HangerSingleFlowQueryDto.builder()
                .singleFlowStatus(Boolean.TRUE)
                .lineId(lineId)
                .startUpdateTime(LocalDateTimeUtil.getDayStart(dateTime))
                .endUpdateTime(LocalDateTimeUtil.getDayEnd(dateTime))
                .build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(queryDto);

        if (CollUtil.isEmpty(singleFlowList)) {
            return 0;
        }

        return (int) singleFlowList.stream().count();
    }

    /**
     * 根据条件查询裁片上架单件流表 信息
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表 信息
     */
    @Override
    public SingleFlow queryByModel(HangerSingleFlowQueryDto querySingleFlowDto) {
        return singleFlowBiz.queryByModel(querySingleFlowDto);
    }
}
