package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataWorkshopAccountClient;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanMeetingMapper;
import com.cnatii.mom.product.service.PrePlanMeetingService;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPutVo;
import com.cnatii.mom.product.vo.output.CommonOwnerGetVo;
import com.cnatii.mom.product.vo.output.CommonWorkshopGetVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingGetVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingWorkshopGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前计划会议表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-meeting")
@Tag(name = "产前计划会议表")
public class PrePlanMeetingController {

    @Resource
    private PrePlanMeetingBiz biz;

    @Resource
    private PrePlanMeetingService service;

    @Resource
    private DataWorkshopAccountClient dataWorkshopAccountClient;

    /**
     * 生成产前计划会议表
     *
     * @param postPrePlanMeetingVo 生成产前计划会议表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划会议表")
    public RestResult<String> add(@RequestBody @Valid PrePlanMeetingPostVo postPrePlanMeetingVo) {
        // 1、新增处理
        PrePlanMeetingAddDto addDto = PrePlanMeetingMapper.INSTANCE.postVo2Dto(postPrePlanMeetingVo);
        service.createMeeting(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/update")
    @Operation(summary = "更新会议表")
    public RestResult<String> update(@RequestBody @Valid PrePlanMeetingPutVo putVo){
        PrePlanMeetingModifyDto modifyDto = PrePlanMeetingMapper.INSTANCE.putVo2Dto(putVo);
        service.updateMeeting(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 会议记录保存
     *
     * @param putPrePlanMeetingVo 更新产前计划会议表vo
     * @return 更新结果
     */
    @PutMapping("/saveNoteList")
    @Operation(summary = "会议记录保存")
    public RestResult<String> saveNoteList(@RequestBody @Valid PrePlanMeetingPutVo putPrePlanMeetingVo) {
        // 1、更新处理
        PrePlanMeetingModifyDto modifyDto = PrePlanMeetingMapper.INSTANCE.putVo2Dto(putPrePlanMeetingVo);
        service.saveNoteList(modifyDto);
        return RestResult.success("保存成功");
    }



    /**
     * 分页查询产前计划会议表列表
     *
     * @param queryPrePlanMeetingVo 查询产前计划会议表vo
     * @return 产前计划会议表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划会议表列表")
    public RestResult<List<PrePlanMeetingGetVo>> queryPage(@RequestBody @Valid PrePlanMeetingQueryVo queryPrePlanMeetingVo) {

        //1、信息转换处理
        PrePlanMeetingQueryDto queryPrePlanMeetingDto = PrePlanMeetingMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingVo);

        //2、查询处理
        PageInfo<PrePlanMeetingViewDto> pageInfo = service.queryPage(queryPrePlanMeetingDto);

        List<PrePlanMeetingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMeetingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    /**
     * 查询产前计划会议表详情
     *
     * @param id 产前计划会议表ID
     * @return 产前计划会议表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划会议表ID查询产前计划会议表详情")
    public RestResult<PrePlanMeetingGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanMeetingViewDto viewPrePlanMeetingDto = service.queryById(id);
        if (viewPrePlanMeetingDto == null) {
            return RestResult.success(null);
        }

        PrePlanMeetingGetVo getPrePlanMeetingVo = PrePlanMeetingMapper.INSTANCE.viewDto2Vo(viewPrePlanMeetingDto);
        if (CollUtil.isNotEmpty(getPrePlanMeetingVo.getMeetUserList())) {
            //获取键值对
            List<WorkshopAccountViewDto> accountViewList = dataWorkshopAccountClient.queryList(WorkshopAccountQueryDto.builder().build());
            Map<String, List<WorkshopAccountViewDto>> accountMap = null;
            if (CollUtil.isNotEmpty(accountViewList)) {
                accountMap = accountViewList.stream().collect(Collectors.groupingBy(WorkshopAccountViewDto::getDataWorkshopId));
            }
            for (PrePlanMeetingWorkshopGetVo prePlanMeetingWorkshopGetVo : getPrePlanMeetingVo.getMeetUserList()) {
                if (CollUtil.isNotEmpty(accountMap) && accountMap.containsKey(prePlanMeetingWorkshopGetVo.getWorkshopId())) {
                    List<WorkshopAccountViewDto> tmpAccountList = accountMap.get(prePlanMeetingWorkshopGetVo.getWorkshopId());
                    List<CommonOwnerGetVo> ownerList = new ArrayList<>();
                    for (WorkshopAccountViewDto tmpAccountView : tmpAccountList) {
                        CommonOwnerGetVo tmpOwnerGetVo = new CommonOwnerGetVo();
                        tmpOwnerGetVo.setUserId(tmpAccountView.getAccountUserId());
                        tmpOwnerGetVo.setUserName(tmpAccountView.getAccountUserName());
                        ownerList.add(tmpOwnerGetVo);
                    }
                    prePlanMeetingWorkshopGetVo.setOwnerList(ownerList);
                }
            }
        }
        return RestResult.success(getPrePlanMeetingVo);
    }

    /**
     * 初始化工段列表
     *
     * @return {@link RestResult }<{@link List }<{@link CommonWorkshopGetVo }>>
     */
    @PostMapping("/initWorkshopList")
    @Operation(summary = "初始化工段列表")
    public RestResult<List<CommonWorkshopGetVo>> initWorkshopList(){
        return RestResult.success(service.initWorkshopList());
    }

    /**
     * 初始化工段责任人列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link CommonOwnerGetVo }>>
     */
    @PostMapping("/initWorkshopAccountList")
    @Operation(summary = "初始化工段责任人列表")
    public RestResult<List<CommonOwnerGetVo>> initWorkshopAccountList(@RequestBody PrePlanMeetingQueryVo queryVo){
        PrePlanMeetingQueryDto queryDto = PrePlanMeetingMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.initWorkshopAccountList(queryDto));
    }


    /**
     * 发起会议 (同安)
     *
     * @param postPrePlanMeetingVo 生成产前计划会议表vo
     * @return 新增结果
     */
    @PostMapping("/taCreate")
    @Operation(summary = "发起会议(同安)")
    public RestResult<String> taAdd(@RequestBody @Valid PrePlanMeetingPostVo postPrePlanMeetingVo) {
        // 1、新增处理
        PrePlanMeetingAddDto addDto = PrePlanMeetingMapper.INSTANCE.postVo2Dto(postPrePlanMeetingVo);
        return service.taCreateMeeting(addDto) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 编辑会议 (同安)
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taUpdate")
    @Operation(summary = "编辑会议(同安)")
    public RestResult<String> taUpdate(@RequestBody @Valid PrePlanMeetingPutVo putVo){
        PrePlanMeetingModifyDto modifyDto = PrePlanMeetingMapper.INSTANCE.putVo2Dto(putVo);
        return service.taUpdate(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询产前计划会议表列表 (同安)
     *
     * @param queryPrePlanMeetingVo 查询产前计划会议表vo
     * @return 产前计划会议表列表
     */
    @PostMapping("/taPage")
    @Operation(summary = "根据条件分页查询产前计划会议表列表(同安)")
    public RestResult<List<PrePlanMeetingGetVo>> taQueryPage(@RequestBody @Valid PrePlanMeetingQueryVo queryPrePlanMeetingVo) {

        //1、信息转换处理
        PrePlanMeetingQueryDto queryPrePlanMeetingDto = PrePlanMeetingMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingVo);

        //2、查询处理
        PageInfo<PrePlanMeetingViewDto> pageInfo = service.taQueryPage(queryPrePlanMeetingDto);

        List<PrePlanMeetingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMeetingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 会议记录查询(同安)
     *
     * @param queryPrePlanMeetingVo 查询产前计划会议表vo
     * @return 产前计划会议表列表
     */
    @PostMapping("/queryMeetingMinutes")
    @Operation(summary = "会议记录查询(同安)")
    public RestResult<PrePlanMeetingViewDto> queryMeetingMinutes(@RequestBody @Valid PrePlanMeetingQueryVo queryPrePlanMeetingVo) {

        //1、信息转换处理
        PrePlanMeetingQueryDto queryPrePlanMeetingDto = PrePlanMeetingMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingVo);

        //2、查询处理
        return RestResult.success(service.queryMeetingMinutes(queryPrePlanMeetingDto));
    }



    /**
     * 会议记录保存(同安)
     *
     * @param postPrePlanMeetingVo 会议记录保存vo
     * @return 结果
     */
    @PostMapping("/taCreateMeetings")
    @Operation(summary = "会议记录保存(同安)")
    public RestResult<String> taCreateMeetings(@RequestBody @Valid PrePlanMeetingPostVo postPrePlanMeetingVo) {
        return service.taCreateMeetings(postPrePlanMeetingVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 会议通知(同安)
     *
     * @param postPrePlanMeetingVo 会议通知(同安)vo
     * @return 结果
     */
    @PostMapping("/taMeetingNotice")
    @Operation(summary = "会议通知(同安)")
    public RestResult<String> taMeetingNotice(@RequestBody @Valid PrePlanMeetingPostVo postPrePlanMeetingVo) {
        return service.taMeetingNotice(postPrePlanMeetingVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 查询产前计划会议表详情 (同安)
     *
     * @param id 产前计划会议表ID
     * @return 产前计划会议表信息
     */
    @GetMapping("/taQueryById/{id}")
    @Operation(summary = "根据产前计划会议表ID查询产前计划会议表详情(同安)")
    public RestResult<PrePlanMeetingGetVo> taQueryById(@PathVariable String id) {

        //1、查询处理
        PrePlanMeetingViewDto viewPrePlanMeetingDto = service.taQueryById(id);
        if (viewPrePlanMeetingDto == null) {
            return RestResult.success(null);
        }
        PrePlanMeetingGetVo getPrePlanMeetingVo = PrePlanMeetingMapper.INSTANCE.viewDto2Vo(viewPrePlanMeetingDto);
        return RestResult.success(getPrePlanMeetingVo);
    }


}
