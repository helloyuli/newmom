package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.DispatchBiz;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.mapper.DispatchMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.DispatchService;
import com.cnatii.mom.crop.vo.input.DispatchPostVo;
import com.cnatii.mom.crop.vo.input.DispatchPutVo;
import com.cnatii.mom.crop.vo.output.DispatchGetVo;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import com.cnatii.mom.crop.vo.output.DispatchMsgGetVo;
import com.cnatii.mom.crop.vo.query.DispatchQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 裁片收发 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dispatch")
@Tag(name = "裁片收发")
public class DispatchController {

    private final DispatchBiz biz;

    private final DispatchService dispatchService;

    @Autowired(required = false)
    public DispatchController(DispatchBiz biz, DispatchService dispatchService) {
        this.biz = biz;
        this.dispatchService = dispatchService;
    }


    /**
     * 生成裁片收发
     *
     * @param postDispatchVo 生成裁片收发vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片外发")
    public RestResult<String> add(@RequestBody @Valid DispatchPostVo postDispatchVo) {

        // 1、新增处理
        CropDispatchAddDto addDto = DispatchMapper.INSTANCE.postVo2Dto(postDispatchVo);

        Boolean addFlg = dispatchService.add(addDto);

        return addFlg ? RestResult.success("裁片外发成功") : RestResult.fail("裁片外发失败");
    }


    /**
     * 裁片外发数据校验
     *
     * @param postDispatchVo 生成vo
     * @return 校验结果
     */
    @PostMapping("/check")
    @Operation(summary = "裁片外发数据校验")
    public RestResult<Object> check(@RequestBody DispatchPostVo postDispatchVo) {
//        if (StrUtil.isBlank(postDispatchVo.getCraftDictionaryDetailCode())) {
//            return RestResult.fail("请选择外发工艺");
//        }
        CropDispatchAddDto addDto = DispatchMapper.INSTANCE.postVo2Dto(postDispatchVo);
        // 批量裁片外发
        return dispatchService.check(addDto);
    }


    /**
     * 裁片批量批量外发
     *
     * @param postDispatchVos 生成vo
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "裁片批量外发")
    public RestResult<List<DispatchMsgGetVo>> batchAdd(@RequestBody @Valid List<DispatchPostVo> postDispatchVos) {
        if (CollUtil.isEmpty(postDispatchVos)) {
            return RestResult.fail("裁片外发数据不能为空");
        }

        List<CropDispatchAddDto> addDtos = DispatchMapper.INSTANCE.postVoList2Dto(postDispatchVos);

        // 批量裁片外发
        List<DispatchMsgGetVo> dispatchMsgGetVos = dispatchService.batchAdd(addDtos);

        // 如果为空则表示不存在业务异常数据,否则返回错误提示
        if (CollUtil.isEmpty(dispatchMsgGetVos)) {
            return RestResult.success(dispatchMsgGetVos);
        } else {
            return RestResult.fail(dispatchMsgGetVos);
        }
    }

    /**
     * 汇总当日操作人收发数量
     *
     * @param dispatchType 收发标识(receive:回收状态|delivery:外发状态)
     * @return 新增结果
     */
    @GetMapping("/sumDayUserNumber/{dispatchType}")
    @Operation(summary = "汇总当日操作人收发数量")
    public RestResult<Integer> sumDayUserNumber(@PathVariable String dispatchType) {
        int count = 0;

        if (!Objects.equals("receive", dispatchType) && !Objects.equals("delivery", dispatchType)) {
            return RestResult.success(count);
        }

        // 当前操作人
        String userName = LoginHelper.getUserId();

        CropDispatchQueryDto queryDispatchDto = new CropDispatchQueryDto();
        // 当天开始时间
        LocalDateTime dayStart = LocalDateTimeUtil.getDayStart(LocalDateTime.now());
        LocalDateTime dayEnd = LocalDateTimeUtil.getDayEnd(LocalDateTime.now());
        // 回收查询条件
        if (Objects.equals("receive", dispatchType)) {
            queryDispatchDto.setEqReceiver(userName);
            queryDispatchDto.setStartReceiveTime(dayStart);
            queryDispatchDto.setEndReceiveTime(dayEnd);
        }

        // 外发查询条件
        if (Objects.equals("delivery", dispatchType)) {
            queryDispatchDto.setEqDeliveryer(userName);
            queryDispatchDto.setStartDeliveryTime(dayStart);
            queryDispatchDto.setEndDeliveryTime(dayEnd);
        }

        // 查询对应数据信息
        List<Dispatch> viewDtoList = biz.queryList(queryDispatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(count);
        }

        // 回收数量汇总
        if (Objects.equals("receive", dispatchType)) {
            count = viewDtoList.stream().mapToInt(Dispatch::getReceiveNumber).sum();
        }

        // 外发数量汇总
        if (Objects.equals("delivery", dispatchType)) {
            count = viewDtoList.stream().mapToInt(Dispatch::getDeliveryNumber).sum();
        }

        return RestResult.success(count);
    }

    /**
     * 裁片单个回收
     *
     * @param putDispatchVo 更新裁片收发vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片回收")
    public RestResult<String> update(@RequestBody @Valid DispatchPutVo putDispatchVo) {

        // 1、更新处理
        CropDispatchModifyDto modifyDto = DispatchMapper.INSTANCE.putVo2Dto(putDispatchVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("裁片回收成功") : RestResult.fail("裁片重复回收");
    }

    /**
     * 裁片批量回收
     *
     * @param putDispatchVos 裁片批量回收vo
     * @return 更新结果
     */
    @PutMapping("/batchUpdate")
    @Operation(summary = "裁片批量回收")
    public RestResult<String> batchUpdate(@RequestBody @Valid List<DispatchPutVo> putDispatchVos) {

        // 1、更新处理
        List<CropDispatchModifyDto> modifyDtos = DispatchMapper.INSTANCE.putVoList2Dto(putDispatchVos);

        Boolean updateFlg = dispatchService.batchUpdate(modifyDtos);

        return updateFlg ? RestResult.success("裁片回收成功") : RestResult.fail("裁片回收失败");
    }

    /**
     * ·
     * 删除裁片收发
     *
     * @param id 裁片收发Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片收发")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片收发列表
     *
     * @param queryDispatchVo 查询裁片收发vo
     * @return 裁片收发列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片收发列表")
    public RestResult<List<DispatchGetVo>> queryPage(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {
//        if (StringUtils.isBlank(queryDispatchVo.getArticleNo())
//                && CollUtil.isEmpty(queryDispatchVo.getReceiveTimeList())
//                && CollUtil.isEmpty(queryDispatchVo.getDeliveryTimeList())) {
//            throw new ServiceException("货号、发出时间、回收时间:请至少输入一个查询条件！");
//        }

        //1、信息转换处理
        CropDispatchQueryDto queryDispatchDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        //防止使用这几个字段，导致数据查询不出来
        if (queryDispatchVo.getStartDeliveryTime() != null){
            queryDispatchDto.setStartDeliveryTime(LocalDateTime.of(queryDispatchVo.getStartDeliveryTime(), LocalTime.MIDNIGHT));
        }
        if (queryDispatchVo.getEndDeliveryTime() != null){
            queryDispatchDto.setEndDeliveryTime(LocalDateTime.of(queryDispatchVo.getEndDeliveryTime(), LocalTime.MAX));
        }
        if (queryDispatchVo.getStartReceiveTime() != null){
            queryDispatchDto.setStartReceiveTime(LocalDateTime.of(queryDispatchVo.getStartReceiveTime(), LocalTime.MIDNIGHT));
        }
        if (queryDispatchVo.getEndReceiveTime() != null){
            queryDispatchDto.setEndReceiveTime(LocalDateTime.of(queryDispatchVo.getEndReceiveTime(), LocalTime.MAX));
        }


        //2、查询处理
        PageInfo<CropDispatchViewDto> pageInfo = dispatchService.queryDispatchPage(queryDispatchDto);

        List<DispatchGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(vo -> {
                vo.setDispatchId(vo.getId());
                vo.setId(IdUtil.getSnowflakeNextIdStr());
            });
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        List<TotalVO> totalList = new ArrayList<>(3);
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) { //查询列表汇总统计
            DispatchListSummaryVo summary = dispatchService.queryListSummary(queryDispatchDto);
            totalList.add(TotalVO.builder()
                    .title("件数总计")
                    .number(String.valueOf(summary.getNumberSum()))
                    .build());
            totalList.add(TotalVO.builder()
                    .title("外发数量总计")
                    .number(String.valueOf(summary.getDeliveryNumberSum()))
                    .build());
            totalList.add(TotalVO.builder()
                    .title("回收数量总计")
                    .number(String.valueOf(summary.getReceiveNumberSum()))
                    .build());
        }
        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 查询裁片收发列表（不分页）
     *
     * @param queryDispatchVo 查询裁片收发vo
     * @return 裁片收发列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片收发列表")
    public RestResult<List<DispatchGetVo>> queryList(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        //1、信息转换处理
        CropDispatchQueryDto queryDispatchDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        //2、校验租户

        //3、查询处理
        List<CropDispatchViewDto> viewDtoList = dispatchService.queryList(queryDispatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DispatchGetVo> getVoList = DispatchMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片收发详情
     *
     * @param id 裁片收发ID
     * @return 裁片收发信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片收发ID查询裁片收发详情")
    public RestResult<DispatchGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Dispatch viewDispatchDto = biz.queryById(id);
        if (viewDispatchDto == null) {
            return RestResult.success(null);
        }

        DispatchGetVo getDispatchVo = DispatchMapper.INSTANCE.entity2Vo(viewDispatchDto);
        return RestResult.success(getDispatchVo);
    }


    /**
     * 根据条件导出裁片收发统计
     *
     * @param queryDispatchVo
     * @param response
     */
    @PostMapping("exportDispatch")
    @Operation(summary = "裁片收发统计导出")
    public void exportDispatch(@RequestBody @Valid DispatchQueryVo queryDispatchVo, HttpServletResponse response) {

        //1、信息转换处理
        CropDispatchQueryDto queryDispatchDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        //导出日产量汇总
        dispatchService.exportDispatch(queryDispatchDto, response);
    }

    @PostMapping("/queryDetailTableTitleByDispatch")
    @Operation(summary = "印绣花明细->表头")
    public RestResult<DynamicTableTitleVo> queryDetailTableTitleByDispatch(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        return RestResult.success(dispatchService.queryDetailTableTitleByDispatch(queryDispatchVo));
    }

    @PostMapping("/queryDetailByDispatch")
    @Operation(summary = "印绣花明细-> 列表数据")
    public RestResult<List<Object>> queryDetailByDispatch(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {
        List<Object> list = dispatchService.queryDetailByDispatch(queryDispatchVo);


        return RestResult.success(list);
    }


    @PostMapping("/queryDispatchReportList")
    @Operation(summary = "查询裁片收发印绣花裁片列表-报表")
    public RestResult<Object> queryDispatchReportList(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        //支持款号货号，顺序号查询
        CropDispatchQueryDto dispatchQueryDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);
        ObjectNode mergeNode = JsonUtils.createJson();
        PageInfo<ObjectNode> pageInfo = dispatchService.queryDispatchReportList(dispatchQueryDto, mergeNode);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ObjectNode> infoList = pageInfo.getList();

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", infoList);
        returnNode.putPOJO("footerTotal", mergeNode);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(returnNode, page);
    }

    @PostMapping("/queryDispatchReportListDetail")
    @Operation(summary = "查询裁片收发印绣花明细列表-报表")
    public RestResult<List<ObjectNode>> queryDispatchReportListDetail(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        //支持款号货号，顺序号查询
        CropDispatchQueryDto dispatchQueryDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        List<ObjectNode> objectNodeList = dispatchService.queryDispatchReportListDetail(dispatchQueryDto);

        return RestResult.success(objectNodeList);
    }

    @PostMapping("/queryDispatchReportTableTitle")
    @Operation(summary = "查询裁片收发印绣花明细列表->表头")
    public RestResult<DynamicTableTitleVo> queryDispatchReportTableTitle(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        return RestResult.success(dispatchService.queryDispatchReportTableTitle(queryDispatchVo));
    }

    /**
     * 更新裁片收发工段
     *
     * @param putDispatchVo 更新vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/updateWorkshop")
    @Operation(summary = "更新裁片收发工段")
    public RestResult<String> updateWorkshop(@RequestBody @Valid DispatchPutVo putDispatchVo) {

        //1、信息转换处理
        CropDispatchModifyDto modifyDto = DispatchMapper.INSTANCE.putVo2Dto(putDispatchVo);

        //2、更新处理
        Boolean update = dispatchService.updateWorkshop(modifyDto);
        return update ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


}
