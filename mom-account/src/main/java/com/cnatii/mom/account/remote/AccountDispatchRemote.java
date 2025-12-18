package com.cnatii.mom.account.remote;

import com.cnatii.mom.account.service.AbstractProcessorService;
import com.cnatii.mom.common.core.utils.SpringContextUtil;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 账户模块调度器
 *
 * @author WangY
 * @date 2023/09/11
 */
@RestController
@RequestMapping("/remote/account/dispatch")
@Slf4j
public class AccountDispatchRemote {

    /**
     * 列表数据的调度器
     *
     * @param queryDto 查询dto
     * @return {@link ViewCommonListDto}
     */
    @PostMapping("/list")
    public ViewCommonListDto doListDispatch(@RequestBody QueryCommonTableDto queryDto) {
        AbstractProcessorService processorService = this.initClass(queryDto.getTransCode());
        if (processorService != null) {
            return processorService.doListProcess(queryDto);
        }
        return null;
    }

    /**
     * 初始化代理类
     *
     * @param transCode 反式代码
     * @return {@link AbstractProcessorService}
     */
    private AbstractProcessorService initClass(String transCode) {
        String className = "com.cnatii.mom.account.view.Account" + transCode + "View";
        AbstractProcessorService processorService = null;
        try {
            processorService = (AbstractProcessorService) SpringContextUtil.getBean(Class.forName(className));
        } catch (ClassNotFoundException e) {
            log.error("", e);
        }
        return processorService;
    }

}
