package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.biz.UserLoginDailyBiz;
import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserLoginDailyViewDto;
import com.cnatii.mom.system.entity.UserLoginDaily;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.UserLoginDailyMapper;
import com.cnatii.mom.system.service.UserLoginDailyService;
import com.cnatii.mom.system.vo.input.UserLoginDailyPutVo;
import com.cnatii.mom.system.vo.output.UserLoginDailyGetVo;
import com.cnatii.mom.system.vo.output.UserLoginSummaryGetVo;
import com.cnatii.mom.system.vo.query.UserLoginDailyQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/userLoginDaily")
@Tag(name = "员工登陆报表")
public class UserLoginDailyController {

    private final UserLoginDailyBiz biz;
    @Resource
    private UserLoginDailyService service;

    @Autowired(required = false)
    public UserLoginDailyController(UserLoginDailyBiz biz) {
        this.biz = biz;
    }

    /**
     * 修改登录天数
     *
     * @param vo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "修改登录天数")
    public RestResult<String> update(@RequestBody @Valid UserLoginDailyPutVo vo) {
        UserLoginDaily userLoginDaily = biz.queryById(vo.getId());
        if (userLoginDaily == null) {
            return RestResult.fail("未查询到该记录");
        } else {
            userLoginDaily.setUsageDays(vo.getUsageDays());
            biz.updateById(userLoginDaily);
        }
        return RestResult.success("更新成功");
    }


    /**
     * 分页查询列表
     *
     * @param queryUserLoginDailyVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<UserLoginDailyGetVo>> queryPage(@RequestBody @Valid UserLoginDailyQueryVo queryUserLoginDailyVo) {

        //1、信息转换处理
        UserLoginDailyQueryDto queryUserLoginDailyDto = UserLoginDailyMapper.INSTANCE.queryVo2Dto(queryUserLoginDailyVo);

        //2、查询处理
        PageInfo<UserLoginDailyViewDto> pageInfo = biz.queryUserLoginDailyPage(queryUserLoginDailyDto);

        List<UserLoginDailyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UserLoginDailyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询部门汇总
     *
     * @param queryUserLoginDailyVo 查询vo
     * @return 列表
     */
    @PostMapping("/querySummary")
    @Operation(summary = "查询部门汇总")
    public RestResult<List<UserLoginSummaryGetVo>> querySummary(@RequestBody @Valid UserLoginDailyQueryVo queryUserLoginDailyVo) {
        //1、信息转换处理
        UserLoginDailyQueryDto queryUserLoginDailyDto = UserLoginDailyMapper.INSTANCE.queryVo2Dto(queryUserLoginDailyVo);
        List<UserLoginSummaryGetVo> userLoginSummaryGetVos = service.querySummary(queryUserLoginDailyDto);
        return RestResult.success(userLoginSummaryGetVos);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "excel导入")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出明细报表
     *
     * @param param 查询vo
     * @return 列表
     */
    @PostMapping("/export")
    @Operation(summary = "导出明细数据")
    public void export(@RequestBody @Valid UserLoginDailyQueryVo param, HttpServletResponse response) {
        UserLoginDailyQueryDto queryUserLoginDailyDto = UserLoginDailyMapper.INSTANCE.queryVo2Dto(param);
        service.exportData(queryUserLoginDailyDto, response);
    }

    /**
     * 导出明细报表
     *
     * @param param 查询vo
     * @return 列表
     */
    @PostMapping("/exportSummary")
    @Operation(summary = "导出汇总数据")
    public void exportSummary(@RequestBody @Valid UserLoginDailyQueryVo param, HttpServletResponse response) {
        UserLoginDailyQueryDto queryUserLoginDailyDto = UserLoginDailyMapper.INSTANCE.queryVo2Dto(param);
        service.exportSummaryData(queryUserLoginDailyDto, response);
    }

}
