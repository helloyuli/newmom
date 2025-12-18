package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 转款时间规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface TransferTimeRuleService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:11:50
     */
    Boolean add(TransferTimeRuleAddDto addDto);

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:19:27
     */
    Boolean update(TransferTimeRuleModifyDto modifyDto);

    /**
     * 查询时间规则页面 分页
     *
     * @param queryTransferTimeRuleDto 查询传输时间规则dto
     * @return {@link PageInfo }<{@link TransferTimeRuleViewDto }>
     * @author lifuhao
     * @date 2024/05/26 11:19:59
     */
    PageInfo<TransferTimeRuleViewDto> queryTransferTimeRulePage(TransferTimeRuleQueryDto queryTransferTimeRuleDto);
}
