package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.service.MenuService;
import com.cnatii.mom.account.service.MenuSyncService;
import com.cnatii.mom.account.vo.input.*;
import com.cnatii.mom.account.vo.output.MenuGetVo;
import com.cnatii.mom.account.vo.output.QueryMenuInfoVo;
import com.cnatii.mom.account.vo.query.MenuQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.MenuTypeEnum;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
@RequestMapping("/menu")
@Tag(name = "菜单表")
public class MenuController {

    private final MenuBiz biz;

    private final MenuService service;

    @Autowired(required = false)
    private MenuSyncService menuSyncService;

    @Autowired(required = false)
    public MenuController(MenuBiz biz, MenuService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成菜单表
     *
     * @param postAccountMenuVo 生成菜单表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增菜单表")
    public RestResult<String> add(@RequestBody @Valid MenuPostVo postAccountMenuVo) {

        // 1、新增处理
        AccountMenuAddDto addDto = MenuMapper.INSTANCE.postVo2Dto(postAccountMenuVo);

        Boolean addFlg = service.addMenu(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 批量新增菜单
     *
     * @param menuBatchPostVo 菜单批处理后vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "批量新增菜单(仅限同级菜单)")
    public RestResult<String> batchAdd(@RequestBody @Valid MenuBatchPostVo menuBatchPostVo) {
        // 1、新增处理
        AccountMenuAddDto addDto = MenuMapper.INSTANCE.batchPostVo2Dto(menuBatchPostVo);

        Boolean addFlag = service.batchAddMenu(addDto);
        return addFlag ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 修改菜单层级
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyStorey")
    @Operation(summary = "修改菜单层级(修改菜单父节点)")
    public RestResult<String> modifyStorey(@RequestBody @Valid MenuModifyStoreyPostVo postVo) {

        MenuMapper.INSTANCE.storeyVo2Dto(postVo);
        return RestResult.success("修改成功");
    }


    /**
     * 更新菜单表
     *
     * @param putAccountMenuVo 更新菜单表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新菜单表")
    public RestResult<String> update(@RequestBody @Valid MenuPutVo putAccountMenuVo) {

        // 1、更新处理
        AccountMenuModifyDto modifyDto = MenuMapper.INSTANCE.putVo2Dto(putAccountMenuVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除菜单表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除菜单表")
    public RestResult<String> delete(@RequestBody @Valid MenuPutVo requestVo) {
        Boolean deleteFlg = service.delete(requestVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询菜单表列表
     *
     * @param queryAccountMenuVo 查询菜单表vo
     * @return 菜单表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询菜单表列表")
    public RestResult<List<MenuGetVo>> queryPage(@RequestBody @Valid MenuQueryVo queryAccountMenuVo) {

        //1、信息转换处理
        AccountMenuQueryDto queryAccountMenuDto = MenuMapper.INSTANCE.queryVo2Dto(queryAccountMenuVo);

        //3、查询处理
        PageInfo<AccountMenuViewDto> pageInfo = biz.queryAccountMenuPage(queryAccountMenuDto);

        List<MenuGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MenuMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            for (MenuGetVo menuGetVo : getVoList) {
                if (StringUtils.isNotBlank(menuGetVo.getMenuType())) {
                    menuGetVo.setMenuTypeName(MenuTypeEnum.getNameByCode(Integer.parseInt(menuGetVo.getMenuType())));
                }
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询菜单表列表（不分页）
     *
     * @param queryAccountMenuVo 查询菜单表vo
     * @return 菜单表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询菜单表列表")
    public RestResult<List<MenuGetVo>> queryList(@RequestBody @Valid MenuQueryVo queryAccountMenuVo) {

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
     * 根据token获取菜单信息
     *
     * @param clientId 客户端id
     * @return {@link RestResult}<{@link List}<{@link MenuGetVo}>>
     */
    @PostMapping("/queryMenuInfo")
    @Operation(summary = "根据token获取菜单信息")
    public RestResult<QueryMenuInfoVo> queryMenuInfo(@RequestHeader("clientId") String clientId) {
        return RestResult.success(service.queryMenuInfo(clientId));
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

    /**
     * 查询菜单表详情
     *
     * @param id 菜单表ID
     * @return 菜单表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据菜单表ID查询菜单表详情")
    public RestResult<MenuGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Menu viewMenuDto = biz.queryById(id);
        if (viewMenuDto == null) {
            return RestResult.success(null);
        }

        MenuGetVo getAccountMenuVo = MenuMapper.INSTANCE.entity2Vo(viewMenuDto);
        return RestResult.success(getAccountMenuVo);
    }

    /**
     * 菜单树视图
     *
     * @return {@link RestResult}<{@link Object}>
     */
    @GetMapping("/tree/view")
    @Operation(summary = "菜单树展示页面渲染")
    public RestResult<List<MenuGetVo>> menuTreeView() {
        //3、查询处理
        List<AccountMenuViewDto> viewDtoList = service.queryMenuListTree();

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MenuGetVo> getVoList = MenuMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 通过json初始化菜单
     *
     * @param clientId 客户端id
     * @param param    参数
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/resolveStr")
    @Operation(summary = "初始化菜单")
    public RestResult<String> resolveStr(@RequestHeader("clientId") String clientId, @RequestBody String param) {
        service.resolveStr(clientId, param);
        return RestResult.success("初始化成功");
    }



    /**
     * 根据条件查询对应的目录信息
     *
     * @param menuQueryDto 查询条件
     * @return
     */
    @PostMapping("/queryMenuByModel")
    @Operation(summary = "根据条件查询对应的目录信息")
    public RestResult<AccountMenuViewDto> queryMenuByModel(@RequestBody AccountMenuQueryDto menuQueryDto) {
        // 根据条件查询对应的目录信息
        Menu menu = biz.queryByModel(menuQueryDto);

        // 返回转换实体
        return RestResult.success(MenuMapper.INSTANCE.entity2ViewDto(menu));
    }


    /**
     * 初始化按钮权限
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/initButton")
    @Operation(summary = "初始化按钮权限")
    public RestResult<String> initButton(@RequestBody MenuPutVo putVo) {
        AccountMenuModifyDto modifyDto = MenuMapper.INSTANCE.putVo2Dto(putVo);
        service.initButton(modifyDto);
        return RestResult.success("初始化成功");
    }

    /**
     * 准备同步数据并调用目标环境接口
     *
     */
    @PostMapping("/pushSyncData")
    @Operation(summary = "准备同步数据并调用目标环境接口")
    public RestResult<MenuSyncGetViewDto> pushSyncData(
            @RequestBody @Valid MenuPutVo putVo) {
        MenuSyncGetViewDto result = menuSyncService.pushSyncData(putVo.getId());
        return RestResult.success(result);
    }
}
