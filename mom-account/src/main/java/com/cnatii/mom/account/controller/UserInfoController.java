package com.cnatii.mom.account.controller;

import com.cnatii.mom.account.biz.UserInfoBiz;
import com.cnatii.mom.account.entity.UserInfo;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.UserInfoMapper;
import com.cnatii.mom.account.service.UserInfoService;
import com.cnatii.mom.account.vo.input.UserInfoPostVo;
import com.cnatii.mom.account.vo.input.UserInfoPutVo;
import com.cnatii.mom.account.vo.output.UserInfoCompleteVo;
import com.cnatii.mom.account.vo.output.UserInfoGetVo;
import com.cnatii.mom.account.vo.query.UserInfoQueryVo;
import com.cnatii.mom.common.account.dto.add.UserInfoAddDto;
import com.cnatii.mom.common.account.dto.modify.UserInfoModifyDto;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/user-info")
@Tag(name = "用户档案")
public class UserInfoController {
    @Resource
    private UserInfoBiz biz;
    @Resource
    private UserInfoService service;


    /**
     * 生成
     *
     * @param postUserInfoVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid UserInfoPostVo postUserInfoVo) {

        // 1、新增处理
        UserInfoAddDto addDto = UserInfoMapper.INSTANCE.postVo2Dto(postUserInfoVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putUserInfoVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid UserInfoPutVo putUserInfoVo) {

        // 1、更新处理
        UserInfoModifyDto modifyDto = UserInfoMapper.INSTANCE.putVo2Dto(putUserInfoVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 查询详情
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "查询详情")
    public RestResult<UserInfoCompleteVo> queryById(@PathVariable String id) {
        UserInfo data = biz.getById(id);
        return RestResult.success(UserInfoMapper.INSTANCE.entity2CompleteVo(data));
    }


    /**
     * 分页查询列表
     *
     * @param queryUserInfoVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<UserInfoGetVo>> queryPage(@RequestBody @Valid UserInfoQueryVo queryUserInfoVo) {

        //1、信息转换处理
        UserInfoQueryDto queryUserInfoDto = UserInfoMapper.INSTANCE.queryVo2Dto(queryUserInfoVo);

        //2、查询处理
        PageInfo<UserInfoViewDto> pageInfo = service.queryUserInfoPage(queryUserInfoDto);

        List<UserInfoGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UserInfoMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出
     *
     * @param param 查询吊挂产量上报表vo
     */
    @PostMapping("/export")
    @Operation(summary = "导出报工数据")
    public void export(@RequestBody @Valid UserInfoQueryVo param, HttpServletResponse response) {
        service.export(UserInfoMapper.INSTANCE.queryVo2Dto(param), response);
    }

}
