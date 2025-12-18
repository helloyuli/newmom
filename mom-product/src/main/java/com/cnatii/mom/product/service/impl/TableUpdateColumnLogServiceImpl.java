package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.TableUpdateColumnLogQueryDto;
import com.cnatii.mom.product.biz.TableUpdateColumnLogBiz;
import com.cnatii.mom.product.entity.TableUpdateColumnLog;
import com.cnatii.mom.product.mapper.TableUpdateColumnLogMapper;
import com.cnatii.mom.product.service.TableUpdateColumnLogService;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 表字段更新记录 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
@Service
public class TableUpdateColumnLogServiceImpl implements TableUpdateColumnLogService {

    @Resource
    private TableUpdateColumnLogBiz tableUpdateColumnLogBiz;


    @Override
    public List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(TableUpdateColumnLogQueryDto logQueryDto) {

        List<TableUpdateColumnLog> tableUpdateColumnLogs = tableUpdateColumnLogBiz.queryList(logQueryDto);
        if (CollUtil.isEmpty(tableUpdateColumnLogs)){
            return Collections.emptyList();
        }

        return TableUpdateColumnLogMapper.INSTANCE.entityList2VoList(tableUpdateColumnLogs);

    }
}
