package com.cnatii.mom.crop.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.enums.crop.TicketPrintStatus;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormPrintCommandUtil {

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;
    @Resource
    private CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private InstructFromAllBiz instructFromAllBiz;
    @Resource
    private InstructBindBiz instructBindBiz;
    @Resource
    private InstructBindDetailBiz instructBindDetailBiz;
    @Resource
    private InstructBindDetailSerialBiz instructBindDetailSerialBiz;
    @Resource
    private InstructFormClothBindBiz instructFormClothBindBiz;
    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;
    @Resource
    private ReportRecordClient reportRecordClient;
    @Resource
    private MessageClient messageClient;
    @Autowired
    private InstructFormBedBiz instructFormBedBiz;
    @Autowired
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    public boolean updatePrintNumberBatchByIds(List<InstructFormPrintModifyDto> modifyDto) {
        //查询菲票数据
        if (CollUtil.isEmpty(modifyDto)) {
            throw new ServiceException("菲票修改传入参数异常");
        }

        List<InstructFormPrint> instructFormPrints = modifyDto.stream().map(m -> InstructFormPrint.builder().id(m.getId()).printNumber(m.getPrintNumber() + 1).build()).toList();
        boolean upBatch = instructFormPrintBiz.updateBatchByIds(instructFormPrints);


        //查询任务分配数据，更新打印 ----->  按照任务分配来更新打印数据
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(modifyDto.stream().map(InstructFormPrintModifyDto::getCropInstructFormAllocationId).distinct().collect(Collectors.toList())).build());
        if (CollUtil.isEmpty(instructFormAllocations)) {
            throw new ServiceException("裁剪任务分配查询更新异常");
        }

        List<String> instructFormAllocationIdList = instructFormAllocations.stream().map(InstructFormAllocation::getId).toList();
        List<String> instructFormIdList = instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).toList();

        //查询对应关联的所有任务，更新任务的打印数据
        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllIdList(instructFormAllocations.stream().map(InstructFormAllocation::getCropInstructFormAllId).distinct().toList()).build());


        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailMap = new HashMap<>();
        Map<String, List<InstructFormPrint>> instructFormPrintMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormAllocationList)) {
            List<String> instructFormOrAllocationIdList = instructFormAllocationList.stream().map(InstructFormAllocation::getId).distinct().toList();
            List<String> cropPlanTimesIdList = instructFormAllocationList.stream().map(InstructFormAllocation::getCropPlanTimesId).distinct().toList();
            //获取床次信息
            InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().build();
            detailQueryDto.setCropInstructFormAllocationIdList(instructFormOrAllocationIdList);
            detailQueryDto.setCropPlanTimesIdList(cropPlanTimesIdList);
            //从裁剪任务单 查关联裁剪指令单
            List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
            if (CollUtil.isNotEmpty(instructSpreaderDetailList)) {
                instructSpreaderDetailMap = instructSpreaderDetailList.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
            }

            // 获取分配表下面的所有床的菲票打印记录
            List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().cropInstructFormAllocationIdList(instructFormOrAllocationIdList).build());
            if (CollUtil.isNotEmpty(instructFormPrintList)) {
                instructFormPrintMap = instructFormPrintList.stream().collect(Collectors.groupingBy(InstructFormPrint::getCropInstructFormAllocationId));
            }
        }


        //将所有任务单更新为已菲票打印状态
        Map<String, List<InstructSpreaderDetail>> finalInstructSpreaderDetailMap = instructSpreaderDetailMap;
        Map<String, List<InstructFormPrint>> finalInstructFormPrintMap = instructFormPrintMap;
        instructFormAllocationList.forEach(f -> {
            if (instructFormAllocationIdList.contains(f.getId())) {
                // 未打印：系统未点击“打印”或者“批量打印”按钮
                // 部分打印：系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮（即分2床拉，第2床已经拉完点击保存时将打印状态重置为部分打印）
                // 全部打印：系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
                Map<Integer, List<InstructFormPrint>> integerListMap = new HashMap<>();
                if (finalInstructFormPrintMap.containsKey(f.getId())) {
                    // 菲票数
                    List<InstructFormPrint> instructFormPrintList = finalInstructFormPrintMap.get(f.getId());
                    integerListMap = instructFormPrintList.stream().filter(m -> m.getPrintNumber() > 0).collect(Collectors.groupingBy(InstructFormPrint::getBedNumber));
                }
                // 判断是否多床 多床的情况下，需要判断每床下的菲票是否有打印记录
                List<Integer> bedNumList = new ArrayList<>();
                if (finalInstructSpreaderDetailMap.containsKey(f.getId())) {
                    List<InstructSpreaderDetail> instructSpreaderDetails = finalInstructSpreaderDetailMap.get(f.getId());
                    bedNumList = instructSpreaderDetails.stream().map(InstructSpreaderDetail::getBedNum).toList();
                }
                // 多床情况下，判断每床下的菲票是否有打印记录
                if (bedNumList.size() == integerListMap.keySet().size()) {
                    //系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
                    // 更新全部打印状态
                    f.setTicketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue());
                } else if ((bedNumList.size() > integerListMap.keySet().size()) && integerListMap.keySet().size() > 0) {
                    // 系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮
                    // 更新部分打印状态
                    f.setTicketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue());
                }
                instructFormAllocationBiz.updateById(f);
            }
        });

        //查询对应关联的所有任务，更新任务的打印数据
        Map<String, List<InstructFormAllocation>> allFormIdAllocationGroup = instructFormAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId));
        allFormIdAllocationGroup.forEach((formId, allocationList) -> {
            if (instructFormIdList.contains(formId)) {
                //校验是否全部未打印
                Integer ticketPrintStatus = TicketPrintStatus.PARTIAL_PRINTING.getValue();

                //校验打印是空的
                long count1 = allocationList.stream().filter(f -> f.getTicketPrintStatus().equals(TicketPrintStatus.PRINT_ALL.getValue())).count();
                if (count1 == allocationList.size()) {
                    //裁剪任务全部是部分打印 --->
                    ticketPrintStatus = TicketPrintStatus.PRINT_ALL.getValue();
                }
                //更新裁剪指令单状态
                CropInstructForm cropInstructForm = CropInstructForm.builder().build();
                cropInstructForm.setTicketPrintStatus(ticketPrintStatus);
                cropInstructForm.setId(formId);
                cropInstructFormBiz.updateById(cropInstructForm);
            }
        });


        //按照任务单查询裁剪指令单id ---> 反查裁剪指令单id ---> 下面所有的任务单
        Map<String, List<InstructFormAllocation>> allocationGroup = instructFormAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getCropInstructFormAllId));
        allocationGroup.forEach((allId, allocationList) -> {
            //校验是否全部未打印
            Integer ticketPrintStatus = TicketPrintStatus.PARTIAL_PRINTING.getValue();

            //校验打印是空的
            long count1 = allocationList.stream().filter(f -> f.getTicketPrintStatus().equals(TicketPrintStatus.PRINT_ALL.getValue())).count();
            if (count1 == allocationList.size()) {
                //裁剪任务全部是部分打印 --->
                ticketPrintStatus = TicketPrintStatus.PRINT_ALL.getValue();
            }
            //更新裁剪指令单状态
            InstructFromAll instructFromAll = InstructFromAll.builder().build();
            instructFromAll.setTicketPrintStatus(ticketPrintStatus);
            instructFromAll.setId(allId);
            instructFromAllBiz.updateById(instructFromAll);
        });

        // 对应存在菲票打印预警消息的 则删除
        deleteMessageList(instructFormIdList, instructFormAllocationList);

        return upBatch;
    }
    public boolean delete(DeleteInfoVo deleteInfoVo) {
        CropInstructForm cropInstructForm = getInstructForm(deleteInfoVo);

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(deleteInfoVo.getCropInstructFormAllocationId());

        //查询指令单下面全部数据
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder()
                .eqArticleNo(formAllocation.getArticleNo())
                .productCropPlanId(cropInstructForm.getProductCropPlanId())
                .cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());

        deleteInstructFormPrint(deleteInfoVo, formAllocations);

        deleteInstructBind(deleteInfoVo, formAllocations);

        deleteInstructBindDetail(deleteInfoVo, formAllocations);

        //删除菲票打印卷包绑定表
        deleteInstructFormClothBind(deleteInfoVo, formAllocations);

        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailMap = new HashMap<>();
        Map<String, List<InstructFormPrint>> instructFormPrintMap = new HashMap<>();
        if (CollUtil.isNotEmpty(formAllocations)) {
            List<String> instructFormOrAllocationIdList = formAllocations.stream().map(InstructFormAllocation::getId).distinct().toList();
            List<String> cropPlanTimesIdList = formAllocations.stream().map(InstructFormAllocation::getCropPlanTimesId).distinct().toList();
            //获取床次信息
            InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder().build();
            detailQueryDto.setCropInstructFormAllocationIdList(instructFormOrAllocationIdList);
            detailQueryDto.setCropPlanTimesIdList(cropPlanTimesIdList);
            //从裁剪任务单 查关联裁剪指令单
            List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(detailQueryDto);
            if (CollUtil.isNotEmpty(instructSpreaderDetailList)) {
                instructSpreaderDetailMap = instructSpreaderDetailList.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
            }

            // 获取分配表下面的所有床的菲票打印记录
            List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().cropInstructFormAllocationIdList(instructFormOrAllocationIdList).build());
            if (CollUtil.isNotEmpty(formPrints)) {
                instructFormPrintMap = formPrints.stream().collect(Collectors.groupingBy(InstructFormPrint::getCropInstructFormAllocationId));
            }
        }

        //修改任务单的菲票状态
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        Map<String, List<InstructFormPrint>> finalInstructFormPrintMap = instructFormPrintMap;
        Map<String, List<InstructSpreaderDetail>> finalInstructSpreaderDetailMap = instructSpreaderDetailMap;
        formAllocations.forEach(instructFormAllocation -> {
            // 更新打印状态
            updatePrintStatus(instructFormAllocation, finalInstructFormPrintMap, finalInstructSpreaderDetailMap);

            boolean update = instructFormAllocationBiz.updateById(instructFormAllocation);
            if (!update) {
                atomicBoolean.set(false);
            }
        });

        //修改工作指令单状态
        List<InstructFormAllocation> instructFormAllocations = updateInstructFromAllStatus(formAllocation, atomicBoolean);

        //修改裁剪任务状态
        updateCropInstructFormStatus(formAllocations, instructFormAllocations, atomicBoolean);

        return atomicBoolean.get();
    }
    public Boolean taUpdatePrintNumberBatch(List<InstructFormPrintModifyDto> modifyDto) {

        //查询菲票数据
        if (CollUtil.isEmpty(modifyDto)) {
            throw new ServiceException("菲票修改传入参数异常");
        }

        List<InstructFormPrint> instructFormPrints = modifyDto.stream().map(m -> InstructFormPrint.builder().id(m.getId()).printNumber(m.getPrintNumber() == null ? 1 : m.getPrintNumber() + 1).build()).toList();
        boolean upBatch = instructFormPrintBiz.updateBatchByIds(instructFormPrints);

        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(modifyDto.get(0).getId());

        //更新床次菲票状态
        String instructFormBedId = instructFormPrint.getCropInstructFormBedId();
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(instructFormBedId);
        if (instructFormBed.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())) {
            //菲票未打印更新状态 (这里只有未打印，全部打印，暂时不使用部分打印(影响性能没什么效果))
            instructFormBedBiz.updateById(InstructFormBed.builder().id(instructFormBedId).ticketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue()).build());

            //查询任务
            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());
            //查询所有床次
            List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder()
                    .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId()).build());
            //全部完成打印的
            long bedAllPrintCount = instructFormBeds.stream().filter(f -> f.getTicketPrintStatus().equals(TicketPrintStatus.PRINT_ALL.getValue())).count();
            if (instructFormBeds.size() == bedAllPrintCount) {
                //更新全部打印
                instructFormMarkerPropBiz.updateById(InstructFormMarkerProp.builder()
                        .id(instructFormBed.getCropInstructFormMarkerPropId())
                        .ticketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue())
                        .build());
            } else if (markerProp.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())) {
                //更新部分打印
                instructFormMarkerPropBiz.updateById(InstructFormMarkerProp.builder()
                        .id(instructFormBed.getCropInstructFormMarkerPropId())
                        .ticketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue())
                        .build());
            }
        }
        return upBatch;
    }


    private static void updatePrintStatus(InstructFormAllocation instructFormAllocation, Map<String, List<InstructFormPrint>> finalInstructFormPrintMap, Map<String, List<InstructSpreaderDetail>> finalInstructSpreaderDetailMap) {
        // 未打印：系统未点击“打印”或者“批量打印”按钮
        // 部分打印：系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮（即分2床拉，第2床已经拉完点击保存时将打印状态重置为部分打印）
        // 全部打印：系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
        Map<Integer, List<InstructFormPrint>> integerListMap = new HashMap<>();
        if (finalInstructFormPrintMap.containsKey(instructFormAllocation.getId())) {
            integerListMap = finalInstructFormPrintMap.get(instructFormAllocation.getId()).stream().filter(m -> m.getPrintNumber() > 0).collect(Collectors.groupingBy(InstructFormPrint::getBedNumber));
        }

        // 判断是否多床 多床的情况下，需要判断每床下的菲票是否有打印记录
        List<Integer> bedNumList = new ArrayList<>();
        if (finalInstructSpreaderDetailMap.containsKey(instructFormAllocation.getId())) {
            List<InstructSpreaderDetail> instructSpreaderDetails = finalInstructSpreaderDetailMap.get(instructFormAllocation.getId());
            bedNumList = instructSpreaderDetails.stream().map(InstructSpreaderDetail::getBedNum).toList();
        }
        // 多床情况下，判断每床下的菲票是否有打印记录
        if (bedNumList.size() == integerListMap.keySet().size()) {
            //系统分好几床拉布，所有床都点击“打印”或者“批量打印”按钮
            // 更新全部打印状态
            instructFormAllocation.setTicketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue());
        } else if (bedNumList.size() > integerListMap.keySet().size() && integerListMap.keySet().size() > 0) {
            // 系统分好几床拉布，其中一床未点击“打印”或者“批量打印”按钮
            // 更新部分打印状态
            instructFormAllocation.setTicketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue());
        } else if (integerListMap.keySet().size() == 0) {
            instructFormAllocation.setTicketPrintStatus(TicketPrintStatus.UNPRINTED.getValue());
        }
    }


    private List<InstructFormAllocation> updateInstructFromAllStatus(InstructFormAllocation formAllocation, AtomicBoolean atomicBoolean) {
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());
        List<InstructFormAllocation> filterInstructFormAllocations = instructFormAllocations.stream().filter(f -> f.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())).toList();
        InstructFromAll instructFromAll = InstructFromAll.builder().build();
        instructFromAll.setId(formAllocation.getCropInstructFormAllId());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {
            //拉布任务部位为打印或者部位打印，因为已经删除过一个，所以就是部分打印
            instructFromAll.setTicketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue());
        } else if (instructFormAllocations.size() == filterInstructFormAllocations.size()) {
            //拉布任务全部为打印
            instructFromAll.setTicketPrintStatus(TicketPrintStatus.UNPRINTED.getValue());
        }
        boolean update = instructFromAllBiz.updateById(instructFromAll);
        if (!update) {
            atomicBoolean.set(false);
        }
        return instructFormAllocations;
    }

    private void updateCropInstructFormStatus(List<InstructFormAllocation> formAllocations, List<InstructFormAllocation> instructFormAllocations, AtomicBoolean atomicBoolean) {
        formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList().forEach(instructFormId -> {
            List<InstructFormAllocation> formAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(instructFormId).build());
            List<InstructFormAllocation> filterformAllocationList = instructFormAllocations.stream().filter(f -> f.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())).toList();
            CropInstructForm instructForm = CropInstructForm.builder().build();
            instructForm.setId(instructFormId);
            if (CollUtil.isNotEmpty(formAllocationList)) {
                //拉布任务部位为打印或者部位打印，因为已经删除过一个，所以就是部分打印
                instructForm.setTicketPrintStatus(TicketPrintStatus.PARTIAL_PRINTING.getValue());
            } else if (formAllocationList.size() == filterformAllocationList.size()) {
                //拉布任务全部为打印
                instructForm.setTicketPrintStatus(TicketPrintStatus.UNPRINTED.getValue());
            }
            boolean update1 = cropInstructFormBiz.updateById(instructForm);
            if (!update1) {
                atomicBoolean.set(false);
            }
        });
    }

    private void deleteInstructFormClothBind(DeleteInfoVo deleteInfoVo, List<InstructFormAllocation> formAllocations) {
        List<InstructFormClothBind> instructFormClothBinds = instructFormClothBindBiz.queryList(InstructFormClothBindQueryDto.builder().instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNumber(deleteInfoVo.getBedNum()).build());
        if (CollUtil.isNotEmpty(instructFormClothBinds)) {
            LambdaQueryWrapper<InstructFormClothBind> lambdaQueryWrappeClothBind = new LambdaQueryWrapper();
            lambdaQueryWrappeClothBind.in(InstructFormClothBind::getInstructFormId, formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
            lambdaQueryWrappeClothBind.eq(InstructFormClothBind::getBedNumber, deleteInfoVo.getBedNum());
            Boolean delbind = instructFormClothBindBiz.remove(lambdaQueryWrappeClothBind);
            if (!delbind) {
                throw new ServiceException("删除绑定失败");
            }
        }
    }

    private void deleteInstructBindDetail(DeleteInfoVo deleteInfoVo, List<InstructFormAllocation> formAllocations) {
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNum(deleteInfoVo.getBedNum()).build());
        if (CollectionUtil.isNotEmpty(instructBindDetailList)) {
            instructBindDetailList.forEach(instructBindDetail -> {
                LambdaQueryWrapper<InstructBindDetail> lambdaQueryWrapperInstructBindDetail = new LambdaQueryWrapper<>();
                lambdaQueryWrapperInstructBindDetail.eq(InstructBindDetail::getId, instructBindDetail.getId());
                boolean delbinddetail = instructBindDetailBiz.remove(lambdaQueryWrapperInstructBindDetail);
                if (!delbinddetail) {
                    throw new ServiceException("删除绑定详情失败");
                }
            });
            instructBindDetailList.stream().forEach(instructBindDetail -> {
                LambdaQueryWrapper<InstructBindDetailSerial> lambdaQueryWrapperInstructBindDetailSerial = new LambdaQueryWrapper<>();
                lambdaQueryWrapperInstructBindDetailSerial.in(InstructBindDetailSerial::getInstructFormId, formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
                lambdaQueryWrapperInstructBindDetailSerial.eq(InstructBindDetailSerial::getInstructBindDetailId, instructBindDetail.getId());
                boolean delbinddetailser = instructBindDetailSerialBiz.remove(lambdaQueryWrapperInstructBindDetailSerial);
                if (!delbinddetailser) {
                    throw new ServiceException("删除绑定详情序号失败");
                }
            });
        }
    }

    private void deleteInstructBind(DeleteInfoVo deleteInfoVo, List<InstructFormAllocation> formAllocations) {
        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).distinct().toList()).instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNum(deleteInfoVo.getBedNum()).build());
        if (CollectionUtil.isNotEmpty(instructBindList)) {
            LambdaQueryWrapper<InstructBind> lambdaQueryWrapperInstructBind = new LambdaQueryWrapper<>();
            lambdaQueryWrapperInstructBind.in(InstructBind::getInstructFormId, formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
            lambdaQueryWrapperInstructBind.eq(InstructBind::getBedNum, deleteInfoVo.getBedNum());
            boolean delbind = instructBindBiz.remove(lambdaQueryWrapperInstructBind);
            if (!delbind) {
                throw new ServiceException("删除绑定失败");
            }
        }
    }

    private void deleteInstructFormPrint(DeleteInfoVo deleteInfoVo, List<InstructFormAllocation> formAllocations) {
        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNumber(deleteInfoVo.getBedNum()).build());
        if (CollectionUtil.isNotEmpty(instructFormPrintList)) {
            //校验是否存在分包数据(如果已被分包不可删除)
            //分包统计数量
            Integer fbCount = reportRecordClient.count(ReportRecordQueryDto.builder().printIdList(instructFormPrintList.stream().map(InstructFormPrint::getId).collect(Collectors.toList())).build());
            if (fbCount > 0) {
                throw new ServiceException("当前菲票已被报工,不可删除");
            }

            LambdaQueryWrapper<InstructFormPrint> lambdaQueryWrapperInstructBind = new LambdaQueryWrapper<>();
            lambdaQueryWrapperInstructBind.in(InstructFormPrint::getInstructFormId, formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());
            lambdaQueryWrapperInstructBind.eq(InstructFormPrint::getBedNumber, deleteInfoVo.getBedNum());
            boolean delBatch = instructFormPrintBiz.remove(lambdaQueryWrapperInstructBind);
            if (!delBatch) {
                throw new ServiceException("删除菲票失败");
            }
        }
    }

    private CropInstructForm getInstructForm(DeleteInfoVo deleteInfoVo) {
        if (StrUtil.isBlank(deleteInfoVo.getCropInstructFormAllocationId())) {
            throw new ServiceException("裁剪任务分配主键为空");
        }

        //已停用的裁剪任务不可删除
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(deleteInfoVo.getInstructFormId());
        if (cropInstructForm.getStopUseStatus()) {
            throw new ServiceException("裁剪计划已被更新,裁剪任务已停用不可删除菲票");
        }
        return cropInstructForm;
    }

    /**
     * 删除消息列表
     *
     * @param instructFormIdList 指令表单id列表
     * @author lifuhao
     * @date 2024/11/20 11:18:17
     */
    private void deleteMessageList(List<String> instructFormIdList, List<InstructFormAllocation> instructFormAllocationList) {
        Map<String, List<InstructFormAllocation>> instructFormIdAllocationGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormAllocationList)) {
            instructFormIdAllocationGroup = instructFormAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId));
        }
        List<MessageViewDto> updateMessageList = new ArrayList<>();
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        for (CropInstructForm cropInstructForm : cropInstructForms) {
            // 查询条件
            JSONObject params = new JSONObject();
            if (instructFormIdAllocationGroup.containsKey(cropInstructForm.getId())) {
                List<InstructFormAllocation> allocationList = instructFormIdAllocationGroup.get(cropInstructForm.getId());
                params.put("spreaderId", allocationList.get(0).getSpreaderId());
            }
            params.put("modelCode", cropInstructForm.getModelCode());
            params.put("articleNo", cropInstructForm.getArticleNo());
            params.put("flowingId", cropInstructForm.getFlowingId());

            List<MessageViewDto> messageViewDtos = messageClient.queryList(MessageQueryDto.builder().recipient(LoginHelper.getUserId()).selectParams(params.toJSONString()).build());
            if (CollUtil.isEmpty(messageViewDtos)) {
                continue;
            }
            updateMessageList.addAll(messageViewDtos);
        }
        if (CollUtil.isNotEmpty(updateMessageList)) {
            messageClient.deleteMessage(updateMessageList);
        }
    }


}
