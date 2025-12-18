package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.cnatii.mom.account.biz.DeptBiz;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.mapper.DeptMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.service.DeptService;
import com.cnatii.mom.account.vo.input.DeptPostVo;
import com.cnatii.mom.account.vo.input.DeptPutVo;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.account.vo.output.GetCommonSimplePropertyVo;
import com.cnatii.mom.account.vo.query.DeptQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.DeptTypeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
@RequestMapping("/dept")
@Tag(name = "部门表")
public class DeptController {

    private final DeptBiz biz;

    @Resource
    private DeptService deptService;

    @Autowired(required = false)
    public DeptController(DeptBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成部门表
     *
     * @param postAccountDeptVo 生成部门表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增部门表")
    public RestResult<String> add(@RequestBody @Valid DeptPostVo postAccountDeptVo) {
        log.info("AccountDeptController#add,请求参数信息为postAccountDeptVo:{}", JsonUtils.toJsonString(postAccountDeptVo));

        // 1、新增处理
        AccountDeptAddDto addDto = DeptMapper.INSTANCE.postVo2Dto(postAccountDeptVo);
        Boolean addFlg = deptService.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新部门表
     *
     * @param putAccountDeptVo 更新部门表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新部门表")
    public RestResult<String> update(@RequestBody @Valid DeptPutVo putAccountDeptVo) {
        log.info("AccountDeptController#update,请求参数信息为putAccountDeptVo:{}", JsonUtils.toJsonString(putAccountDeptVo));

        // 1、更新处理
        AccountDeptModifyDto modifyDto = DeptMapper.INSTANCE.putVo2Dto(putAccountDeptVo);

        Boolean updateFlg = deptService.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除部门表
     *
     * @param id 部门表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除部门表")
    public RestResult<String> delete(@PathVariable String id) {
        return deptService.delete(id, LoginHelper.getUserId()) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询部门表列表
     *
     * @param queryAccountDeptVo 查询部门表vo
     * @return 部门表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询部门表列表")
    public RestResult<List<AccountDeptViewDto>> queryPage(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);

        //3、查询处理
        PageInfo<AccountDeptViewDto> pageInfo = deptService.queryPage(queryAccountDeptDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    /**
     * 分页查询部门表列表 查询指定部门的子部门列表
     *
     * @param queryAccountDeptVo 查询部门表vo
     * @return 部门表列表
     */
    @PostMapping("/specifyPage")
    @Operation(summary = "查询指定部门的子部门列表")
    public RestResult<List<AccountDeptViewDto>> specifyPage(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        if (CollUtil.isEmpty(queryAccountDeptDto.getWholeCodeList())){
            //如果没有传入部门编码，则默认查询车间部门
            List<String> wholeCodeList = new ArrayList<>();
            List<Dept> workShopList = biz.queryList(AccountDeptQueryDto.builder()
                    .deptType(DeptTypeEnum.WORKSHOP.getCode()).build());
            for (Dept dept : workShopList) {
                wholeCodeList.add(dept.getId());
            }
            queryAccountDeptDto.setWholeCodeList(wholeCodeList);
        }
        //3、查询处理
        List<AccountDeptViewDto> accountDeptViewDtoList = deptService.specifyPage(queryAccountDeptDto);

        return RestResult.success(accountDeptViewDtoList);
    }


    @PostMapping("/queryDeptTree")
    @Operation(summary = "查询部门树状数据数据")
    public RestResult<List<AccountDeptViewDto>> queryDeptTree(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);

        return RestResult.success(deptService.queryDeptTree(queryAccountDeptDto));
    }


    /**
     * 查询部门表列表（不分页）
     *
     * @param queryAccountDeptVo 查询部门表vo
     * @return 部门表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询部门表列表")
    public RestResult<List<DeptGetVo>> queryList(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);

        //2、校验租户

        //3、查询处理
        List<Dept> viewDtoList = biz.queryList(queryAccountDeptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeptGetVo> getVoList = DeptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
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


    /**
     * 查询部门表详情
     *
     * @param id 部门表ID
     * @return 部门表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据部门表ID查询部门表详情")
    public RestResult<DeptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Dept viewDeptDto = biz.queryById(id);
        if (viewDeptDto == null) {
            return RestResult.success(null);
        }

        DeptGetVo getAccountDeptVo = DeptMapper.INSTANCE.entity2Vo(viewDeptDto);
        return RestResult.success(getAccountDeptVo);
    }

    /**
     * 为下拉框提供数据接口
     *
     * @param queryAccountDepartmentVo
     * @return
     */
    @PostMapping("/common/select")
    @Operation(summary = "为 下拉框提供数据接口")
    public RestResult<List<GetCommonSimplePropertyVo>> commonSelect(@RequestBody @Valid DeptQueryVo queryAccountDepartmentVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDepartmentDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDepartmentVo);

        //3、查询处理
        List<AccountDeptViewDto> viewDtoList = deptService.queryList(queryAccountDepartmentDto);

        if (CollectionUtils.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<GetCommonSimplePropertyVo> getVoList = DeptMapper.INSTANCE.viewDtoList2CommonSelectVoList(viewDtoList);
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

        //2、校验租户

        //3、查询处理
        List<Dept> viewDtoList = deptService.querySecondList(queryAccountDeptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeptGetVo> getVoList = DeptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询部门表详情http远程访问
     *
     * @param id 部门表ID
     * @return 部门表信息
     */
    @GetMapping("/queryHttpById/{id}")
    public RestResult<AccountDeptViewDto> queryHttpById(@PathVariable String id) {
        Dept deptDto = biz.queryById(id);

        if (deptDto == null) {
            return RestResult.success(null);
        }

        return RestResult.success(DeptMapper.INSTANCE.entity2ViewDto(deptDto));
    }

    /**
     * 查询下一级部门列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link DeptGetVo }>>
     */
    @PostMapping("/queryNextLevelDeptList")
    @Operation(summary = "查询下一级部门列表")
    public RestResult<List<DeptGetVo>> queryNextLevelDeptList(@RequestBody DeptQueryVo queryVo) {
        AccountDeptQueryDto queryDto = DeptMapper.INSTANCE.queryVo2Dto(queryVo);
        List<AccountDeptViewDto> viewDtoList = deptService.queryNextLevelDeptList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeptGetVo> getVoList = DeptMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 根据产线查询关联的部门信息
     *
     * @param queryAccountDeptVo 根据产线查询关联的部门信息
     * @return {@link RestResult }<{@link List }<{@link DeptGetVo }>>
     * @author lifuhao
     * @date 2025/06/10 14:11:20
     */
    @PostMapping("/queryLineDeptList")
    @Operation(summary = "根据产线查询关联的部门信息")
    public RestResult<List<DeptGetVo>> queryLineDeptList(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        return RestResult.success(deptService.queryLineDeptList(queryAccountDeptDto));
    }

    /**
     * 根据产线查询关联的部门信息
     *
     * @param queryAccountDeptVo 根据产线查询关联的部门信息
     * @return {@link RestResult }<{@link List }<{@link DeptGetVo }>>
     * @author lifuhao
     * @date 2025/06/10 14:11:20
     */
    @PostMapping("/queryLineDeptListNoChild")
    @Operation(summary = "查询部门信息(不包含子部门)")
    public RestResult<List<DeptGetVo>> queryLineDeptListNoChild(@RequestBody @Valid DeptQueryVo queryAccountDeptVo) {

        //1、信息转换处理
        AccountDeptQueryDto queryAccountDeptDto = DeptMapper.INSTANCE.queryVo2Dto(queryAccountDeptVo);
        return RestResult.success(deptService.queryLineDeptListNoChild(queryAccountDeptDto));
    }
}
