package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.third.es.biz.TaHangerWorkDetailEsBiz;
import com.cnatii.mom.third.es.entity.TaHangerWorkDetailEs;
import com.cnatii.mom.third.es.mapper.TaHangerWorkDetailEsMapper;
import com.cnatii.mom.third.service.TaHangerBusinessService;
import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 同安吊挂产量明细ES服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-11
 */
@Service
@Slf4j
public class TaHangerBusinessServiceImpl implements TaHangerBusinessService {

    @Resource
    private EsIndexConfig esIndexConfig;
    @Resource
    private TaHangerWorkDetailEsBiz taHangerWorkDetailEsBiz;

    /**
     * 批量保存产量明细数据到ES
     *
     * @param workDetailVoList 产量明细数据列表
     * @param tenantId         租户ID
     * @return 是否成功
     */
    @Override
    public Boolean batchSaveToEs(List<WorkDetailVo> workDetailVoList, String tenantId) {
        if (CollUtil.isEmpty(workDetailVoList)) {
            return Boolean.TRUE;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        try {
            // 按日期分组，不同日期的数据写入不同的索引（按月分片）
            // 解析日期，用于确定索引
            Map<String, List<WorkDetailVo>> dateGroupMap = workDetailVoList.stream()
                    .collect(Collectors.groupingBy(WorkDetailVo::getDDate));

            // 按月份分组批量写入
            for (Map.Entry<String, List<WorkDetailVo>> entry : dateGroupMap.entrySet()) {
                // 获取索引名称（按月分片）
                LocalDate indexDate = LocalDate.parse(entry.getKey(), formatter);
                String indexName = esIndexConfig.getTaHangerWorkDetailIndex(indexDate);
                List<TaHangerWorkDetailEs> dataList = TaHangerWorkDetailEsMapper.INSTANCE.voList2EntityList(entry.getValue());
                //这边进行数据处理
                for (TaHangerWorkDetailEs taHangerWorkDetailEs : dataList) {
                    // 设置ES中的唯一ID
                    taHangerWorkDetailEs.setId(taHangerWorkDetailEs.getNid().toString());
                    taHangerWorkDetailEs.setTenantId(tenantId);
                    if (taHangerWorkDetailEs.getInsOrder() == null) {
                        taHangerWorkDetailEs.setInsOrder(1);
                    }

                    LocalDateTime endTime = LocalDateTimeUtil.convertDateTime2C(taHangerWorkDetailEs.getEndTime());
                    if (endTime != null) {
                        taHangerWorkDetailEs.setDayTime(endTime.getHour());
                    }
                }
                // 批量写入ES
                taHangerWorkDetailEsBiz.insertBatch(dataList, indexName);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            log.error("批量保存产量明细数据到ES异常", e);
            return Boolean.FALSE;
        }
    }

}

