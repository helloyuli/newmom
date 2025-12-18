package com.cnatii.mom.third.controller.api;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.third.service.GmomService;
import com.cnatii.mom.third.service.impl.CommonLogic;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 同步用户
 *
 * @author WangY
 * @date 2025/01/10
 */
@RestController
@RequestMapping(GlobalConstants.INNER_API_ROUTE + "/syncGmom")
public class SyncGmomController {

    @Resource
    private GmomService service;

    @Resource
    private CommonLogic commonLogic;

    @PostMapping("/syncMenuInfo")
    public RestResult<MenuSyncGetViewDto> getSyncUserInfo(HttpServletRequest request, @RequestBody MenuSyncPostDto param) {
        if (commonLogic.checkSign(request)) {
            return RestResult.fail("验签错误");
        }
        return RestResult.success(service.syncMenu(param));
    }


}
