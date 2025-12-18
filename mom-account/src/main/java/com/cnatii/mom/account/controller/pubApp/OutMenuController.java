package com.cnatii.mom.account.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.service.MenuService;
import com.cnatii.mom.account.vo.output.MenuGetVo;
import com.cnatii.mom.account.vo.query.MenuQueryVo;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 菜单表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/menu")
@Tag(name = "APP-菜单表")
public class OutMenuController {

    private final MenuService service;

    @Autowired(required = false)
    public OutMenuController(MenuService service) {
        this.service = service;
    }

    /**
     * 根据token查询菜单树
     *
     * @param clientId 客户端id
     * @return {@link RestResult}<{@link List}<{@link MenuGetVo}>>
     */
    @PostMapping("/queryMenuTree")
    @Operation(summary = "根据token查询菜单树(PC和移动端通用)")
    public RestResult<List<MenuGetVo>> queryMenuTree(@RequestHeader("clientId") String clientId) {
        return this.queryList(MenuQueryVo.builder().accountId(LoginHelper.getUserId()).clientId(clientId).build());
    }

    /**
     * 根据客户端主键查询菜单树
     *
     * @param clientId 客户端id
     * @return {@link RestResult}<{@link List}<{@link MenuGetVo}>>
     */
    @PostMapping("/queryMenuTreeByClientId")
    @Operation(summary = "查询菜单树(PC和移动端通用)无token")
    public RestResult<List<MenuGetVo>> queryMenuTreeByClientId(@RequestHeader("clientId") String clientId) {
        return this.queryList(MenuQueryVo.builder().clientId(clientId).build());
    }

    private RestResult<List<MenuGetVo>> queryList(MenuQueryVo queryAccountMenuVo) {
        //1、信息转换处理
        AccountMenuQueryDto queryAccountMenuDto = MenuMapper.INSTANCE.queryVo2Dto(queryAccountMenuVo);

        //3、查询处理
        List<AccountMenuViewDto> viewDtoList = service.queryMenuList(queryAccountMenuDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MenuGetVo> getVoList = MenuMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }
}
