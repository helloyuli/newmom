package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.SysClientBiz;
import com.cnatii.mom.account.entity.SysClient;
import com.cnatii.mom.account.mapper.SysClientMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.vo.input.SysClientPostVo;
import com.cnatii.mom.account.vo.input.SysClientPutVo;
import com.cnatii.mom.account.vo.output.SysClientGetVo;
import com.cnatii.mom.account.vo.query.SysClientQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountSysClientAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountSysClientModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统授权表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sys-client")
@Tag(name = "系统授权表")
public class SysClientController {

    private final SysClientBiz biz;

    @Autowired(required = false)
    public SysClientController(SysClientBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成系统授权表
     *
     * @param postSysClientVo 生成系统授权表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增系统授权表")
    public RestResult<String> add(@RequestBody @Valid SysClientPostVo postSysClientVo) {
        log.info("SysClientController#add,请求参数信息为postSysClientVo:{}", JsonUtils.toJsonString(postSysClientVo));

        // 1、新增处理
        AccountSysClientAddDto addDto = SysClientMapper.INSTANCE.postVo2Dto(postSysClientVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新系统授权表
     *
     * @param putSysClientVo 更新系统授权表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary  = "更新系统授权表")
    public RestResult<String> update(@RequestBody @Valid SysClientPutVo putSysClientVo) {
        log.info("SysClientController#update,请求参数信息为putSysClientVo:{}", JsonUtils.toJsonString(putSysClientVo));

        // 1、更新处理
        AccountSysClientModifyDto modifyDto = SysClientMapper.INSTANCE.putVo2Dto(putSysClientVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除系统授权表
     *
     * @param id 系统授权表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary  = "删除系统授权表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SysClientController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询系统授权表列表
     *
     * @param querySysClientVo 查询系统授权表vo
     * @return 系统授权表列表
     */
    @PostMapping("/page")
    @Operation(summary  = "根据条件分页查询系统授权表列表")
    public RestResult<List<SysClientGetVo>> queryPage(@RequestBody @Valid SysClientQueryVo querySysClientVo) {
        log.info("SysClientController#queryPage,请求参数信息为querySysClientVo:{}", JsonUtils.toJsonString(querySysClientVo));

        //1、信息转换处理
        AccountSysClientQueryDto querySysClientDto = SysClientMapper.INSTANCE.queryVo2Dto(querySysClientVo);

        //2、校验租户

        //3、查询处理
        PageInfo<AccountSysClientViewDto> pageInfo = biz.querySysClientPage(querySysClientDto);

        List<SysClientGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SysClientMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询系统授权表列表（不分页）
     *
     * @param querySysClientVo 查询系统授权表vo
     * @return 系统授权表列表
     */
    @PostMapping("/queryList")
    @Operation(summary  = "根据条件查询系统授权表列表")
    public RestResult<List<SysClientGetVo>> queryList(@RequestBody @Valid SysClientQueryVo querySysClientVo) {
        log.info("SysClientController#queryList,请求参数信息为querySysClientVo:{}", JsonUtils.toJsonString(querySysClientVo));

        //1、信息转换处理
        AccountSysClientQueryDto querySysClientDto = SysClientMapper.INSTANCE.queryVo2Dto(querySysClientVo);

        //2、校验租户

        //3、查询处理
        List<SysClient> viewDtoList = biz.queryList(querySysClientDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SysClientGetVo> getVoList = SysClientMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询系统授权表详情
     *
     * @param id 系统授权表ID
     * @return 系统授权表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据系统授权表ID查询系统授权表详情")
    public RestResult<SysClientGetVo> queryById(@PathVariable String id) {
        log.info("SysClientController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SysClient viewSysClientDto = biz.queryById(id);
        if (viewSysClientDto == null) {
            return RestResult.success(null);
        }

        SysClientGetVo getSysClientVo = SysClientMapper.INSTANCE.entity2Vo(viewSysClientDto);
        return RestResult.success(getSysClientVo);
    }

}
