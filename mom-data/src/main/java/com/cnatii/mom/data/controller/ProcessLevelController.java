package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataProcessLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.ProcessLevelBiz;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProcessLevelMapper;
import com.cnatii.mom.data.service.ProcessLevelService;
import com.cnatii.mom.data.vo.input.ProcessLevelPostVo;
import com.cnatii.mom.data.vo.input.ProcessLevelPutVo;
import com.cnatii.mom.data.vo.output.ProcessLevelGetVo;
import com.cnatii.mom.data.vo.query.ProcessLevelQueryVo;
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
 * 工序等级 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/processLevel")
@Tag(name = "工序等级")
public class ProcessLevelController {

    private final ProcessLevelBiz biz;

    private final ProcessLevelService service;

    @Autowired(required = false)
    public ProcessLevelController(ProcessLevelBiz biz, ProcessLevelService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成工序等级
     *
     * @param postProcessLevelVo 生成工序等级vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工序等级")
    public RestResult<String> add(@RequestBody @Valid ProcessLevelPostVo postProcessLevelVo) {
        log.info("ProcessLevelController#add,请求参数信息为postProcessLevelVo:{}", JsonUtils.toJsonString(postProcessLevelVo));

        // 1、新增处理
        DataProcessLevelAddDto addDto = ProcessLevelMapper.INSTANCE.postVo2Dto(postProcessLevelVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("ProcessLevelController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新工序等级
     *
     * @param putProcessLevelVo 更新工序等级vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工序等级")
    public RestResult<String> update(@RequestBody @Valid ProcessLevelPutVo putProcessLevelVo) {
        log.info("ProcessLevelController#update,请求参数信息为putProcessLevelVo:{}", JsonUtils.toJsonString(putProcessLevelVo));

        // 1、更新处理
        DataProcessLevelModifyDto modifyDto = ProcessLevelMapper.INSTANCE.putVo2Dto(putProcessLevelVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("ProcessLevelController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工序等级
     *
     * @param id 工序等级Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工序等级")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ProcessLevelController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("ProcessLevelController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询工序等级列表
     *
     * @param queryProcessLevelVo 查询工序等级vo
     * @return 工序等级列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工序等级列表")
    public RestResult<List<ProcessLevelGetVo>> queryPage(@RequestBody @Valid ProcessLevelQueryVo queryProcessLevelVo) {
        log.info("ProcessLevelController#queryPage,请求参数信息为queryProcessLevelVo:{}", JsonUtils.toJsonString(queryProcessLevelVo));

        //1、信息转换处理
        DataProcessLevelQueryDto queryProcessLevelDto = ProcessLevelMapper.INSTANCE.queryVo2Dto(queryProcessLevelVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryProcessLevelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataProcessLevelViewDto> pageInfo = service.queryPage(queryProcessLevelDto);

        List<ProcessLevelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessLevelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询工序等级列表（不分页）
     *
     * @param queryProcessLevelVo 查询工序等级vo
     * @return 工序等级列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序等级列表")
    public RestResult<List<ProcessLevelGetVo>> queryList(@RequestBody @Valid ProcessLevelQueryVo queryProcessLevelVo) {
        log.info("ProcessLevelController#queryList,请求参数信息为queryProcessLevelVo:{}", JsonUtils.toJsonString(queryProcessLevelVo));

        //1、信息转换处理
        DataProcessLevelQueryDto queryProcessLevelDto = ProcessLevelMapper.INSTANCE.queryVo2Dto(queryProcessLevelVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryProcessLevelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataProcessLevelViewDto> viewDtoList = service.queryList(queryProcessLevelDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessLevelGetVo> getVoList = ProcessLevelMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工序等级详情
     *
     * @param id 工序等级ID
     * @return 工序等级信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工序等级ID查询工序等级详情")
    public RestResult<ProcessLevelGetVo> queryById(@PathVariable String id) {
        log.info("ProcessLevelController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProcessLevel viewProcessLevelDto = biz.queryById(id);
        if (viewProcessLevelDto == null) {
            return RestResult.success(null);
        }

        ProcessLevelGetVo getProcessLevelVo = ProcessLevelMapper.INSTANCE.entity2Vo(viewProcessLevelDto);
        return RestResult.success(getProcessLevelVo);
    }

}
