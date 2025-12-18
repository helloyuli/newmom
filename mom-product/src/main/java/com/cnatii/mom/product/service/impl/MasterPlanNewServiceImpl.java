package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.ProduceMasterPlanStatus;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.product.biz.MasterPlanBiz;
import com.cnatii.mom.product.entity.MasterPlan;
import com.cnatii.mom.product.service.MasterPlanNewService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 主计划服务接口   实现类
 *
 * @author WangY
 * @date 2024/12/10
 */
@Service
public class MasterPlanNewServiceImpl implements MasterPlanNewService {

    @Resource
    private MasterPlanBiz biz;

    @Resource
    private YieldDayClient yieldDayClient;

    /**
     * 更新主计划
     * 理解代码建议配合案例食用：
     * 主计划中，选中班组并点击“更新计划”按钮，执行当前班组的更新计划，仅对未完成、未锁定的计划生效；
     * 1、 点击更新后，目标产量变更为上一工作日产量。
     * 2、 计划生产天数=已生产天数+剩余数量/上一工作日产量；
     * 3、 计划下线日期=计划上线日期+计划生产天数（注以上为对应班组对应生产款）
     *  例子  款A  款B  款C
     * A:分配数-4800、 计划数600  计划上线日期12月7日  计划生产天数8天 计划下线-12月14日
     * B:分配数-2000、计划数600、计划上线12月15日、计划生产天数3.33天、计划下线12月18日
     * C:分配数-1200、计划数500、计划上线12月18日、计划生产天数2.4天、计划下线12月20日
     *  A款已生产1100件、昨日产量1100件计划变更
     * 分配数：4800、计划数1100、剩余数量3700、计划上线日期12月7日，计划生产天数=1+3.36=4.36天
     * 计划下线=12月21日
     * B款计划上线变更为12月21日，12月21日目标数为（1-0.36）*600=384件
     * 计划生产天数=1+（2000-384）/600=3.69天，计划下线：12月24日
     * C款同步上提
     * @param addDto 修改数据
     */
    @Override
    public void updateMasterPlanNew(MasterPlanAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getIdList())) {
            throw new CheckedException("请选择要更新的数据");
        }
        //1. 获取当前数据
        List<MasterPlan> masterPlan = biz.queryList(MasterPlanQueryDto.builder().idList(addDto.getIdList()).build());
        if (CollUtil.isEmpty(masterPlan)) {
            throw new CheckedException("当前勾选的主数据异常");
        }
        //获取产线列表
        List<String> lineIdList = masterPlan.stream().map(MasterPlan::getHangerLineId).distinct().toList();
        //2. 获得参数中没有锁定，没有完成的计划
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder()
                .hangerLineIdList(lineIdList)
                .nePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode())
                .lockState(BooleanEnum.NO.getIntCode()).build());
        if (CollUtil.isEmpty(masterPlans)) {
            throw new CheckedException("没有可以更新的主计划");
        }
        //2.1 获取各个主计划的昨日产量
        List<String> modelCodeList = masterPlans.stream().map(MasterPlan::getModelCode).distinct().toList();
        List<YieldDayViewDto> yieldList = yieldDayClient.queryDayNumAndModelByDay(YieldDayQueryDto.builder().eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode())
                .modelCodeList(modelCodeList).lineIdList(lineIdList).build());
        Map<String, List<YieldDayViewDto>> yieldMap = null;
        if (CollUtil.isNotEmpty(yieldList)) {
            yieldMap = yieldList.stream().collect(Collectors.groupingBy(i->i.getLineId() + i.getModelCode()));
        }
        Map<String, List<YieldDayViewDto>> finalYieldMap = yieldMap;
        List<MasterPlan> updateList = new ArrayList<>();
        masterPlans.stream().collect(Collectors.groupingBy(MasterPlan::getHangerLineId)).forEach((lineId, tmpList)->{
            //3.查询出原数据，排序，并更新数据
            tmpList.sort(Comparator.comparing(MasterPlan::getSortNum));
            BigDecimal floatNum = BigDecimal.ZERO;
            LocalDate downDate = LocalDate.now();
            for (int i = 0; i < tmpList.size(); i++) {
                //当前对象
                MasterPlan tmpPlan = tmpList.get(i);
                //上一个工作日的产量
                int yesterdayYield = 0;
                //目标量
                Integer targetNum = 0;
                //之前的累计产量
                Integer beforeYield = 0;
                //已生产天数
                long alreadyYieldDay = 0L;
                if (CollUtil.isNotEmpty(finalYieldMap) && finalYieldMap.containsKey(tmpPlan.getHangerLineId() + tmpPlan.getModelCode()) && i == 0) {
                    List<YieldDayViewDto> tmpYield = finalYieldMap.get(tmpPlan.getHangerLineId() + tmpPlan.getModelCode());
                    yesterdayYield = tmpYield.stream().filter(j -> j.getDayDate().equals(LocalDate.now().plusDays(1))).mapToInt(YieldDayViewDto::getDayNum).sum();
                    beforeYield = tmpYield.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                    alreadyYieldDay = tmpYield.stream().map(YieldDayViewDto::getDayDate).count();
                    if (yesterdayYield != 0) {
                        targetNum = yesterdayYield;
                    }else {
                        targetNum = tmpPlan.getAfterPlanTargetNum();
                    }
                }else {
                    targetNum = tmpPlan.getAfterPlanTargetNum();
                }
//            if (i > 0) {
//                yesterdayYield = tmpPlan.getAfterPlanTargetNum();
//            }
                tmpPlan.setAfterPlanTargetNum(targetNum);
                //剩余数量(分配数量-累计产量)
                Integer remainNum = tmpPlan.getAllocationNum() - beforeYield;
                //计划生产天数
                BigDecimal planProductDay = BigDecimal.ZERO;
                if (i == 0) {
                    planProductDay = NumberUtil.add(NumberUtil.div(remainNum, targetNum, 2, RoundingMode.HALF_UP), alreadyYieldDay);
                    tmpPlan.setAfterPlanTargetNum(targetNum);
                }else {
                    //写入上一个计划下线时间为下一的计划上线时间
                    tmpPlan.setPlanLaunchDate(downDate);
                    BigDecimal connectDayTargetNum = NumberUtil.mul(NumberUtil.sub(1, floatNum), targetNum);
                    tmpPlan.setAfterPlanTargetNum(connectDayTargetNum.setScale(0, RoundingMode.HALF_UP).intValue());
                    remainNum = tmpPlan.getAllocationNum() - connectDayTargetNum.setScale(0, RoundingMode.HALF_UP).intValue();
                    planProductDay = NumberUtil.add(NumberUtil.div(remainNum, targetNum, 2, RoundingMode.HALF_UP), 1);
                }
                tmpPlan.setProductDay(planProductDay);
                BigDecimal days = planProductDay.setScale(0, RoundingMode.DOWN);
                //计划下线日期
                downDate = tmpPlan.getPlanLaunchDate().plusDays(days.intValue());
                tmpPlan.setPlanOfflineDate(downDate);
                //小数部分
                floatNum = planProductDay.subtract(days);
                updateList.add(tmpPlan);
            }

        });
        //4. 更新数据
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }


    }

    /**
     * 更新主计划排序
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void updateMasterPlanSort(MasterPlanModifyDto modifyDto) {
        //1. 获取当前数据
        MasterPlan masterPlan = biz.queryById(modifyDto.getId());
        if (masterPlan == null) {
            throw new CheckedException("当前勾选的主数据异常");
        }
        //2. 获得参数中没有锁定，没有完成的计划
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().hangerLineId(masterPlan.getHangerLineId())
                .nePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode()).neId(masterPlan.getId())
                .lockState(BooleanEnum.NO.getIntCode()).build());
        //3. 遍历，大于当前排序的，+1
        List<MasterPlan> updateList = new ArrayList<>();
        List<MasterPlan> repeatSort = masterPlans.stream().filter(i -> i.getSortNum().equals(modifyDto.getSortNum())).toList();
        if (CollUtil.isNotEmpty(masterPlans) && CollUtil.isNotEmpty(repeatSort)) {
            for (MasterPlan plan : masterPlans) {
                if (plan.getSortNum() != null && plan.getSortNum() >= modifyDto.getSortNum()) {
                    plan.setSortNum(plan.getSortNum() + 1);
                    updateList.add(plan);
                }
            }
        }
        //4. 修改当前排序放入列表批量更新
        masterPlan.setSortNum(modifyDto.getSortNum());
        updateList.add(masterPlan);
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
    }

    /**
     * 更新锁状态
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void updateLockStatus(MasterPlanModifyDto modifyDto) {
        //1. 获取当前数据
        MasterPlan masterPlan = biz.queryById(modifyDto.getId());
        if (masterPlan == null) {
            throw new CheckedException("当前勾选的主数据异常");
        }
        //2. 获得参数中没有完成的计划
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().hangerLineId(masterPlan.getHangerLineId())
                .nePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode()).neId(masterPlan.getId()).build());
        masterPlans.sort(Comparator.comparing(MasterPlan::getSortNum));
        List<MasterPlan> updateList = new ArrayList<>();
        masterPlan.setLockState(modifyDto.getLockState());
        updateList.add(masterPlan);
        for (MasterPlan plan : masterPlans) {
            //锁定
            if (BooleanEnum.YES.getIntCode().equals(modifyDto.getLockState())) {
                if (masterPlan.getSortNum() < plan.getSortNum() && BooleanEnum.NO.getIntCode().equals(plan.getLockState())) {
                    plan.setLockState(modifyDto.getLockState());
                    updateList.add(plan);
                }
            }
            //解锁
            if (BooleanEnum.NO.getIntCode().equals(modifyDto.getLockState())) {
                if (masterPlan.getSortNum() > plan.getSortNum() && BooleanEnum.YES.getIntCode().equals(plan.getLockState())) {
                    plan.setLockState(modifyDto.getLockState());
                    updateList.add(plan);
                }
            }

        }
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
    }
}
