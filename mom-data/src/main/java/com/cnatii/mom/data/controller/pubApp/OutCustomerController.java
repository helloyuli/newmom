package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/customer")
@Tag(name = "app-客商档案")
public class OutCustomerController {

    private final CustomerBiz biz;

    private final CustomerService service;

    @Autowired(required = false)
    public OutCustomerController(CustomerBiz biz, CustomerService service) {
        this.biz = biz;
        this.service = service;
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



}
