package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.data.CustomerType;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.CustomerBiz;
import com.cnatii.mom.data.mapper.CustomerMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.CustomerService;
import com.cnatii.mom.data.vo.input.CustomerPostVo;
import com.cnatii.mom.data.vo.input.CustomerPutVo;
import com.cnatii.mom.data.vo.output.CustomerGetVo;
import com.cnatii.mom.data.vo.query.CustomerQueryVo;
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
import java.util.Objects;

/**
 * <p>
 * 客商档案 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/customer")
@Tag(name = "客商档案")
public class CustomerController {

    private final CustomerBiz biz;

    private final CustomerService service;

    @Autowired(required = false)
    public CustomerController(CustomerBiz biz, CustomerService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 生成客商档案
     *
     * @param postCustomerVo 生成客商档案vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增客商档案")
    public RestResult<String> add(@RequestBody @Valid CustomerPostVo postCustomerVo) {
        log.info("CustomerController#add,请求参数信息为postCustomerVo:{}", JsonUtils.toJsonString(postCustomerVo));

        // 供应商类型客商简称不可为空
        if (Objects.equals(CustomerType.SUPPLIER.getCode(), postCustomerVo.getCustomerType())
                && StrUtil.isBlank(postCustomerVo.getSimpleName())) {
            throw new ServiceException("供应商类型客商简称不能为空");
        }

        // 1、新增处理
        DataCustomerAddDto addDto = CustomerMapper.INSTANCE.postVo2Dto(postCustomerVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertCustomer(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新客商档案
     *
     * @param putCustomerVo 更新客商档案vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新客商档案")
    public RestResult<String> update(@RequestBody @Valid CustomerPutVo putCustomerVo) {
        // 供应商类型客商简称不可为空
        if (Objects.equals(CustomerType.SUPPLIER.getCode(), putCustomerVo.getCustomerType())
                && StrUtil.isBlank(putCustomerVo.getSimpleName())) {
            throw new ServiceException("供应商类型客商简称不能为空");
        }

        // 1、更新处理
        DataCustomerModifyDto modifyDto = CustomerMapper.INSTANCE.putVo2Dto(putCustomerVo);
        Boolean updateFlg = service.updateCustomer(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 供应商关联账户
     *
     * @param putCustomerVo 供应商关联账户vo
     * @return 更新结果
     */
    @PutMapping("/relatedAccounts")
    @Operation(summary = "供应商关联账户")
    public RestResult<String> relatedAccounts(@RequestBody @Valid CustomerPutVo putCustomerVo) {
        log.info("CustomerController#update,请求参数信息为putCustomerVo:{}", JsonUtils.toJsonString(putCustomerVo));

        // 1、更新处理
        DataCustomerModifyDto modifyDto = CustomerMapper.INSTANCE.putVo2Dto(putCustomerVo);
        Boolean updateFlg = service.relatedAccounts(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 删除客商档案
     *
     * @param id 客商档案Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除客商档案")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CustomerController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("CustomerController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询客商档案列表
     *
     * @param queryCustomerVo 查询客商档案vo
     * @return 客商档案列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询客商档案列表")
    public RestResult<List<CustomerGetVo>> queryPage(@RequestBody @Valid CustomerQueryVo queryCustomerVo) {
        //特殊处理供应商名称模糊查询问题(PDA|APP要热更)
        if (queryCustomerVo != null && StrUtil.isNotBlank(queryCustomerVo.getName())){
            queryCustomerVo.setLikeName(queryCustomerVo.getName());
            queryCustomerVo.setName(null);
        }

        //1、信息转换处理
        DataCustomerQueryDto queryCustomerDto = CustomerMapper.INSTANCE.queryVo2Dto(queryCustomerVo);

        //2、查询处理
        PageInfo<DataCustomerViewDto> pageInfo = service.queryPage(queryCustomerDto);

        List<CustomerGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CustomerMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询客商档案列表（不分页）
     *
     * @param queryCustomerVo 查询客商档案vo
     * @return 客商档案列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询客商档案列表")
    public RestResult<List<CustomerGetVo>> queryList(@RequestBody @Valid CustomerQueryVo queryCustomerVo) {
        log.info("CustomerController#queryList,请求参数信息为queryCustomerVo:{}", JsonUtils.toJsonString(queryCustomerVo));

        //1、信息转换处理
        DataCustomerQueryDto queryCustomerDto = CustomerMapper.INSTANCE.queryVo2Dto(queryCustomerVo);

        //3、查询处理
        List<DataCustomerViewDto> viewDtoList = service.queryList(queryCustomerDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CustomerGetVo> getVoList = CustomerMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 供应商下拉框查询接口
     *
     * @param queryCustomerVo 查询客商档案vo
     * @return 客商档案列表
     */
    @PostMapping("/querySimpleList")
    @Operation(summary = "供应商下拉框查询接口")
    public RestResult<List<CustomerGetVo>> querySimpleList(@RequestBody @Valid CustomerQueryVo queryCustomerVo) {
        log.info("CustomerController#queryList,请求参数信息为queryCustomerVo:{}", JsonUtils.toJsonString(queryCustomerVo));

        //1、信息转换处理
        DataCustomerQueryDto queryCustomerDto = CustomerMapper.INSTANCE.queryVo2Dto(queryCustomerVo);

        //3、查询处理
        List<DataCustomerViewDto> viewDtoList = service.queryList(queryCustomerDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        viewDtoList.removeIf(i -> StrUtil.isEmpty(i.getSimpleName()));
        List<CustomerGetVo> getVoList = CustomerMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询客商档案详情
     *
     * @param id 客商档案ID
     * @return 客商档案信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据客商档案ID查询客商档案详情")
    public RestResult<CustomerGetVo> queryById(@PathVariable String id) {
        log.info("CustomerController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataCustomerViewDto dataCustomerViewDto = service.queryById(id);
        if (dataCustomerViewDto == null) {
            return RestResult.success(null);
        }

        CustomerGetVo getCustomerVo = CustomerMapper.INSTANCE.viewDto2Vo(dataCustomerViewDto);
        return RestResult.success(getCustomerVo);
    }

}
