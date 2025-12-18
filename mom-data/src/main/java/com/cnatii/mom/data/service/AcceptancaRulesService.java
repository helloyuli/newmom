package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 仓储允收规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
public interface AcceptancaRulesService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/05 16:58:59
     */
    Boolean add(AcceptancaRulesAddDto addDto);

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/05 17:17:21
     */
    Boolean update(AcceptancaRulesModifyDto modifyDto);

    /**
     * 查询 分页
     *
     * @param queryAcceptancaRulesDto 查询允收规则dto
     * @return {@link PageInfo }<{@link AcceptancaRulesViewDto }>
     * @author lifuhao
     * @date 2024/07/05 17:27:58
     */
    PageInfo<AcceptancaRulesViewDto> queryAcceptancaRulesPage(AcceptancaRulesQueryDto queryAcceptancaRulesDto);

    /**
     * 复制规则
     *
     * @param addDto 添加dto
     * @return boolean
     * @author lifuhao
     * @date 2024/07/05 18:30:35
     */
    boolean copyRules(AcceptancaRulesAddDto addDto);
}
