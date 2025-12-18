package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.SimpleMenuBiz;
import com.cnatii.mom.account.entity.SimpleMenu;
import com.cnatii.mom.account.mapper.SimpleMenuMapper;
import com.cnatii.mom.account.service.SimpleMenuService;
import com.cnatii.mom.account.vo.input.SimpleMenuPostVo;
import com.cnatii.mom.account.vo.input.SimpleMenuPutVo;
import com.cnatii.mom.account.vo.output.SimpleMenuGetVo;
import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;
import com.cnatii.mom.common.account.dto.query.SimpleMenuQueryDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 快捷菜单表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/simple-menu")
@Tag(name = "快捷菜单表")
public class SimpleMenuController {

    @Resource
    private SimpleMenuBiz biz;

    @Resource
    private SimpleMenuService service;

    /**
     * 生成快捷菜单表
     *
     * @param postSimpleMenuVo 生成快捷菜单表vo
     * @return 新增结果
     */
    @PostMapping("/batchAdd")
    @Operation(summary = "新增快捷菜单表")
    public RestResult<String> batchAdd(@RequestBody @Valid SimpleMenuPostVo postSimpleMenuVo) {
        // 1、新增处理
        SimpleMenuAddDto addDto = SimpleMenuMapper.INSTANCE.postVo2Dto(postSimpleMenuVo);
        service.batchAdd(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 删除快捷菜单表
     *
     * @param putVo 请求对象
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除快捷菜单表")
    public RestResult<String> delete(@RequestBody SimpleMenuPutVo putVo) {

        Boolean deleteFlg = biz.delete(putVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询快捷菜单表列表（不分页）
     * @return 快捷菜单表列表
     */
    @PostMapping("/queryMySimpleMenuList")
    @Operation(summary = "根据条件查询快捷菜单表列表")
    public RestResult<List<SimpleMenuGetVo>> queryMySimpleMenuList() {

        //1、信息转换处理
        SimpleMenuQueryDto querySimpleMenuDto = new SimpleMenuQueryDto();
        querySimpleMenuDto.setUserId(LoginHelper.getUserId());
        //2、查询处理
        List<SimpleMenu> viewDtoList = biz.queryList(querySimpleMenuDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SimpleMenuGetVo> getVoList = SimpleMenuMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

}
