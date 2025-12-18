package com.cnatii.mom.account.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.account.biz.DeptBiz;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.mapper.DeptMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.service.DeptService;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.account.vo.query.DeptQueryVo;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptSimpleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 部门表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping( GlobalConstants.PUB_APP_ROUTE +"/dept")
@Tag(name = "APP-部门接口")
public class OutDeptController {
    @Resource
    private DeptService deptService;
    @Resource
    private DeptBiz biz;
    /**
     * 查询部门表列表（不分页）
     *
     * @param queryAccountDeptVo 查询部门表vo
     * @return 部门表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询部门表列表")
    public RestResult<List<AccountDeptSimpleViewDto>> queryList(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {
        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        //3、查询处理
        List<Dept> viewDtoList = biz.queryList(queryAccountDeptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AccountDeptSimpleViewDto> getVoList = DeptMapper.INSTANCE.entityList2SimpleList(viewDtoList);
        return RestResult.success(getVoList);
    }
    /**
     * 查询部门表列表（不分页）
     *
     * @param queryAccountDeptVo 查询部门表vo
     * @return 部门表列表
     */
    @PostMapping("/querySecondList")
    @Operation(summary = "根据条件查询二级部门表列表")
    public RestResult<List<DeptGetVo>> querySecondList(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {
        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        //3、查询处理
        List<Dept> viewDtoList = deptService.querySecondList(queryAccountDeptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeptGetVo> getVoList = DeptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询生产部树状数据
     * @param queryAccountDeptVo
     * @return
     */
    @PostMapping("/produce/queryDeptTree")
    @Operation(summary = "查询生产部树状数据")
    public RestResult<List<AccountDeptViewDto>> queryDeptTree(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);

        //按照部门查询树状结构
        if (StrUtil.isBlank(queryAccountDeptDto.getDeptCode())){

//            queryAccountDeptDto.setName("生产部");
            //生产部是固定的编码,没有维护枚举暂时先直接写死
            //name:生产部   deptCode:TA
            queryAccountDeptDto.setEqDeptCode("TA");
        }
        //查询单个部门的树状结构
        return RestResult.success(deptService.queryOneDeptTree(queryAccountDeptDto));
    }


    /**
     * 双周计划专用  用于获取特定班组数据
     *
     * @param queryAccountDeptVo 查询账户部门
     * @return {@link RestResult }<{@link List }<{@link DeptGetVo }>>
     * @author lifuhao
     * @date 2025/02/17 20:01:28
     */
    @PostMapping("/queryListByLineId")
    @Operation(summary = "根据条件查询部门表列表")
    public RestResult<List<DeptGetVo>> queryListByLineId(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        return RestResult.success(deptService.queryListByLineId(queryAccountDeptDto));
    }

}
