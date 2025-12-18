package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.common.product.dto.modify.TableUpdateColumnLogModifyDto;
import com.cnatii.mom.common.product.dto.query.TableUpdateColumnLogQueryDto;
import com.cnatii.mom.common.product.dto.view.TableUpdateColumnLogViewDto;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 表字段更新记录 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
public interface TableUpdateColumnLogService {

    List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(TableUpdateColumnLogQueryDto logQueryDto);

}
