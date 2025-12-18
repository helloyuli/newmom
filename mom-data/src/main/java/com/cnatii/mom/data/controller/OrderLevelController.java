package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.OrderLevelBiz;
import com.cnatii.mom.data.entity.OrderLevel;
import com.cnatii.mom.data.mapper.OrderLevelMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.OrderLevelService;
import com.cnatii.mom.data.vo.input.OrderLevelPostVo;
import com.cnatii.mom.data.vo.input.OrderLevelPutVo;
import com.cnatii.mom.data.vo.output.OrderLevelGetVo;
import com.cnatii.mom.data.vo.query.OrderLevelQueryVo;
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
 * 订单系数 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/orderLevel")
@Tag(name = "订单系数")
public class OrderLevelController {

    private final OrderLevelBiz biz;

    private final OrderLevelService service;

    @Autowired(required = false)
    public OrderLevelController(OrderLevelBiz biz, OrderLevelService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成订单系数
     *
     * @param postOrderLevelVo 生成订单系数vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增订单系数")
    public RestResult<String> add(@RequestBody @Valid OrderLevelPostVo postOrderLevelVo) {
        log.info("OrderLevelController#add,请求参数信息为postOrderLevelVo:{}", JsonUtils.toJsonString(postOrderLevelVo));

        // 1、新增处理
        DataOrderLevelAddDto addDto = OrderLevelMapper.INSTANCE.postVo2Dto(postOrderLevelVo);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("OrderLevelController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.insertOrderLevel(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     *  同安-新增订单系数
     *
     * @param postOrderLevelVo 生成订单系数vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taCreate")
    @Operation(summary = "同安-新增订单系数")
    public RestResult<String> taCreate(@RequestBody @Valid OrderLevelPostVo postOrderLevelVo) {
        log.info("OrderLevelController#taCreate,请求参数信息为postOrderLevelVo:{}", JsonUtils.toJsonString(postOrderLevelVo));

        DataOrderLevelAddDto addDto = OrderLevelMapper.INSTANCE.postVo2Dto(postOrderLevelVo);

        Boolean addFlg = service.taInsertOrderLevel(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新订单系数
     *
     * @param putOrderLevelVo 更新订单系数vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新订单系数")
    public RestResult<String> update(@RequestBody @Valid OrderLevelPutVo putOrderLevelVo) {
        log.info("OrderLevelController#update,请求参数信息为putOrderLevelVo:{}", JsonUtils.toJsonString(putOrderLevelVo));

        // 1、更新处理
        DataOrderLevelModifyDto modifyDto = OrderLevelMapper.INSTANCE.putVo2Dto(putOrderLevelVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("OrderLevelController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean updateFlg = service.updateOrderLevel(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *  同安-更新订单系数
     *
     * @param putOrderLevelVo 同安-更新订单系数vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/taUpdate")
    @Operation(summary = "同安-更新订单系数")
    public RestResult<String> taUpdate(@RequestBody @Valid OrderLevelPutVo putOrderLevelVo) {
        log.info("OrderLevelController#taUpdate,请求参数信息为putOrderLevelVo:{}", JsonUtils.toJsonString(putOrderLevelVo));

        DataOrderLevelModifyDto modifyDto = OrderLevelMapper.INSTANCE.putVo2Dto(putOrderLevelVo);

        Boolean updateFlg = service.taUpdateOrderLevel(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除订单系数
     *
     * @param id 订单系数Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除订单系数")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OrderLevelController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("OrderLevelController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询订单系数列表
     *
     * @param queryOrderLevelVo 查询订单系数vo
     * @return 订单系数列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询订单系数列表")
    public RestResult<List<OrderLevelGetVo>> queryPage(@RequestBody @Valid OrderLevelQueryVo queryOrderLevelVo) {
        log.info("OrderLevelController#queryPage,请求参数信息为queryOrderLevelVo:{}", JsonUtils.toJsonString(queryOrderLevelVo));

        //1、信息转换处理
        DataOrderLevelQueryDto queryOrderLevelDto = OrderLevelMapper.INSTANCE.queryVo2Dto(queryOrderLevelVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryOrderLevelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataOrderLevelViewDto> pageInfo = biz.queryOrderLevelPage(queryOrderLevelDto);

        List<OrderLevelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderLevelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     *  同安-分页查询订单系数列表
     *
     * @param queryOrderLevelVo 查询订单系数vo
     * @return {@link RestResult }<{@link List }<{@link OrderLevelGetVo }>>
     */
    @PostMapping("/taPage")
    @Operation(summary = "同安-根据条件分页查询订单系数列表")
    public RestResult<List<OrderLevelGetVo>> taQueryPage(@RequestBody @Valid OrderLevelQueryVo queryOrderLevelVo) {
        //1、信息转换处理
        DataOrderLevelQueryDto queryOrderLevelDto = OrderLevelMapper.INSTANCE.queryVo2Dto(queryOrderLevelVo);

        //3、查询处理
        PageInfo<DataOrderLevelViewDto> pageInfo = service.queryOrderLevelPage(queryOrderLevelDto);

        List<OrderLevelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderLevelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);


    }


    /**
     * 查询订单系数列表（不分页）
     *
     * @param queryOrderLevelVo 查询订单系数vo
     * @return 订单系数列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询订单系数列表")
    public RestResult<List<OrderLevelGetVo>> queryList(@RequestBody @Valid OrderLevelQueryVo queryOrderLevelVo) {
        log.info("OrderLevelController#queryList,请求参数信息为queryOrderLevelVo:{}", JsonUtils.toJsonString(queryOrderLevelVo));

        //1、信息转换处理
        DataOrderLevelQueryDto queryOrderLevelDto = OrderLevelMapper.INSTANCE.queryVo2Dto(queryOrderLevelVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryOrderLevelDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<OrderLevel> viewDtoList = biz.queryList(queryOrderLevelDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OrderLevelGetVo> getVoList = OrderLevelMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询订单系数详情
     *
     * @param id 订单系数ID
     * @return 订单系数信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据订单系数ID查询订单系数详情")
    public RestResult<OrderLevelGetVo> queryById(@PathVariable String id) {
        log.info("OrderLevelController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        OrderLevel viewOrderLevelDto = biz.queryById(id);
        if (viewOrderLevelDto == null) {
            return RestResult.success(null);
        }

        OrderLevelGetVo getOrderLevelVo = OrderLevelMapper.INSTANCE.entity2Vo(viewOrderLevelDto);
        return RestResult.success(getOrderLevelVo);
    }

}
