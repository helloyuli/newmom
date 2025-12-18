package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.client.DataDevicePersonClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.common.enums.crop.ReportStatusEnum;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.InstructFormAllocationBiz;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.service.InstructFormPrintService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪指令单打印记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/instructFormPrint")
public class InstructFormPrintRemote {

    private final InstructFormPrintBiz instructFormPrintBiz;

    private final InstructFormPrintService instructFormPrintService;

    private final InstructFormAllocationBiz instructFormAllocationBiz;

    private DataDeviceClient dataDeviceClient;
    private DataDevicePersonClient dataDevicePersonClient;

    /**
     * 根据条件查询菲票信息
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    @PostMapping("/queryList")
    public List<InstructFormPrintViewDto> queryList(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto) {

        List<InstructFormPrintViewDto> viewDtoList = instructFormPrintService.queryList(queryInstructFormPrintDto);
        if (CollectionUtil.isEmpty(viewDtoList)) {
            return null;
        }
        return viewDtoList;
    }

    /**
     * 修改 包次的 分包报工状态
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    @PostMapping("/update")
    public Boolean updateStatus(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto) {
        return instructFormPrintBiz.updateStatus(queryInstructFormPrintDto.getIdList());
    }

    /**
     * 根据菲票ID查询菲票信息
     *
     * @param id 菲票ID
     * @return 菲票信息
     */
    @GetMapping("/queryById/{id}")
    public List<InstructFormPrintViewDto> queryById(@PathVariable("id") String id) {
        // 1.根据菲票ID查询菲票对应信息
//        List<InstructFormPrintViewDto> viewList = instructFormPrintService.queryListMinCode(id);
        List<InstructFormPrintViewDto> viewList = instructFormPrintService.queryListMinCodeNew(id);

        if (CollUtil.isEmpty(viewList)) {
            return null;
        }

        // 2.返回对应的信息
        return viewList;
    }

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 身份证件
     * @return {@link InstructFormPrintViewDto }
     */
    @GetMapping("/queryByPrintId/{id}")
    public InstructFormPrintViewDto queryByPrintId(@PathVariable("id")String id){
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(id);
        return InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
    }


    @PostMapping("/page")
    public PageInfo<InstructFormPrintViewDto> queryPage(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto) {

        PageInfo<InstructFormPrintViewDto> info = instructFormPrintService.queryInstructFormPrintPage(queryInstructFormPrintDto);
        if (Objects.isNull(info)) {
            return null;
        }
        return info;
    }

    @PostMapping("/updateReportStatus")
    Boolean updateReportStatus(@RequestBody List<String> printIdList){
        if (CollUtil.isEmpty(printIdList)) {
            return false;
        }

//        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printIdList).build());
//        List<String> allocationIdList = instructFormPrintList.stream().map(InstructFormPrint::getCropInstructFormAllocationId).distinct().toList();
//
//        //查询拉布机,并查询拉布机设备绑定的人员
//        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(allocationIdList).build());
//        //拉布机code
//        List<String> spreaderCodeList = formAllocations.stream().map(InstructFormAllocation::getSpreaderId).distinct().toList();
//        //查询拉布机查询设备信息
//        List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(spreaderCodeList).build());
//        if (CollUtil.isNotEmpty(dataDeviceViewDtos)){
//            List<String> deviceIdList = dataDeviceViewDtos.stream().map(DataDeviceViewDto::getId).toList();
//
//            List<DevicePersonViewDto> personViewDtos = dataDevicePersonClient.queryList(DevicePersonQueryDto.builder().deviceIdList(deviceIdList).build());
//            if (CollUtil.isNotEmpty(personViewDtos)){
//                Map<String, List<DevicePersonViewDto>> listMap =
//                        personViewDtos.stream().collect(Collectors.groupingBy(DevicePersonViewDto::getDeviceId));
//            }
//
//        }

        List<InstructFormPrint> spreaderDetails = new ArrayList<>();
        printIdList.forEach(f -> {
            //报工先默认当前操作人
            InstructFormPrint instructFormPrint = InstructFormPrint.builder()
                    .id(f)
                    .status(ReportStatusEnum.REPORTED.getCode())
                    .fbReportTime(LocalDateTime.now())
                    .operatePersonIdJoin(LoginHelper.getUserId())
                    .build();
            spreaderDetails.add(instructFormPrint);
        });
        return instructFormPrintBiz.updateBatchById(spreaderDetails);

//
//        LambdaUpdateWrapper<InstructFormPrint> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
//        lambdaUpdateWrapper.in(InstructFormPrint::getId, printIdList)
//                .set(InstructFormPrint::getStatus, ReportStatusEnum.REPORTED.getCode())
//                .set(InstructFormPrint::getFbReportTime, LocalDateTime.now());
//        return instructFormPrintBiz.update(lambdaUpdateWrapper);
    }

    /**
     * 批量保存
     *
     * @param instructFormPrintList 指示表单打印列表
     */
    @PostMapping("/batchSave")
    Boolean batchSave(@RequestBody List<InstructFormPrintAddDto> instructFormPrintList){
        return CollUtil.isNotEmpty(instructFormPrintBiz.batchAdd(instructFormPrintList));
    }

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 本我
     * @return {@link InstructFormPrintViewDto }
     */
    @GetMapping("/queryBySimpleId/{id}")
    InstructFormPrintViewDto queryBySimpleId(@PathVariable("id") String id){
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(id);
        return InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
    }

    /**
     * 查询款式任务编号报工编号数据
     * @return
     */
    @PostMapping("/queryRecordBianHao")
    List<InstructFormPrintViewDto> queryRecordBianHaoList(@RequestBody InstructFormPrintQueryDto queryDto){
        return instructFormPrintService.queryRecordBianHaoList(queryDto);
    }


}
