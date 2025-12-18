package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataReceiveWarehouseClient;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.SchedulingLineDateViewDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.WaitOrderPoolItemMapper;
import com.cnatii.mom.product.service.WaitOrderPoolService;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMasterPlanExportVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolItemGetVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 待排产订单池主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class WaitOrderPoolServiceImpl implements WaitOrderPoolService {


    private final OrderBiz orderBiz;
    private final OrderDetailsBiz orderDetailsBiz;
    private final ModelBiz modelBiz;
    private final WaitOrderPoolItemBiz waitOrderPoolItemBiz;
    private final WaitOrderPoolBiz waitOrderPoolBiz;

    private final SchedulingProductionBiz schedulingProductionBiz;
    private final DataReceiveWarehouseClient dataReceiveWarehouseClient;

    //    private final SchedulingLineDateBiz schedulingLineDateBiz;
    private final SchedulingWeightBiz schedulingWeightBiz;

    private final MasterPlanBiz masterPlanBiz;
    private final MasterPlanItemBiz masterPlanItemBiz;

    private final TeamPositioningBiz teamPositioningBiz;
    private final OrderEfficiencyBiz orderEfficiencyBiz;


    private final HangerLineClient hangerLineClient;
    private final ModelAnalysisProcessBiz modelAnalysisProcessBiz;
    private final ModelAnalysisBiz modelAnalysisBiz;

    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    public Boolean syncWaitOrderPool(WaitOrderPoolQueryDto poolQueryDto) {

        ModelQueryDto queryDto = ModelQueryDto.builder().quarterDictionaryDetailCode(poolQueryDto.getEqQuarterDictionaryDetailCode()).idList(poolQueryDto.getModelIdList()).id(poolQueryDto.getModelId()).build();

        //对应款式
        List<Model> models = modelBiz.queryList(queryDto);
        if (CollUtil.isEmpty(models)) {
            return Boolean.FALSE;
        }

        if (models.size() > 50) {
            models = models.subList(0, 50);
        }
        Map<String, Model> modelIdToMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        List<String> modelIdList = models.stream().map(Model::getId).toList();
        //对应订单
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().styleIdList(modelIdList).build());
        Map<String, List<Order>> styleIdGroup = orderList.stream().collect(Collectors.groupingBy(Order::getStyleId));


        //同步待排订单池数据处理
        syncWaitOrderPoolHandle(modelIdToMap, orderList, styleIdGroup);


        return Boolean.TRUE;
    }


    /**
     * 销售订单写入待排订单池表
     *
     * @param orderIdList
     * @return
     */
    @Override
    public boolean syncWaitOrderPoolByOrderIdList(List<String> orderIdList) {


        //查询同步订单数据
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
        Map<String, List<Order>> styleIdGroup = orderList.stream().collect(Collectors.groupingBy(Order::getStyleId));

        //查询款式数据
        List<String> modelIdList = orderList.stream().map(Order::getStyleId).distinct().toList();
        ModelQueryDto queryDto = ModelQueryDto.builder().idList(modelIdList).build();
        //对应款式
        List<Model> models = modelBiz.queryList(queryDto);
        Map<String, Model> modelIdToMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));

        //同步待排订单池数据处理
        syncWaitOrderPoolHandle(modelIdToMap, orderList, styleIdGroup);

        return true;
    }


    /**
     * 待排订单池
     *
     * @param poolQueryDto
     * @return
     */
    @Override
    public List<WaitOrderPoolItemGetVo> waitOrderPoolList(WaitOrderPoolQueryDto poolQueryDto) {
        if (StrUtil.isBlank(poolQueryDto.getQuarterDictionaryDetailCode()) || StrUtil.isBlank(poolQueryDto.getBrandId())) {
            throw new CheckedException("季度和品牌查询条件必填");
        }
        //排查未绑定、已完成的计划
        poolQueryDto.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());
        if (poolQueryDto.getProduceStatus() == null) {
            //默认查询待排数据
            poolQueryDto.setProduceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode());
        }
        List<WaitOrderPool> waitOrderPools = waitOrderPoolBiz.queryList(poolQueryDto);
        if (CollUtil.isEmpty(waitOrderPools)) {

            long count = waitOrderPoolBiz.count();
            if (count == 0) {
                //一条数据都没有,初始化数据()
                syncWaitOrderPool(WaitOrderPoolQueryDto.builder().eqQuarterDictionaryDetailCode("24Q4").build());
            }

            return Collections.emptyList();
        }
        List<String> waitOrderPoolIdList = waitOrderPools.stream().map(WaitOrderPool::getId).toList();
        //按照最后绑定数据来查
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build());
        List<WaitOrderPoolItemGetVo> voList = WaitOrderPoolItemMapper.INSTANCE.entityList2VoList(waitOrderPoolItems);


        //按照对应的数据分组
        LinkedHashMap<String, List<WaitOrderPoolItemGetVo>> waitOrderPoolIdGroup = voList.stream().collect(Collectors.groupingBy(WaitOrderPoolItemGetVo::getWaitOrderPoolId, LinkedHashMap::new, Collectors.toList()));


        List<WaitOrderPoolItemGetVo> poolItemGetVos = new ArrayList<>(voList.size());
        for (WaitOrderPool waitOrderPool : waitOrderPools) {
            //待排产明细
            List<WaitOrderPoolItemGetVo> itemGetVos = waitOrderPoolIdGroup.get(waitOrderPool.getId());
            if (CollUtil.isEmpty(itemGetVos)) {
                continue;
            }

            itemGetVos.forEach(f -> {
                //因为涉及合并、绑定的数据(diaper主数据显示需要重新赋值)
                f.setModelCode(waitOrderPool.getModelCode());
                f.setModelId(waitOrderPool.getModelId());
                f.setStyleClassifyId(waitOrderPool.getStyleClassifyId());
                f.setStyleClassifyName(waitOrderPool.getStyleClassifyName());
                f.setBrandId(waitOrderPool.getBrandId());
                f.setBrandName(waitOrderPool.getBrandName());
                f.setQuarterDictionaryDetailCode(waitOrderPool.getQuarterDictionaryDetailCode());
                f.setQuarterDictionaryDetailName(waitOrderPool.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailCode(waitOrderPool.getStageDictionaryDetailCode());
                f.setStageDictionaryDetailName(waitOrderPool.getStageDictionaryDetailName());
                f.setSah(waitOrderPool.getSah());
                f.setTotalOrderNum(waitOrderPool.getTotalOrderNum());
            });

            poolItemGetVos.addAll(itemGetVos);


            int rowSpanSize = itemGetVos.size();
            //按钮状态(前端要根据这些状态展示不同按钮的数据)
            int btn = ProduceBtnStatusEnum.ZERO.getCode();
   /*         if (waitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.COMPLETE.getCode())
                    || waitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.EXECUTE.getCode())){
                //已完成、执行中 直接不显示按钮
            }else*/
            if (("预下单".equals(waitOrderPool.getStageDictionaryDetailCode())
                    || "预下单".equals(waitOrderPool.getStageDictionaryDetailName()))) {
                // 预下单暂时没有,后续才会有的
                //预下单 相关的状态
                btn = getBtn(rowSpanSize);
            } else if (rowSpanSize == 1) {
                btn = getBtn(waitOrderPool, btn);

            } else if (rowSpanSize > 1) {
                btn = getBtn2(waitOrderPool, btn);
            }


            //列表显示阶段汇总
            String stageDictionaryDetailNameJoint = getStageDictionaryDetailNameJoint(waitOrderPool);


            //遍历所有赋值
            if (itemGetVos.size() > 1) {
                int finalBtn = btn;
                String finalStageDictionaryDetailNameJoint = stageDictionaryDetailNameJoint;
                itemGetVos.forEach(f -> {
                    f.setQuarterDictionaryDetailName_cellConfig(getCellConfig(0));
                    f.setBrandName_cellConfig(getCellConfig(0));
                    f.setModelCode_cellConfig(getCellConfig(0));
                    f.setStyleClassifyName_cellConfig(getCellConfig(0));
                    f.setStageDictionaryDetailName_cellConfig(getCellConfig(0));
                    f.setSah_cellConfig(getCellConfig(0));
                    f.setStageDictionaryDetailName_cellConfig(getCellConfig(0));
                    f.setTotalOrderNum_cellConfig(getCellConfig(0));
                    f.setBtn_cellConfig(getCellConfig(0));
                    f.setRowSelection_cellConfig(getCellConfig(0));

                    //只是给前端做一个展示作用的,没有其他用意
                    f.setStageDictionaryDetailName(finalStageDictionaryDetailNameJoint);
                    f.setStageDictionaryDetailNameJoint(finalStageDictionaryDetailNameJoint);
                    f.setStageDictionaryDetailNameJoint_cellConfig(getCellConfig(0));

                    f.setBtnsStatus(finalBtn);
                });
            }
            //第一行合并行数
            WaitOrderPoolItemGetVo orderPoolItemGetVo = itemGetVos.iterator().next();
            orderPoolItemGetVo.setQuarterDictionaryDetailName_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setBrandName_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setModelCode_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setStageDictionaryDetailName_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setSah_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setStageDictionaryDetailName_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setTotalOrderNum_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setBtn_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setRowSelection_cellConfig(getCellConfig(rowSpanSize));
            orderPoolItemGetVo.setStyleClassifyName_cellConfig(getCellConfig(rowSpanSize));

            //列表显示
            orderPoolItemGetVo.setStageDictionaryDetailNameJoint(stageDictionaryDetailNameJoint);
            orderPoolItemGetVo.setStageDictionaryDetailNameJoint_cellConfig(getCellConfig(rowSpanSize));

            orderPoolItemGetVo.setBtnsStatus(btn);

        }
        return poolItemGetVos;
    }

    private String getStageDictionaryDetailNameJoint(WaitOrderPool waitOrderPool) {
        String stageDictionaryDetailNameJoint = waitOrderPool.getStageDictionaryDetailName();
        //预下单绑定
        if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId())) {
            WaitOrderPool waitOrderPool1 = waitOrderPoolBiz.queryById(waitOrderPool.getBindWaitOrderPoolId());
            stageDictionaryDetailNameJoint = stageDictionaryDetailNameJoint + "/" + waitOrderPool1.getStageDictionaryDetailName();
        }
        //合并
        if (StrUtil.isNotBlank(waitOrderPool.getStageDictionaryDetailNameJoint())) {
            stageDictionaryDetailNameJoint = stageDictionaryDetailNameJoint + "/" + waitOrderPool.getStageDictionaryDetailNameJoint();
        }
        return stageDictionaryDetailNameJoint;
    }

    private int getBtn2(WaitOrderPool waitOrderPool, int btn) {
        if (StrUtil.isBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //没有绑定订单、没有合并订单
            btn = ProduceBtnStatusEnum.FOUR.getCode();
        } else if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //有绑定订单、没有合并订单
            btn = ProduceBtnStatusEnum.SEVEN.getCode();
        } else if (StrUtil.isBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isNotBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //没有绑定订单、有合并订单只显示合并按钮
            btn = ProduceBtnStatusEnum.EIGHT.getCode();
        } else if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isNotBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //有绑定订单、有合并订单
            btn = ProduceBtnStatusEnum.TEN.getCode();
        }
        return btn;
    }

    private int getBtn(WaitOrderPool waitOrderPool, int btn) {
        if (StrUtil.isBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //没有绑定订单、没有合并订单
            btn = ProduceBtnStatusEnum.THREE.getCode();
        } else if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //有绑定订单、没有合并订单
            btn = ProduceBtnStatusEnum.FIVE.getCode();
        } else if (StrUtil.isBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isNotBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //没有绑定订单、有合并订单
            btn = ProduceBtnStatusEnum.SIX.getCode();
        } else if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId()) && StrUtil.isNotBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            //有绑定订单、有合并订单
            btn = ProduceBtnStatusEnum.NINE.getCode();
        }
        return btn;
    }

    private int getBtn(int rowSpanSize) {
        int btn;
        if (rowSpanSize == 1) {
            btn = ProduceBtnStatusEnum.ONE.getCode();
        } else {
            btn = ProduceBtnStatusEnum.TWO.getCode();
        }
        return btn;
    }


    /**
     * 绑定订单查询可绑定的数据(待排查、计划中)
     *
     * @param poolQueryDto
     * @return
     */
    @Override
    public List<WaitOrderPool> queryOrderApproveBindList(WaitOrderPoolQueryDto poolQueryDto) {


        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(poolQueryDto.getWaitOrderPoolId());
        if (ObjectUtil.isEmpty(waitOrderPool)) {
            throw new ServiceException("当前行的待排订单主数据查询不到");
        }

        WaitOrderPoolQueryDto queryDto = WaitOrderPoolQueryDto.builder().build();
        queryDto.setId(null);
        queryDto.setNeId(poolQueryDto.getWaitOrderPoolId());
        //绑定只能绑定对应的数据
//        poolQueryDto.setBrandId(waitOrderPool.getBrandId());
        queryDto.setModelCode(waitOrderPool.getModelCode());
//        poolQueryDto.setStageDictionaryDetailCode(waitOrderPool.getStageDictionaryDetailCode());
        queryDto.setStyleClassifyId(waitOrderPool.getStyleClassifyId());
        queryDto.setQuarterDictionaryDetailCode(waitOrderPool.getQuarterDictionaryDetailCode());

        //绑定列表不查询已完成的(已完成不查看、已绑定不查看)
//        poolQueryDto.setNeProduceStatus(ProduceWaitOrderStatus.COMPLETE.getCode());
        queryDto.setProduceStatusList(Arrays.asList(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode(), ProduceWaitOrderStatus.PLANNED.getCode()));
//        poolQueryDto.setNeProduceStatus(ProduceBindStatus.BIND.getCode());
        queryDto.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());

        return waitOrderPoolBiz.queryList(queryDto);

    }


    /**
     * 待排订单池预下单与其他订单绑定
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean bindOrderPool(WaitOrderPoolModifyDto modifyDto) {

        if (CollUtil.isEmpty(modifyDto.getBindWaitOrderPoolIdList())) {
            throw new ServiceException("绑定的数据id为空");
        }
        //其他选择被绑定数据
        String selectBindWaitOrderPoolId = modifyDto.getBindWaitOrderPoolIdList().iterator().next();
        //预下单绑定
        String waitOrderPoolId = modifyDto.getWaitOrderPoolId();

        //查询当前阶段是否是预下单
        WaitOrderPool orderPool = waitOrderPoolBiz.queryById(waitOrderPoolId);
        if (!"预下单".equals(orderPool.getStageDictionaryDetailName())) {
            throw new ServiceException("非预下单不可绑定其他数据");
        }
        orderPool.setBindStatus(ProduceBindStatus.BIND.getCode());
        waitOrderPoolBiz.updateById(orderPool);


        WaitOrderPool selectBindWaitOrderPool = waitOrderPoolBiz.queryById(selectBindWaitOrderPoolId);
        selectBindWaitOrderPool.setBindWaitOrderPoolId(waitOrderPoolId);
//        selectBindWaitOrderPool.setBindStatus(ProduceBindStatus.BIND_OTHER.getCode());


        //修改绑定状态
        WaitOrderPool updateOrderPool = WaitOrderPool.builder().id(waitOrderPoolId).bindStatus(ProduceBindStatus.BIND.getCode()).build();
        waitOrderPoolBiz.updateById(updateOrderPool);

        //预下单为待排\计划中
        if (orderPool.getProduceStatus().equals(ProduceWaitOrderStatus.PLANNED.getCode())) {

            //将计划中的预下单数据暂停使用
            List<MasterPlan> masterPlans = masterPlanBiz.queryList(MasterPlanQueryDto.builder().useState(BooleanEnum.NO.getCode().intValue()).waitOrderPoolId(waitOrderPoolId).build());
            List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().useState(BooleanEnum.NO.getCode().intValue()).waitOrderPoolId(waitOrderPoolId).build());
            masterPlans.forEach(f -> f.setUseState(BooleanEnum.YES.getCode().intValue()));
            masterPlanItems.forEach(f -> f.setUseState(BooleanEnum.YES.getCode().intValue()));
            masterPlanBiz.updateBatchById(masterPlans);
            masterPlanItemBiz.updateBatchById(masterPlanItems);

        } else if (orderPool.getProduceStatus().equals(ProduceWaitOrderStatus.EXECUTE.getCode())) {

            //查询预下单的数据
            List<WaitOrderPoolItem> orderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(waitOrderPoolId).build());
            //查询选择绑定的数据
            List<WaitOrderPoolItem> selectBindOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(selectBindWaitOrderPoolId).build());

            //查询预下单订单-货号数量（需要排除的订单数量）
            List<String> orderIdList = orderPoolItems.stream().map(WaitOrderPoolItem::getOrderId).toList();
            List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
            //处理货号订单数量
            HashMap<String, Long> orderArticleNoNum = new HashMap<>();
            orderDetails.forEach(f -> {
                orderArticleNoNum.merge(f.getArticleNo(), f.getNumber(), Long::sum);
            });

            //查询其他阶段订单-货号数量
            Map<String, HashMap<String, Long>> orderArticleNoNumMap = new HashMap<>();
            List<String> selectBindorderIdList = selectBindOrderPoolItems.stream().map(WaitOrderPoolItem::getOrderId).toList();
            List<OrderDetails> selectBindorderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(selectBindorderIdList).build());
            Map<String, List<OrderDetails>> listMap = selectBindorderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
            for (Map.Entry<String, List<OrderDetails>> entry : listMap.entrySet()) {
                HashMap<String, Long> articleNoNumMap = new HashMap<>();
                List<OrderDetails> orderDetailsList = entry.getValue();
                orderDetailsList.forEach(f -> {
                    articleNoNumMap.merge(f.getArticleNo(), f.getNumber(), Long::sum);
                });
                orderArticleNoNumMap.put(entry.getKey(), articleNoNumMap);
            }


            //遍历需合并的数据
            for (WaitOrderPoolItem selectBindOrderPoolItem : selectBindOrderPoolItems) {
                String orderId = selectBindOrderPoolItem.getOrderId();
                HashMap<String, Long> articleNoNumMap = orderArticleNoNumMap.get(orderId);
                long subTotalNum = 0;
                for (Map.Entry<String, Long> entry : articleNoNumMap.entrySet()) {

                    String articleNo = entry.getKey();
                    Long num = entry.getValue();


                    Long orderNum = orderArticleNoNum.get(articleNo);
                    //如果没这个货号直接返回
                    if (orderNum == null) {
                        continue;
                    }

                    if (num >= orderNum) {
                        //如果当前货号的订单大于预下单的货号数量，归为0
                        subTotalNum = subTotalNum + orderNum;
                        orderArticleNoNum.remove(articleNo);

                    } else {
                        //如果当前货号的订单小于预下单的货号数量，归为0
                        subTotalNum = subTotalNum + num;

                        orderArticleNoNum.put(articleNo, orderNum - num);
                    }

                }
                //从新处理 预下单已排数量
                selectBindOrderPoolItem.setOrderNum(selectBindOrderPoolItem.getOrderNum() - (int) subTotalNum);
                selectBindOrderPoolItem.setBudgetOrderNum((int) subTotalNum);

            }

            waitOrderPoolItemBiz.updateBatchById(selectBindOrderPoolItems);

            //待排数据直接更新(预下单已排)
            if (selectBindWaitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.PLANNED.getCode())) {
                // 计划中（需要减少待排订单、主计划的订单、以及已排订单）


            }

        } else if (orderPool.getProduceStatus().equals(ProduceWaitOrderStatus.COMPLETE.getCode())) {
            throw new ServiceException("已完成不可绑定");
        }

        //更新待排的其他阶段数据
        return waitOrderPoolBiz.updateById(selectBindWaitOrderPool);
    }

    /**
     * 查询合并订单池绑定列表
     *
     * @param poolQueryDto 池查询dto
     * @return {@link PageInfo }<{@link WaitOrderPoolViewDto }>
     * @author lifuhao
     * @date 2024/05/27 10:11:14
     */
    @Override
    public List<WaitOrderPool> queryMergeOrderPoolBindList(WaitOrderPoolQueryDto poolQueryDto) {
        //合并订单查询条件
        //1、合并场景：
        //
        //        当同一款号、季度，不同阶段的订单合并生产，状态仅限待排订单和未锁定计划中订单；
        //
        //        当同一款，不同发单商下单，提供不同款号，实际生产中视为一个款合并生产；
        //
        //2、绑定时，仅将同品名、品牌、季度、SAH 的进行合并生产；
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(poolQueryDto.getWaitOrderPoolId());

        WaitOrderPoolQueryDto queryDto = WaitOrderPoolQueryDto.builder().build();
        //合并只能合并对应的数据
        queryDto.setBrandId(waitOrderPool.getBrandId());
        queryDto.setSah(waitOrderPool.getSah());
        queryDto.setStyleClassifyId(waitOrderPool.getStyleClassifyId());
        queryDto.setQuarterDictionaryDetailCode(waitOrderPool.getQuarterDictionaryDetailCode());

        //合并列表不查询已完成的(只查询待排的订单供合并、已绑定不查看)
        queryDto.setProduceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode());
        //只查询未绑定的数据
        queryDto.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());
        queryDto.setNeId(poolQueryDto.getWaitOrderPoolId());
        queryDto.setId(null);

        List<WaitOrderPool> waitOrderPools = waitOrderPoolBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(waitOrderPools)) {
            return waitOrderPools.stream().filter(f -> !f.getStageDictionaryDetailName().equals("预下单")).toList();
        }

        return waitOrderPools;
    }


    /**
     * 解除绑定
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean secureBindOrderPool(WaitOrderPoolModifyDto modifyDto) {

        //查询当前数据出来
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(modifyDto.getWaitOrderPoolId());
        //后续可能需要考虑合并的问题
        waitOrderPool.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());

        //更改绑定的状态
        String bindWaitOrderPoolId = waitOrderPool.getBindWaitOrderPoolId();
        waitOrderPool.setBindWaitOrderPoolId("");

        //更新被绑定数据的状态
        WaitOrderPool bindWaitOrderPool = waitOrderPoolBiz.queryById(bindWaitOrderPoolId);
        bindWaitOrderPool.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());
        waitOrderPoolBiz.updateById(bindWaitOrderPool);

        if (bindWaitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.PLANNED.getCode())) {

            //将主计划中的预下单数据恢复正常
            List<MasterPlan> masterPlans = masterPlanBiz.queryList(MasterPlanQueryDto.builder().useState(BooleanEnum.YES.getCode().intValue()).waitOrderPoolId(bindWaitOrderPoolId).build());
            List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().useState(BooleanEnum.YES.getCode().intValue()).waitOrderPoolId(bindWaitOrderPoolId).build());
            masterPlans.forEach(f -> f.setUseState(BooleanEnum.NO.getCode().intValue()));
            masterPlanItems.forEach(f -> f.setUseState(BooleanEnum.NO.getCode().intValue()));
            masterPlanBiz.updateBatchById(masterPlans);
            masterPlanItemBiz.updateBatchById(masterPlanItems);


        } else if (bindWaitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.EXECUTE.getCode())) {
            //如果预下单是执行中的状态，需要将 待排订单的已排数据恢复
            //预下单已排数据需要回滚
            List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(modifyDto.getWaitOrderPoolId()).build());
            waitOrderPoolItems.forEach(f -> f.setOrderNum(f.getOrderNum() + f.getBudgetOrderNum()));
            waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);

            if (waitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.PLANNED.getCode())) {
                //如果是计划中，需要将主计划的预下单已排数据也回滚

            }
        }


        //更新合并主数据
        return waitOrderPoolBiz.updateById(waitOrderPool);
    }

    /**
     * 解除合并订单
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean secureMergeOrderPool(WaitOrderPoolModifyDto modifyDto) {

        //选择拆分的合并订单数据

        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(modifyDto.getWaitOrderPoolId());
        if (!waitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())) {
            throw new ServiceException("只有待排计划才可以解除合并");
        }

        //原有合并的全部数据(拆分出来过滤选择的拆分)
        String beforeWaitOrderPoolIdJoint = waitOrderPool.getWaitOrderPoolIdJoint();
        List<String> afterWaitOrderPoolIdList = Arrays.stream(beforeWaitOrderPoolIdJoint.split(",")).toList();


        //更新拆分出来的的订单数据

        //更新之后，将原有的待排明细的  待排订单主键恢复
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolMergeIdList(afterWaitOrderPoolIdList).build());
        waitOrderPoolItems.forEach(f -> {
            f.setWaitOrderPoolId(f.getWaitOrderPoolMergeId());
            f.setWaitOrderPoolMergeId("");
        });
        boolean updateItemFlg = waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);

        //合并总数更改
        int mergeOrderSum = waitOrderPoolItems.stream().mapToInt(WaitOrderPoolItem::getOrderNum).sum();
        waitOrderPool.setTotalOrderNum(waitOrderPool.getTotalOrderNum() - mergeOrderSum);
        //解除合并全部解除
        waitOrderPool.setWaitOrderPoolIdJoint("");
        waitOrderPool.setStageDictionaryDetailNameJoint("");
        boolean updateFlg = waitOrderPoolBiz.updateById(waitOrderPool);


        //更新被合并的订单状态
        List<WaitOrderPool> waitOrderPools = afterWaitOrderPoolIdList.stream().map(m -> WaitOrderPool.builder().id(m).bindStatus(ProduceBindStatus.NOT_BIND.getCode()).build()).toList();
        boolean updateBatchFlg = waitOrderPoolBiz.updateBatchById(waitOrderPools);

        return updateFlg && updateItemFlg && updateBatchFlg;
    }

    /**
     * 合并待排订单
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean mergeOrderPool(WaitOrderPoolModifyDto modifyDto) {
        //校验合并数据
        if (CollUtil.isEmpty(modifyDto.getMergeWaitOrderPoolIdList())) {
            throw new ServiceException("待合并的订单池id为空");
        }
        List<WaitOrderPool> waitOrderPools = waitOrderPoolBiz.queryList(WaitOrderPoolQueryDto.builder().idList(modifyDto.getMergeWaitOrderPoolIdList()).build());
        if (CollUtil.isEmpty(waitOrderPools)) {
            throw new ServiceException("待合并的订单池不存在");
        }

        //更新合并主表数据
        waitOrderPools.forEach(f -> f.setBindStatus(ProduceBindStatus.MERGE.getCode()));
        waitOrderPoolBiz.updateBatchById(waitOrderPools);

        //更新待排明细表(合并之后，所有的数据要展示在合并订单里面)
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(modifyDto.getMergeWaitOrderPoolIdList()).build());
        waitOrderPoolItems.forEach(f -> {
            f.setWaitOrderPoolMergeId(f.getWaitOrderPoolId());
            f.setWaitOrderPoolId(modifyDto.getWaitOrderPoolId());
        });

        int mergeOrderSum = waitOrderPoolItems.stream().mapToInt(WaitOrderPoolItem::getOrderNum).sum();
        waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);

        // 更新主表数据
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(modifyDto.getWaitOrderPoolId());

        //处理主表的阶段绑定数据
        String waitOrderPoolIdJointJoint = waitOrderPools.stream().map(WaitOrderPool::getId).collect(Collectors.joining(","));
        String stageDictionaryDetailName = waitOrderPools.stream().map(WaitOrderPool::getStageDictionaryDetailName).collect(Collectors.joining("/"));
        //合并订单id主键
        if (StrUtil.isNotBlank(waitOrderPool.getWaitOrderPoolIdJoint())) {
            waitOrderPoolIdJointJoint = waitOrderPool.getWaitOrderPoolIdJoint() + "," + waitOrderPoolIdJointJoint;
        }
        //阶段合并展示
        if (StrUtil.isNotBlank(waitOrderPool.getStageDictionaryDetailNameJoint())) {
            stageDictionaryDetailName = waitOrderPool.getStageDictionaryDetailNameJoint() + "/" + stageDictionaryDetailName;
        }
        waitOrderPool.setWaitOrderPoolIdJoint(waitOrderPoolIdJointJoint);
        waitOrderPool.setStageDictionaryDetailNameJoint(stageDictionaryDetailName);

        //订单总数更新
        waitOrderPool.setTotalOrderNum(waitOrderPool.getTotalOrderNum() + mergeOrderSum);

        waitOrderPoolBiz.updateById(waitOrderPool);

        return Boolean.TRUE;
    }


    /**
     * 待排查订单-预排产主计划
     *
     * @param waitOrderPoolItemIdList
     * @return
     */
    @Override
    public Boolean beforehandScheduling(List<String> waitOrderPoolItemIdList) {


        List<WaitOrderPoolItem> itemList = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().idList(waitOrderPoolItemIdList).build());
        List<String> waitOrderPoolIdList = itemList.stream().map(WaitOrderPoolItem::getWaitOrderPoolId).distinct().collect(Collectors.toList());
        //保存主计划数据
//        saveMasterPlan(waitOrderPoolIdList);

        // 如果待排订单池入口的预排产数据，需要将主计划所有计划中未锁定未执行的查出来重新排产
        //预排产需要查询符合计划中的  主计划数据（查询计划中、未锁定计划）
        List<MasterPlan> masterPlans = masterPlanBiz.queryList(MasterPlanQueryDto.builder().planStatus(ProduceMasterPlanStatus.PLANNED.getCode()).lockState(BooleanEnum.NO.getCode().intValue()).build());


        if (CollUtil.isNotEmpty(masterPlans)) {
            List<String> masterPlanIdList = masterPlans.stream().map(MasterPlan::getId).toList();
            List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanIdList(masterPlanIdList).build());
            List<String> masterPlanItemIdList = masterPlanItems.stream().map(MasterPlanItem::getId).toList();
            //删除主计划数据,重新查询待排订单数据重新排产
            masterPlanBiz.removeByIds(masterPlanIdList);
            masterPlanItemBiz.removeByIds(masterPlanItemIdList);

            List<String> waitOrderPoolIds = masterPlans.stream().map(MasterPlan::getWaitOrderPoolId).toList();
            waitOrderPoolIdList.addAll(waitOrderPoolIds);
        }

        saveMasterPlanNew(waitOrderPoolIdList);
        return true;


    }

    /*
     *//**
     * 保存主计划数据
     * @param waitOrderPoolIdList
     *//*
    public void saveMasterPlan(List<String> waitOrderPoolIdList) {

        //筛选订单交期范围内的班组
        //1、筛选不到则，随机一个
        //2、筛选出来之后，（在订单对应款、品牌、阶段等）进行匹配产线
        // 按照权重来设置匹配产线

        //最后匹配不到随机


        //筛选开始排产时间在订单交期范围的班组
        //筛选产量达到订单交期数量的班组
        //1、无达标班组（取预产量最大的班组）
        //班组效率优先
        //班组空挡时间优选
        //班组款式品类定位顺序优先
        //班组顺序优先

        //班组排班日期设置校验(查询全部班组排班日期)  下面校验
//        List<SchedulingLineDate> lineDates = schedulingLineDateBiz.queryList(SchedulingLineDateQueryDto.builder().build());
//        if (CollUtil.isEmpty(lineDates)){
//            throw new ServiceException("班组排班日期未设置，预排产失败!");
//        }

        List<TeamPositioning> lineDates = teamPositioningBiz.queryList(TeamPositioningQueryDto.builder().build());
        if (CollUtil.isEmpty(lineDates)){
            throw new ServiceException("班组排班日期未设置，预排产失败!");
        }

        //班组查询权重(正序排序)
        SchedulingWeightQueryDto schedulingWeightQueryDto = SchedulingWeightQueryDto.builder().build();
        schedulingWeightQueryDto.setSortColumn("+sort");
        List<SchedulingWeight> schedulingWeights = schedulingWeightBiz.queryList(schedulingWeightQueryDto);

        //班组产线排序
        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder().build();
        lineQueryDto.setSortColumn("+lineCode");
        List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(lineQueryDto);

        //订单合并主数据
        List<WaitOrderPool> waitOrderPools = waitOrderPoolBiz.queryList(WaitOrderPoolQueryDto.builder().idList(waitOrderPoolIdList).build());

        WaitOrderPoolItemQueryDto poolItemQueryDto = WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build();
        poolItemQueryDto.setSortColumn("+orderDeliveryTime");
        List<WaitOrderPoolItem> itemViewDtos = waitOrderPoolItemBiz.queryList(poolItemQueryDto);

        //校验订单交期、预排产数量、班组排班日历 空值判断
        itemViewDtos.forEach(f-> {
            if (f.getOrderDeliveryTime() == null){
                throw new ServiceException("订单交期未设置，预排产失败!");
            }
            if (f.getBudgetOrderNum() == null){
                throw new ServiceException("预排产数量未设置，预排产失败!");
            }
        });


        //前置数据处理，（按照待排订单合并订单的数据为准，然后子订单关联的最晚交期为准）
        Map<String, List<WaitOrderPoolItem>> waitOrderPoolIdGroup = itemViewDtos.stream().collect(Collectors.groupingBy(WaitOrderPoolItem::getWaitOrderPoolId));


        for (WaitOrderPool waitOrderPool : waitOrderPools) {




            //获取当前待排订单订单的明细列表
            List<WaitOrderPoolItem> waitOrderPoolItemViewDtos = waitOrderPoolIdGroup.get(waitOrderPool.getId());
            //最晚订单交期（按照最晚订单交期来计算查询）
            LocalDate orderDeliveryTime = waitOrderPoolItemViewDtos.get(waitOrderPoolItemViewDtos.size() - 1).getOrderDeliveryTime();

            //1、筛选订单交期范围内的班组
            //过滤出符合订单交期产线  订单交期时间 > 班组产线自定义时间
//            List<SchedulingLineDate> lineDateList = lineDates.stream().filter(f -> orderDeliveryTime.compareTo(f.getCustomizeTime()) > 0).toList();
            List<TeamPositioning> lineDateList = lineDates.stream().filter(f -> orderDeliveryTime.compareTo(f.getCustomizeTime()) > 0).toList();

            //2、看筛选结果分配产线 (查询不到或者只有一条产线返回不做处理)
            if (CollUtil.isEmpty(lineDateList) || lineDateList.size() ==1){
                //随机分配产线生成主计划(全部产线)
                randomAllocationLine(lineDates,waitOrderPool, waitOrderPoolItemViewDtos);
                //随机产线
                continue;
            }


            //3、查询班组定位设置
            List<String> lineIds = getLineIdList(waitOrderPool);
            List<TeamPositioningDetails> teamPositioningDetails = teamPositioningDetailsBiz.queryList(TeamPositioningDetailsQueryDto.builder().lineIdList(lineIds).build());
            Map<String, List<TeamPositioningDetails>> teamPositioningDetailsMap = new HashMap<>();
            if (CollUtil.isEmpty(teamPositioningDetails)){
                teamPositioningDetailsMap = teamPositioningDetails.stream().collect(Collectors.groupingBy(TeamPositioningDetails::getLineId, Collectors.toList()));
            }

            TeamPositioningQueryDto positioningQueryDto = TeamPositioningQueryDto.builder().lineIdList(lineIds).build();

            List<TeamPositioning> teamPositionings = teamPositioningBiz.queryList(positioningQueryDto);
            //匹配符合当前条件的班组定位(随机处理)  未完成
            if (CollUtil.isEmpty(teamPositionings)){
                //查询不到符合的班组定位, 随机分配产线生成主计划(符合条件的产线)
                randomAllocationLine(lineDateList, waitOrderPool, waitOrderPoolItemViewDtos);
                continue;
            }

            //4、班组权重未设置(随机处理)
            if (CollUtil.isEmpty(schedulingWeights)){
                //随机分配产线生成主计划(符合条件的产线)
                List<String> filterLineIdList = teamPositionings.stream().map(TeamPositioning::getLineId).toList();

                List<TeamPositioning> dateList = lineDateList.stream().filter(f -> filterLineIdList.contains(f.getLineId())).toList();
                randomAllocationLine(dateList, waitOrderPool, waitOrderPoolItemViewDtos);
                continue;
            }

            //先用这个类型,后面再做处理
            List<TeamPositioning> filterateLineList = new ArrayList<>();

            //按照权重分配班组
            for (SchedulingWeight schedulingWeight : schedulingWeights) {
                //优先权重规则
                Integer priorityRule = schedulingWeight.getPriorityRule();

                //随机
                if (priorityRule.equals(PriorityRuleEnum.RANDOM.getCode())){

                    if (CollUtil.isNotEmpty(filterateLineList)){
                        //原先权重已经过滤出最优产线直接返回 结束当前循环
                        break;
                    }

                    //随机类型,  产线随机处理
                    List<String> lineIdList = teamPositionings.stream().map(TeamPositioning::getLineId).toList();
                    filterateLineList = lineDateList.stream().filter(f -> lineIdList.contains(f.getLineId())).toList();
                    //随机直接返回(结束当前循环)
                    break;
                }

                //班组效率
                if (priorityRule.equals(PriorityRuleEnum.TEAM_EFFICIENCY.getCode())){

                    List<String> lineIdList = new ArrayList<>();
                    //过滤出符合前置条件班组去班组定位查
                    if (CollUtil.isNotEmpty(filterateLineList)){
                        lineIdList = filterateLineList.stream().map(TeamPositioning::getLineId).toList();
                    }else {
                        lineIdList = lineDateList.stream().map(TeamPositioning::getLineId).toList();
                    }
                    //根据产线寻找符合的班组定位
                    List<String> finalLineIdList = lineIdList;
                    List<String> teamPositioningIdList = teamPositionings.stream().filter(f -> finalLineIdList.contains(f.getLineId())).map(TeamPositioning::getId).toList();


                    //班组效率(符合班组定位主键、款式品类)
                    OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
                    efficiencyQueryDto.setTeamPositioningIdList(teamPositioningIdList);
                    efficiencyQueryDto.setDataStyleClassifyId(waitOrderPool.getStyleClassifyId());
                    efficiencyQueryDto.setGtOrderQuantity(waitOrderPool.getTotalOrderNum());
                    efficiencyQueryDto.setSortColumn("-orderQuantity");
                    List<OrderEfficiency> orderEfficiencies = orderEfficiencyBiz.queryList(efficiencyQueryDto);

                    //没有设置效率
                    if (CollUtil.isEmpty(orderEfficiencies)){
                        //没有设置班组效率(返回进入下一个班组处理)
                        continue;
                    }


                    //过滤符合效率条件的班组(因为设计问题只能多次筛选过滤)
                    LinkedHashMap<String, List<OrderEfficiency>> linkedHashMap = orderEfficiencies.stream().collect(Collectors.groupingBy(OrderEfficiency::getId, LinkedHashMap::new, Collectors.toList()));
                    //过滤最接近订单数量的效率
                    List<OrderEfficiency> efficiencies = new ArrayList<>(linkedHashMap.size());
                    for (Map.Entry<String, List<OrderEfficiency>> entry : linkedHashMap.entrySet()) {
                        OrderEfficiency efficiency = entry.getValue().stream().sorted(Comparator.comparing(OrderEfficiency::getTenHoursEfficiency).reversed()).iterator().next();
                        efficiencies.add(efficiency);
                    }

                    //只过滤出一个产线,直接返回不需要再处理
                    if (efficiencies.size() == 1){
                        List<String> fileterLineIdList = efficiencies.stream().map(OrderEfficiency::getLineId).toList();
                        filterateLineList = lineDateList.stream().filter(f -> fileterLineIdList.contains(f.getLineId())).toList();
                        break;
                    }

                    //班组效率排序
                    List<OrderEfficiency> efficiencyList = efficiencies.stream().sorted(Comparator.comparing(OrderEfficiency::getTenHoursEfficiency).reversed()).toList();
                    //拿出第一个效率数据
                    OrderEfficiency efficiency = efficiencyList.iterator().next();
                    //跳过第一个看看哪一些符合
                    List<String> eqLineIdList = efficiencyList.stream().skip(1).filter(f -> f.getTenHoursEfficiency().compareTo(efficiency.getTenHoursEfficiency()) == 0).map(OrderEfficiency::getLineId).collect(Collectors.toList());
                    if (CollUtil.isEmpty(eqLineIdList)){
                        //没有，返回第一个效率排序
                        filterateLineList = lineDateList.stream().filter(f -> efficiency.getLineId().equals(f.getLineId())).toList();
                        break;
                    }

                    eqLineIdList.add(efficiency.getLineId());
                    filterateLineList = lineDateList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
                    //进入下一个权重循环
                    continue;
                }



                //班组空挡时间
                if (priorityRule.equals(PriorityRuleEnum.TEAM_IDLE_TIME.getCode())){

                    List<SchedulingLineDateViewDto> lineDateViewDtos = new ArrayList<>();
                    //过滤空档时间
                    if (CollUtil.isNotEmpty(filterateLineList)){
                        lineDateViewDtos = filterateLineList.stream().map(m -> {
                            LocalDate customizeTime = m.getCustomizeTime();
                            long daysBetween = ChronoUnit.DAYS.between(orderDeliveryTime, customizeTime);

                            SchedulingLineDateViewDto lineDateViewDto = SchedulingLineDateViewDto.builder().build();
                            lineDateViewDto.setLineId(m.getLineId());
                            lineDateViewDto.setSpareDay((int) daysBetween);
                            return lineDateViewDto;
                        }).sorted(Comparator.comparing(SchedulingLineDateViewDto::getSpareDay).reversed()).toList();

                    }else {
                        lineDateViewDtos = lineDateList.stream().map(m -> {
                            LocalDate customizeTime = m.getCustomizeTime();
                            long daysBetween = ChronoUnit.DAYS.between(orderDeliveryTime, customizeTime);

                            SchedulingLineDateViewDto lineDateViewDto = SchedulingLineDateViewDto.builder().build();
                            lineDateViewDto.setLineId(m.getLineId());
                            lineDateViewDto.setSpareDay((int) daysBetween);
                            return lineDateViewDto;
                        }).sorted(Comparator.comparing(SchedulingLineDateViewDto::getSpareDay).reversed()).toList();
                    }

                    //拿第一个相当于空档期最大的进行比较
                    SchedulingLineDateViewDto lineDateViewDto = lineDateViewDtos.iterator().next();
                    List<String> eqLineIdList = lineDateViewDtos.stream().skip(1).filter(f -> f.getSpareDay().equals(lineDateViewDto.getSpareDay())).map(SchedulingLineDateViewDto::getLineId).collect(Collectors.toList());

                    if (CollUtil.isEmpty(eqLineIdList)){
                        //没有，返回第一个效率排序
                        filterateLineList = lineDateList.stream().filter(f -> lineDateViewDto.getLineId().equals(f.getLineId())).toList();
                        break;
                    }

                    //返回符合条件的数据
                    eqLineIdList.add(lineDateViewDto.getLineId());
                    filterateLineList = lineDateList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
                    //进入下一个权重循环
                    continue;
                }


                //班组款式品类定位顺序
                if (priorityRule.equals(PriorityRuleEnum.TEAM_STYLE_CATEGORY_ORDER.getCode())){

                    List<String> lineIdList = new ArrayList<>();
                    //过滤出符合前置条件班组去班组定位查
                    if (CollUtil.isNotEmpty(filterateLineList)){
                        lineIdList = filterateLineList.stream().map(TeamPositioning::getLineId).toList();
                    }else {
                        lineIdList = lineDateList.stream().map(TeamPositioning::getLineId).toList();
                    }

                    //根据产线寻找符合的班组定位
                    List<String> finalLineIdList = lineIdList;

                    List<TeamPositioning> teamPositioningList = teamPositionings.stream().filter(f -> finalLineIdList.contains(f.getLineId())).toList();


                    //过滤出当前款品类排序
                    Map<String, List<TeamPositioningDetails>> finalTeamPositioningDetailsMap = teamPositioningDetailsMap;
                    List<SchedulingLineDateViewDto> lineDateViewDtos = teamPositioningList.stream().map(m -> {

                        SchedulingLineDateViewDto dateViewDto = SchedulingLineDateViewDto.builder().build();
                        dateViewDto.setLineId(m.getLineId());
                        List<String> dataStyleClassifyIdList = new ArrayList<>();
                        if (finalTeamPositioningDetailsMap.containsKey(m.getLineId())){
                            List<TeamPositioningDetails> positioningDetails = finalTeamPositioningDetailsMap.get(m.getLineId());
                            List<TeamPositioningDetails> teamPositioningDetailsList = positioningDetails.stream().filter(t -> t.getType().equals(TeamPositDetailsTypeEnum.STYLE_CATEGORY.getCode())).collect(Collectors.toList());
                            dataStyleClassifyIdList = teamPositioningDetailsList.stream().map(TeamPositioningDetails::getUniqueIdentifier).distinct().collect(Collectors.toList());
                        }

//                        String[] dataStyleClassifyIdList = m.getDataStyleClassifyId().split(",");

                        //先给最大的顺序
                        dateViewDto.setStyleClassifyIdNum(dataStyleClassifyIdList.size());

                        for (int i = 0; i < dataStyleClassifyIdList.size(); i++) {
                            String dataStyleClassifyId = dataStyleClassifyIdList.get(i);

                            if (dataStyleClassifyId.equals(waitOrderPool.getStyleClassifyId())) {
                                dateViewDto.setStyleClassifyIdNum(i + 1);
                            }
                        }
                        return dateViewDto;
                    }).sorted(Comparator.comparing(SchedulingLineDateViewDto::getStyleClassifyIdNum)).toList();


                    //拿第一个相当于品类选的第一个的 进行比较
                    SchedulingLineDateViewDto lineDateViewDto = lineDateViewDtos.iterator().next();
                    List<String> eqLineIdList = lineDateViewDtos.stream().skip(1).filter(f -> f.getStyleClassifyIdNum().equals(lineDateViewDto.getStyleClassifyIdNum())).map(SchedulingLineDateViewDto::getLineId).collect(Collectors.toList());

                    if (CollUtil.isEmpty(eqLineIdList)){
                        //没有，返回第一个效率排序
                        filterateLineList = lineDateList.stream().filter(f -> lineDateViewDto.getLineId().equals(f.getLineId())).toList();
                        break;
                    }

                    //返回符合条件的数据
                    eqLineIdList.add(lineDateViewDto.getLineId());
                    filterateLineList = lineDateList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
                    //进入下一个权重循环
                    continue;
                }


                //班组顺序
                if (priorityRule.equals(PriorityRuleEnum.TEAM_ORDER.getCode())){
                    List<String> lineIdList = new ArrayList<>();
                    //过滤出符合前置条件班组去班组定位查
                    if (CollUtil.isNotEmpty(filterateLineList)){
                        lineIdList = filterateLineList.stream().map(TeamPositioning::getLineId).toList();
                    }else {
                        lineIdList = lineDateList.stream().map(TeamPositioning::getLineId).toList();
                    }


                    String filterLineId = "";
                    for (HangerLineViewDto lineViewDto : lineViewDtos) {
                        if (lineIdList.contains(lineViewDto.getId())){
                            //没有，返回第一个效率排序
                            filterLineId = lineViewDto.getId();
                            break;
                        }
                    }

                    String finalFilterLineId = filterLineId;
                    filterateLineList = lineDateList.stream().filter(f -> finalFilterLineId.equals(f.getLineId())).toList();
                    break;
                }

            }

            //最终产线,订单数据
            randomAllocationLine(filterateLineList, waitOrderPool, waitOrderPoolItemViewDtos);


        }
    }*/

    /**
     * 获产线班组id列表
     *
     * @param waitOrderPool 项目视图dto
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/05/28 15:55:23
     */
    private List<String> getLineIdList(WaitOrderPool waitOrderPool) {
        List<TeamPositioning> teamPositionings = teamPositioningBiz.queryList(TeamPositioningQueryDto
                .builder()
                .brandId(waitOrderPool.getBrandId())
                .dataStyleClassifyId(waitOrderPool.getStyleClassifyId())
                .stageDictionaryDetailCode(waitOrderPool.getStageDictionaryDetailCode())
                .udClothingDictionaryDetailCode(waitOrderPool.getUdClothingDictionaryDetailCode())
                .knitWovenDictionaryDetailCode(waitOrderPool.getKnitWovenDictionaryDetailCode())
                .orBrandId("ALL")
                .orDataStyleClassifyId("ALL")
                .build());
        if (CollUtil.isEmpty(teamPositionings)) {
            throw new ServiceException("没有符合条件的班组");
        }
        //过滤未设置的数据
        List<TeamPositioning> teamPositioningList = teamPositionings.stream().filter(f -> StrUtil.isNotBlank(f.getBrandId())
                && StrUtil.isNotBlank(f.getDataStyleClassifyId())
                && StrUtil.isNotBlank(f.getStageDictionaryDetailCode())
                && StrUtil.isNotBlank(f.getUdClothingDictionaryDetailCode())
                && StrUtil.isNotBlank(f.getKnitWovenDictionaryDetailCode())).toList();
        if (CollUtil.isEmpty(teamPositioningList)) {
            throw new ServiceException("没有符合条件的班组,都未设置规则");
        }

        return teamPositioningList.stream().map(TeamPositioning::getLineId).toList();
    }

    /**
     * 拆分合并待排订单列表
     *
     * @param waitOrderPoolQueryDto
     * @return
     */
    @Override
    public List<WaitOrderPool> splitMergeOrderList(WaitOrderPoolQueryDto waitOrderPoolQueryDto) {

        String waitOrderPoolId = waitOrderPoolQueryDto.getWaitOrderPoolId();

        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(waitOrderPoolId);
        String waitOrderPoolIdJoint = waitOrderPool.getWaitOrderPoolIdJoint();
        String[] split = waitOrderPoolIdJoint.split(",");
        List<String> waitOrderPoolIdList = Arrays.stream(split).toList();

        return waitOrderPoolBiz.queryList(WaitOrderPoolQueryDto.builder().idList(waitOrderPoolIdList).build());
    }


    /**
     * 拆分合并待排订单
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean splitMergeOrderPool(WaitOrderPoolModifyDto modifyDto) {
        //选择拆分的合并订单数据
        List<String> mergeWaitOrderPoolIdList = modifyDto.getMergeWaitOrderPoolIdList();
        if (CollUtil.isEmpty(mergeWaitOrderPoolIdList)) {
            throw new ServiceException("拆分合并订单必须传入待排数据");
        }
        String id = modifyDto.getWaitOrderPoolId();
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(id);

        //原有合并的全部数据(拆分出来过滤选择的拆分)
        String beforeWaitOrderPoolIdJoint = waitOrderPool.getWaitOrderPoolIdJoint();
        List<String> afterWaitOrderPoolIdList = Arrays.stream(beforeWaitOrderPoolIdJoint.split(",")).filter(f -> !mergeWaitOrderPoolIdList.contains(f)).toList();
        if (CollUtil.isEmpty(afterWaitOrderPoolIdList) || afterWaitOrderPoolIdList.size() == 0) {
            waitOrderPool.setWaitOrderPoolIdJoint("");
        } else {
            String afterWaitOrderPoolIdJoint = String.join(",", afterWaitOrderPoolIdList);
            waitOrderPool.setWaitOrderPoolIdJoint(afterWaitOrderPoolIdJoint);
        }
        boolean updateFlg = waitOrderPoolBiz.updateById(waitOrderPool);


        //更新拆分出来的的订单数据
        List<WaitOrderPool> waitOrderPools = mergeWaitOrderPoolIdList.stream().map(m -> WaitOrderPool.builder().id(m).bindStatus(ProduceBindStatus.NOT_BIND.getCode()).build()).toList();
        boolean updateBatchPoolFlg = waitOrderPoolBiz.updateBatchById(waitOrderPools);

        //更新之后，将原有的待排明细的  待排订单主键恢复
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolMergeIdList(modifyDto.getMergeWaitOrderPoolIdList()).build());
        waitOrderPoolItems.forEach(f -> {
            f.setWaitOrderPoolId(f.getWaitOrderPoolMergeId());
            f.setWaitOrderPoolMergeId("");
        });
        boolean updateItemFlg = waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);


        return updateFlg && updateBatchPoolFlg && updateItemFlg;
    }

    /**
     * 主计划导入修改SAH
     *
     * @param file
     * @return
     */
    @Override
    public Boolean importUpdate(MultipartFile file) {

        InputStream fileInputStream;
        try {
            fileInputStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<EasyPoiMasterPlanExportVo> importList = new ArrayList<>();
        try {
            importList = ExcelImportUtil.importExcel(fileInputStream, EasyPoiMasterPlanExportVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }

        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("导入数据为空");
        }

        //循环处理导入修改SAH数据
        importList.forEach(f -> {
            if (StrUtil.isBlank(f.getModelCode())
                    || StrUtil.isBlank(f.getStyleClassifyName())
                    || StrUtil.isBlank(f.getSah())) {

                throw new ServiceException("导入所有字段不能为空,有异常");
            }
            BigDecimal sah = null;
            try {
                sah = new BigDecimal(f.getSah());
            } catch (Exception e) {
                throw new ServiceException(f.getModelCode() + "SAH转换异常");
            }

            WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolQueryDto.builder()
                    .modelCode(f.getModelCode().replace(" ", ""))
                    .eqStyleClassifyName(f.getStyleClassifyName().replace(" ", ""))
                    .produceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())
                    .build();


            List<WaitOrderPool> waitOrderPoolList = waitOrderPoolBiz.queryList(poolQueryDto);
            if (CollUtil.isNotEmpty(waitOrderPoolList)) {
                List<String> waitOrderPoolIdList = waitOrderPoolList.stream().map(WaitOrderPool::getId).toList();
                List<WaitOrderPoolItem> itemList = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build());

                BigDecimal finalSah = sah;
                List<WaitOrderPool> waitOrderPools = waitOrderPoolList.stream().map(m -> WaitOrderPool.builder().id(m.getId()).sah(finalSah).build()).toList();
                List<WaitOrderPoolItem> waitOrderPoolItems = itemList.stream().map(m -> WaitOrderPoolItem.builder().id(m.getId()).sah(finalSah).build()).toList();
                waitOrderPoolBiz.updateBatchById(waitOrderPools);
                waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);
            }
        });

        return true;
    }

    @Override
    public void delete(String orderId) {
        WaitOrderPoolItem waitOrderPoolItem = waitOrderPoolItemBiz.queryByModel(WaitOrderPoolItemQueryDto.builder().orderId(orderId).build());
        if (ObjectUtil.isEmpty(waitOrderPoolItem)) {
            return;
        }
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(waitOrderPoolItem.getWaitOrderPoolId());
        if (!waitOrderPool.getProduceStatus().equals(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())) {
            throw new ServiceException("删除订单只删除未排产的");
        }

        waitOrderPoolItemBiz.removeById(waitOrderPoolItem.getId());

        WaitOrderPoolItemQueryDto poolItemQueryDto = WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(waitOrderPool.getId()).build();
        poolItemQueryDto.setSortColumn("+orderDeliveryTime");
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(poolItemQueryDto);
        if (CollUtil.isEmpty(waitOrderPoolItems) || waitOrderPoolItems.size() == 0) {
            waitOrderPoolBiz.removeById(waitOrderPool.getId());
            return;
        }

        //修改待排订单总数以及订单交期
        int orderSum = waitOrderPoolItems.stream().mapToInt(WaitOrderPoolItem::getOrderNum).sum();
        waitOrderPool.setTotalOrderNum(orderSum);

        LocalDate firstOrderDeliveryTime = waitOrderPoolItems.get(0).getOrderDeliveryTime();
        LocalDate lastOrderDeliveryTime = waitOrderPoolItems.get(waitOrderPoolItems.size() - 1).getOrderDeliveryTime();
        waitOrderPool.setFirstOrderDeliveryTime(firstOrderDeliveryTime);
        waitOrderPool.setLastOrderDeliveryTime(lastOrderDeliveryTime);
        waitOrderPoolBiz.updateById(waitOrderPool);

        //修改待排明细订单总数
        waitOrderPoolItems.forEach(f -> f.setTotalOrderNum(orderSum));
        waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);
    }


    /**
     * 随机分配产线生成主计划
     *
     * @param lineDates
     * @param waitOrderPool
     * @param itemViewDtoList
     */
    private void randomAllocationLine(List<TeamPositioning> lineDates, WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemViewDtoList) {
        if (CollUtil.isEmpty(lineDates)) {
            throw new CheckedException("没有符合的班组，请维护");
        }
//        SchedulingLineDate schedulingLineDate = lineDates.iterator().next();
        TeamPositioning schedulingLineDate = lineDates.iterator().next();
        if (lineDates.size() > 1) {
            //随机分配一条产线
            int nextInt = secureRandom.nextInt(lineDates.size());
            schedulingLineDate = lineDates.get(nextInt);
        }


        MasterPlanQueryDto planQueryDto = MasterPlanQueryDto.builder().build();
        //订单池合并主id + 产线
        planQueryDto.setWaitOrderPoolId(waitOrderPool.getId());
        planQueryDto.setHangerLineId(schedulingLineDate.getLineId());
        //过滤历史已经执行或者完成的款
        planQueryDto.setPlanStatus(ProduceMasterPlanStatus.PLANNED.getCode());
        MasterPlan masterPlan = masterPlanBiz.queryByModel(planQueryDto);


        //订单数相关汇总
        //已排总数
        int startOrderNum = itemViewDtoList.stream().mapToInt(WaitOrderPoolItem::getStartOrderNum).sum();
        //预排总数
        int budgetOrderNum = itemViewDtoList.stream().mapToInt(WaitOrderPoolItem::getBudgetOrderNum).sum();

        //查询产线最大的排序值
        List<MasterPlan> masterPlans = masterPlanBiz.queryList(MasterPlanQueryDto.builder().hangerLineId(schedulingLineDate.getLineId()).build());
        int sortNum = 0;
        if (CollUtil.isNotEmpty(masterPlans)) {
            sortNum = masterPlans.stream().filter(i->i.getSortNum() != null).map(MasterPlan::getSortNum).max(Comparator.comparing(i->i)).orElse(0) + 1;
        }

        //是否已存计划（没有新增）
        if (ObjectUtil.isEmpty(masterPlan)) {
            masterPlan = MasterPlan.builder().build();

            BeanUtil.copyProperties(waitOrderPool, masterPlan);
            masterPlan.setId(IdUtil.getSnowflakeNextIdStr());
            masterPlan.setWaitOrderPoolId(waitOrderPool.getId());
            masterPlan.setHangerLineId(schedulingLineDate.getLineId());
            masterPlan.setHangerLineCode(schedulingLineDate.getLineCode() == null ? "" : schedulingLineDate.getLineCode());
            masterPlan.setHangerLineName(schedulingLineDate.getLineName());
            //计划中
            masterPlan.setPlanStatus(ProduceMasterPlanStatus.PLANNED.getCode());
            //预排总数
            masterPlan.setTotalBudgetOrderNum(budgetOrderNum);
            //预下单已排开始数量
            masterPlan.setTotalStartOrderNum(startOrderNum);
            //顺序值
            masterPlan.setSortNum(sortNum);
            //最晚订单交期
            masterPlan.setLastOrderDeliveryTime(itemViewDtoList.get(itemViewDtoList.size() - 1).getOrderDeliveryTime());
            masterPlan.setUseState(BooleanEnum.NO.getCode().intValue());
            masterPlan.setLockState(BooleanEnum.NO.getCode().intValue());
            // 甘特图做组合查询使用
            masterPlan.setSelectParam(masterPlan.getModelCode() + "," + masterPlan.getStyleClassifyName());
            // 特殊工艺,后面pdm做完之后，取的是款式pdm的工艺数据
            masterPlan.setSpecialCraftsmanship(waitOrderPool.getSpecialCraftsmanship());

            //10小时计划效率计算
            //班组效率(符合班组定位主键、款式品类)
            OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
//            efficiencyQueryDto.setLineId(masterPlan.getHangerLineId());
            efficiencyQueryDto.setTeamPositioningId(schedulingLineDate.getId());
            efficiencyQueryDto.setDataStyleClassifyId(masterPlan.getStyleClassifyId());
            efficiencyQueryDto.setLtOrderQuantity(waitOrderPool.getTotalOrderNum());
            efficiencyQueryDto.setSortColumn("-orderQuantity");
            List<OrderEfficiency> orderEfficiencies = orderEfficiencyBiz.queryList(efficiencyQueryDto);

            BigDecimal tenHoursEfficiency = getHoursEfficiency(orderEfficiencies, masterPlan);
            masterPlan.setEfficiency(tenHoursEfficiency);

            //产线人数计算
            TeamPositioning teamPositioning = teamPositioningBiz.queryByModel(TeamPositioningQueryDto.builder().lineId(schedulingLineDate.getLineId()).build());
            if (ObjectUtil.isNotEmpty(teamPositioning)) {
                masterPlan.setPeopleNumber(teamPositioning.getPeopleNumber());
            } else {
                masterPlan.setPeopleNumber(0);
            }


            //预留设置默认的百分之100
            masterPlan.setReserveRatio(BigDecimal.valueOf(100));
            //分配数
            masterPlan.setAllocationNum(budgetOrderNum);

            //原计划目标产量 (10小时计划效率  * 人数 * 上班时长 / SAH * 预留产量比例)

            int beforePlanTargetNum = 0;
            if (masterPlan.getSah() != null && masterPlan.getSah().compareTo(BigDecimal.ZERO) != 0 && masterPlan.getPeopleNumber() != 0) {
                beforePlanTargetNum = masterPlan.getEfficiency().divide(BigDecimal.valueOf(100))
                        .multiply(BigDecimal.valueOf(masterPlan.getPeopleNumber()))
                        .multiply(BigDecimal.valueOf(10))
                        .divide(masterPlan.getSah(), 10, RoundingMode.HALF_UP)
                        .multiply(masterPlan.getReserveRatio().divide(BigDecimal.valueOf(100))).intValue();
            }

            masterPlan.setBeforePlanTargetNum(beforePlanTargetNum);

            //调整后计划目标产量 ( 原计划目标产量 * 预留产量比例)
            int afterPlanTargetNum = BigDecimal.valueOf(masterPlan.getBeforePlanTargetNum()).multiply(masterPlan.getReserveRatio()).divide(BigDecimal.valueOf(100), RoundingMode.CEILING).intValue();
            masterPlan.setAfterPlanTargetNum(afterPlanTargetNum);

            //计划生产天数 (分配数 / 调整后目标产量)
            if (afterPlanTargetNum != 0) {
                BigDecimal productDay = BigDecimal.valueOf(masterPlan.getAllocationNum()).divide(BigDecimal.valueOf(afterPlanTargetNum), 3, RoundingMode.HALF_UP);
                masterPlan.setProductDay(productDay);
            } else {
                masterPlan.setProductDay(BigDecimal.ZERO);
            }


            LocalDate planLaunchDate = schedulingLineDate.getCustomizeTime();
            //班组最晚计划下线的日期
            if (schedulingLineDate.getStartTime() != null) {
                //如果最晚下线时间大于自定义时间，计划上线日期取值最晚时间，否则取自定义时间
                if (schedulingLineDate.getStartTime().compareTo(schedulingLineDate.getCustomizeTime()) > 0) {
                    planLaunchDate = schedulingLineDate.getStartTime();
                }
            }

            //计划上线日期
            masterPlan.setPlanLaunchDate(planLaunchDate);
            //下线日期
            int addProductDay = masterPlan.getProductDay().setScale(0, RoundingMode.UP).intValue();
            LocalDate planOfflineDate = planLaunchDate.plusDays(addProductDay);
            masterPlan.setPlanOfflineDate(planOfflineDate);

            String stageDictionaryDetailName = getStageDictionaryDetailName(waitOrderPool, masterPlan);
            //阶段拼接重新赋值,考虑到合并和绑定的数据
            masterPlan.setStageDictionaryDetailName(stageDictionaryDetailName);

            masterPlan.setCreateName(null);
            masterPlan.setUpdateName(null);
            masterPlan.setCreateTime(null);
            masterPlan.setUpdateTime(null);
            masterPlan.setCreator(null);
            masterPlan.setUpdater(null);

            //新增主计划
            masterPlanBiz.save(masterPlan);
        } else {

            //10小时计划效率计算

        }


        MasterPlan finalMasterPlan = masterPlan;
        //主计划明细(明细订单)
        TeamPositioning finalSchedulingLineDate = schedulingLineDate;
        List<MasterPlanItem> masterPlanItems = itemViewDtoList.stream().map(m -> {

            MasterPlanItem masterPlanItem = BeanUtil.copyProperties(m, MasterPlanItem.class);
            masterPlanItem.setId(null);
            masterPlanItem.setMasterPlanId(finalMasterPlan.getId());
            masterPlanItem.setHangerLineId(finalSchedulingLineDate.getLineId());
            masterPlanItem.setHangerLineCode(finalSchedulingLineDate.getLineCode() == null ? "" : finalSchedulingLineDate.getLineCode());
            masterPlanItem.setHangerLineName(finalSchedulingLineDate.getLineName());
            masterPlanItem.setWaitOrderPoolItemId(m.getId());
            masterPlanItem.setPlanStatus(ProduceMasterPlanStatus.PLANNED.getCode());
            masterPlanItem.setUseState(0);
            masterPlanItem.setCreateName(null);
            masterPlanItem.setUpdateName(null);
            masterPlanItem.setCreateTime(null);
            masterPlanItem.setUpdateTime(null);
            masterPlanItem.setCreator(null);
            masterPlanItem.setUpdater(null);
            return masterPlanItem;
        }).toList();

        masterPlanItemBiz.saveBatch(masterPlanItems);

        //更新排产订单的计划状态
        waitOrderPool.setProduceStatus(ProduceWaitOrderStatus.PLANNED.getCode());
        waitOrderPoolBiz.updateById(waitOrderPool);

        List<WaitOrderPoolItem> orderPoolItems = itemViewDtoList.stream().map(m -> WaitOrderPoolItem.builder().id(m.getId()).produceStatus(ProduceWaitOrderStatus.PLANNED.getCode()).build()).toList();
        waitOrderPoolItemBiz.updateBatchById(orderPoolItems);
    }

    private String getStageDictionaryDetailName(WaitOrderPool waitOrderPool, MasterPlan masterPlan) {
        String stageDictionaryDetailName = masterPlan.getStageDictionaryDetailName();
        //合并订单
        if (StrUtil.isNotBlank(waitOrderPool.getStageDictionaryDetailNameJoint())) {
            stageDictionaryDetailName = stageDictionaryDetailName + "/" + waitOrderPool.getStageDictionaryDetailNameJoint();
        }
        //绑定订单
        if (StrUtil.isNotBlank(waitOrderPool.getBindWaitOrderPoolId())) {
            WaitOrderPool orderPool = waitOrderPoolBiz.queryById(waitOrderPool.getBindWaitOrderPoolId());
            stageDictionaryDetailName = stageDictionaryDetailName + "/" + orderPool.getStageDictionaryDetailName();
        }
        return stageDictionaryDetailName;
    }

    private BigDecimal getHoursEfficiency(List<OrderEfficiency> orderEfficiencies, MasterPlan masterPlan) {
        BigDecimal tenHoursEfficiency = BigDecimal.valueOf(100);
        if (CollUtil.isNotEmpty(orderEfficiencies)) {
            OrderEfficiency orderEfficiency = orderEfficiencies.iterator().next();
            tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
        } else {
            OrderEfficiency orderEfficiency = orderEfficiencyBiz.queryByModel(OrderEfficiencyQueryDto.builder().dataStyleClassifyId("ALL").lineId(masterPlan.getHangerLineId()).build());
            if (ObjectUtil.isNotEmpty(orderEfficiency)) {
                tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
            }
        }
        return tenHoursEfficiency;
    }


    private JSONObject getCellConfig(Integer rowSpan) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }


    /**
     * 同步待排订单池数据处理
     *
     * @param modelIdToMap 涉及的款
     * @param orderList    订单数据
     * @param styleIdGroup 涉及的订单
     */
    private void syncWaitOrderPoolHandle(Map<String, Model> modelIdToMap, List<Order> orderList, Map<String, List<Order>> styleIdGroup) {
        //订单收货仓数据
        Map<String, DataReceiveWarehouseViewDto> warehouseViewDtoMap = getStringDataReceiveWarehouseViewDtoMap(orderList);

        //预排数量设置查询
        SchedulingProductionQueryDto productionQueryDto = SchedulingProductionQueryDto.builder().build();
        productionQueryDto.setSortColumn("-productionQuantityGt");
        List<SchedulingProduction> productions = schedulingProductionBiz.queryList(productionQueryDto);

        Map<String, DataReceiveWarehouseViewDto> finalWarehouseViewDtoMap = warehouseViewDtoMap;

        //循环处理订单数据
        for (Map.Entry<String, List<Order>> listEntry : styleIdGroup.entrySet()) {

            //按照对应的订单扫描(历史已经排过的现就新增新的数据)
            List<String> orderIdList = listEntry.getValue().stream().map(Order::getId).toList();
            List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).styleId(listEntry.getKey()).build());

            Map<String, List<OrderDetails>> orderIdGroupItem = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
//            Map<String, List<OrderDetails>> styleIdGroupItem = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getStyleId));

            Model model = modelIdToMap.get(listEntry.getKey());
            if (ObjectUtil.isEmpty(model)) {
                continue;
            }

            //查询是否已经保存过这个款(阶段之类的)
            WaitOrderPoolQueryDto orderPoolQueryDto = WaitOrderPoolQueryDto.builder()
                    .modelId(model.getId())
                    .modelCode(model.getModelCode())
                    .styleClassifyId(model.getStyleClassifyId())
                    .brandId(model.getBrandId())
                    .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                    .produceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())
                    .build();

            //订单总数
            long totalOrderSum = 0;
//            List<OrderDetails> detailsList = styleIdGroupItem.get(model.getId());
            if (CollUtil.isNotEmpty(orderDetails)) {
                totalOrderSum = orderDetails.stream().mapToLong(m -> m.getNumber() == null ? 0 : m.getNumber()).sum();
//                totalOrderSum = detailsList.stream().mapToLong(OrderDetails::getNumber).sum();
            }
            //sah标准工时计算
            BigDecimal sah = getSah(model);

            // 待排产订单池数据赋值
            WaitOrderPool waitOrderPool = getWaitOrderPool(orderPoolQueryDto, model, (int) totalOrderSum, sah);

            WaitOrderPool finalWaitOrderPool = waitOrderPool;
            // 循环处理 待排产订单池订单明细数据
            List<WaitOrderPoolItem> waitOrderPoolItems = getWaitOrderPoolItems(listEntry, orderIdGroupItem, model,
                    finalWaitOrderPool, productions, finalWarehouseViewDtoMap);

            //如果能自动计算订单交期,则计算最早最晚的订单交期
            setDeliveryTime(waitOrderPoolItems, waitOrderPool);

            //批量插入处理
            waitOrderPoolItemBiz.saveBatch(waitOrderPoolItems);
        }


    }

    /**
     * 待排产订单池数据赋值
     * @param orderPoolQueryDto
     * @param model
     * @param totalOrderSum
     * @param sah
     * @return
     */
    private WaitOrderPool getWaitOrderPool(WaitOrderPoolQueryDto orderPoolQueryDto, Model model, int totalOrderSum, BigDecimal sah) {
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryByModel(orderPoolQueryDto);
        if (ObjectUtil.isEmpty(waitOrderPool)) {
            //没有保存这个订单信息 (全量新增处理)
            waitOrderPool = WaitOrderPool.builder().build();
            BeanUtil.copyProperties(model, waitOrderPool);
            waitOrderPool.setId(null);
            waitOrderPool.setModelId(model.getId());
            waitOrderPool.setTotalOrderNum(totalOrderSum);
            //绑定、合并id会用到这个字段
            waitOrderPool.setProduceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode());
            waitOrderPool.setBindStatus(ProduceBindStatus.NOT_BIND.getCode());
            waitOrderPool.setSah(sah);

            //todo 特殊工艺,后面pdm做完之后，取的是款式pdm的工艺数据
            waitOrderPool.setSpecialCraftsmanship("");


            waitOrderPool.setCreateName(null);
            waitOrderPool.setUpdateName(null);
            waitOrderPool.setCreateTime(null);
            waitOrderPool.setUpdateTime(null);
            waitOrderPool.setCreator(null);
            waitOrderPool.setUpdater(null);

            //保存合并订单主数据
            waitOrderPoolBiz.save(waitOrderPool);
        } else {

            waitOrderPool.setSah(sah);
            //已存待排订单,更新订单总数
            waitOrderPool.setTotalOrderNum(waitOrderPool.getTotalOrderNum() + totalOrderSum);
            waitOrderPoolBiz.updateById(waitOrderPool);
        }
        return waitOrderPool;
    }

    /**
     * 交期数据处理
     * @param waitOrderPoolItems
     * @param waitOrderPool
     */
    private void setDeliveryTime(List<WaitOrderPoolItem> waitOrderPoolItems, WaitOrderPool waitOrderPool) {
        List<LocalDate> localDateList = waitOrderPoolItems.stream().filter(f -> f.getOrderDeliveryTime() != null)
                .map(WaitOrderPoolItem::getOrderDeliveryTime).sorted().toList();
        if (CollUtil.isNotEmpty(localDateList) && localDateList.size() > 0) {
            waitOrderPool.setLastOrderDeliveryTime(localDateList.get(localDateList.size() - 1));
            waitOrderPool.setFirstOrderDeliveryTime(localDateList.iterator().next());
            waitOrderPoolBiz.updateById(waitOrderPool);
        }
    }

    /**
     * 循环处理 待排产订单池订单明细数据
     * @param listEntry
     * @param orderIdGroupItem
     * @param model
     * @param finalWaitOrderPool
     * @param productions
     * @param finalWarehouseViewDtoMap
     * @return
     */
    private static List<WaitOrderPoolItem> getWaitOrderPoolItems(Map.Entry<String, List<Order>> listEntry, Map<String, List<OrderDetails>> orderIdGroupItem, Model model, WaitOrderPool finalWaitOrderPool, List<SchedulingProduction> productions, Map<String, DataReceiveWarehouseViewDto> finalWarehouseViewDtoMap) {
        List<Order> mapOrdeList = listEntry.getValue();
        //保存合并订单明细数据
        List<WaitOrderPoolItem> waitOrderPoolItems = mapOrdeList.stream().map(order -> {

            List<OrderDetails> itemDetailsList = orderIdGroupItem.get(order.getId());
            long orderNum = 0;
            if (CollUtil.isNotEmpty(itemDetailsList)) {
                orderNum = itemDetailsList.stream().mapToLong(m -> m.getNumber() == null ? 0 : m.getNumber()).sum();
//                totalOrderSum = detailsList.stream().mapToLong(OrderDetails::getNumber).sum();
            }

            WaitOrderPoolItem poolItem = WaitOrderPoolItem.builder().build();
            BeanUtil.copyProperties(model, poolItem);
            poolItem.setOrderNum((int) orderNum);
            poolItem.setTotalOrderNum(finalWaitOrderPool.getTotalOrderNum());
            poolItem.setSah(finalWaitOrderPool.getSah());

            poolItem.setId(null);
            poolItem.setWaitOrderPoolId(finalWaitOrderPool.getId());
            poolItem.setOrderId(order.getId());
            poolItem.setModelId(model.getId());
            //合同交期
            poolItem.setContractDeliveryTime(order.getDeliveryTime());
            poolItem.setStartOrderNum(0);
            poolItem.setProduceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode());
            poolItem.setBudgetOrderNum(0);
            poolItem.setWaitOrderPoolMergeId("");


            //预排产数量按照规则设置来
            if (CollUtil.isNotEmpty(productions)) {
                for (SchedulingProduction production : productions) {
                    if (poolItem.getOrderNum() > production.getProductionQuantityGt()) {
                        poolItem.setBudgetOrderNum(poolItem.getOrderNum() + production.getPreIncreaseQuantity());
                        //订单预排设置结束循环
                        break;
                    }
                }
            } else {
                poolItem.setBudgetOrderNum(poolItem.getOrderNum());
            }

            //订单交期 (订单中合同交期-订单收货仓的交期提前量（天）\订单没有设置收货仓，则默认为空)
            if (StrUtil.isNotBlank(order.getWarehouseId())) {
                DataReceiveWarehouseViewDto warehouseViewDto = finalWarehouseViewDtoMap.get(order.getWarehouseId());
                if (ObjectUtil.isNotEmpty(warehouseViewDto) && warehouseViewDto.getAdvanceDays() != null && order.getDeliveryTime() != null) {
                    LocalDate orderDeliveryTime = order.getDeliveryTime().minusDays(warehouseViewDto.getAdvanceDays());
                    poolItem.setOrderDeliveryTime(orderDeliveryTime);
                }
            }

            poolItem.setCreateName(null);
            poolItem.setUpdateName(null);
            poolItem.setCreateTime(null);
            poolItem.setUpdateTime(null);
            poolItem.setCreator(null);
            poolItem.setUpdater(null);
            return poolItem;
        }).toList();
        return waitOrderPoolItems;
    }

    /**
     * sah标准工时计算
     * @param model
     * @return
     */
    private BigDecimal getSah(Model model) {
        BigDecimal sah = BigDecimal.ZERO;
        ModelAnalysisQueryDto queryDto = ModelAnalysisQueryDto.builder().modelId(model.getId()).status(AnalysisStatus.APPROVED.getCode()).stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).build();
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryByModel(queryDto);
        if (ObjectUtil.isNotEmpty(modelAnalysis)) {
            List<ModelAnalysisProcess> analysisProcesses = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId()).modelId(model.getId()).build());
            if (CollUtil.isNotEmpty(analysisProcesses)) {
                int sum = analysisProcesses.stream().mapToInt(ModelAnalysisProcess::getStandTime).sum();
                //sah标准小时
                sah = BigDecimal.valueOf(sum)
                        .divide(BigDecimal.valueOf(analysisProcesses.size()), 3, RoundingMode.HALF_UP)
                        .divide(BigDecimal.valueOf(3600), 3, RoundingMode.HALF_UP);
            }
        }
        return sah;
    }

    /**
     * 获取订单收货仓数据
     * @param orderList
     * @return
     */
    private Map<String, DataReceiveWarehouseViewDto> getStringDataReceiveWarehouseViewDtoMap(List<Order> orderList) {
        Map<String, DataReceiveWarehouseViewDto> warehouseViewDtoMap = new HashMap<>();
        List<String> warehouseIdList = orderList.stream().map(Order::getWarehouseId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(warehouseIdList) && warehouseIdList.size() > 0) {
            List<DataReceiveWarehouseViewDto> warehouseViewDtos = dataReceiveWarehouseClient.queryList(DataReceiveWarehouseQueryDto.builder().idList(warehouseIdList).build());
            if (CollUtil.isNotEmpty(warehouseViewDtos)) {
                warehouseViewDtoMap = warehouseViewDtos.stream().collect(Collectors.toMap(DataReceiveWarehouseViewDto::getId, Function.identity()));
            }
        }
        return warehouseViewDtoMap;
    }


    /**
     * //筛选订单交期范围内的班组
     * //1、筛选不到则，随机一个
     * //2、筛选出来之后，（在订单对应款、品牌、阶段等）进行匹配产线
     * // 按照权重来设置匹配产线
     * <p>
     * //最后匹配不到随机
     * <p>
     * //筛选开始排产时间在订单交期范围的班组
     * //筛选产量达到订单交期数量的班组
     * //1、无达标班组（取预产量最大的班组）
     * //班组效率优先
     * //班组空挡时间优选
     * //班组款式品类定位顺序优先
     * //班组顺序优先
     * 保存主计划数据 (新规则) todo  待完成
     *
     * @param waitOrderPoolIdList 合并订单主id
     */
    public void saveMasterPlanNew(List<String> waitOrderPoolIdList) {


        //1、前置预排产数据查询处理
        //订单合并主数据
        //查询待排订单池明细数据(校验订单交期是否是正常的)
        WaitOrderPoolItemQueryDto poolItemQueryDto = WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build();
        poolItemQueryDto.setSortColumn("-orderDeliveryTime");
        List<WaitOrderPoolItem> itemViewDtos = waitOrderPoolItemBiz.queryList(poolItemQueryDto);
        //校验订单交期、预排产数量、班组排班日历 空值判断
        checkDateTime(itemViewDtos);


        //待排订单池按照最早排产时间查询
        WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolQueryDto.builder().idList(waitOrderPoolIdList).build();
        //1、待排合并订单池列表，按照订单交期最早的排序
        poolQueryDto.setSortColumn("+firstOrderDeliveryTime");
        List<WaitOrderPool> waitOrderPools = waitOrderPoolBiz.queryList(poolQueryDto);

        //2、计算同交期取总SAH最大值 SAH*订单数
        Map<LocalDate, List<WaitOrderPool>> firstOrderDeliveryTimeGroup = waitOrderPools.stream().collect(Collectors.groupingBy(WaitOrderPool::getFirstOrderDeliveryTime, LinkedHashMap::new, Collectors.toList()));

        List<WaitOrderPool> poolArrayList = getWaitOrderPoolList(waitOrderPools, firstOrderDeliveryTimeGroup);


        LinkedHashMap<String, List<WaitOrderPoolItem>> waitOrderPoolIdGroup = itemViewDtos.stream().collect(Collectors.groupingBy(WaitOrderPoolItem::getWaitOrderPoolId, LinkedHashMap::new, Collectors.toList()));
        //遍历已经经过处理排序的待排订单合并数据
        for (WaitOrderPool waitOrderPool : poolArrayList) {

            //校验SAH是否是空或者0,如果是不让设置，让他们自己修改
            if (waitOrderPool.getSah() == null || waitOrderPool.getSah().compareTo(BigDecimal.ZERO) == 0) {
                throw new ServiceException(waitOrderPool.getModelCode() + ":SAH为0不可预排产,请修改");
            }

            //按照订单交期数顺序排序
            List<WaitOrderPoolItem> itemList = waitOrderPoolIdGroup.get(waitOrderPool.getId()).stream().sorted(Comparator.comparing(WaitOrderPoolItem::getOrderDeliveryTime)).toList();
            //当前待排订单预排订单产量
            int totalBudgetOrderNum = itemList.stream().mapToInt(WaitOrderPoolItem::getBudgetOrderNum).sum();
            //订单明细最晚订单交期
            LocalDate lastOrderDeliveryTime = waitOrderPool.getLastOrderDeliveryTime();

            //3、先查询主计划有没有产线在做当前款(绑定计划、或执行中)
            List<MasterPlan> masterPlans = masterPlanBiz.queryList(MasterPlanQueryDto.builder().modelCode(waitOrderPool.getModelCode()).build());
            if (CollUtil.isNotEmpty(masterPlans)) {
                //过滤 绑定计划、执行中计划
                List<MasterPlan> filterMasterPlanList = masterPlans.stream().filter(f -> f.getLockState().equals(BooleanEnum.YES.getCode().intValue()) || f.getPlanStatus().equals(ProduceMasterPlanStatus.EXECUTE.getCode())).toList();
                //3.1 存在绑定计划、执行中计划
                if (CollUtil.isNotEmpty(filterMasterPlanList)) {
                    List<String> lineidList = filterMasterPlanList.stream().map(MasterPlan::getHangerLineId).toList();

//                    List<SchedulingLineDate> lineDates = schedulingLineDateBiz.queryList(SchedulingLineDateQueryDto.builder().lineIdList(lineidList).build());
                    List<TeamPositioning> lineDates = getTeamPositioningList(filterMasterPlanList, lineidList);

                    //3.1.1、全部排产完(生成 主计划)
                    //计算是否能再订单交期完成
                    boolean completeBoolean = isCompleteBoolean(waitOrderPool, itemList, totalBudgetOrderNum, lastOrderDeliveryTime, lineDates);


                    //3.1.2、筛选其他满足条件的班组
                    if (!completeBoolean) {
                        schedulingCount(waitOrderPool, itemList, totalBudgetOrderNum, lastOrderDeliveryTime);
                    }
                } else {
                    //主计划查询不到已经锁定或者执行中的，按照其他逻辑来处理
                    schedulingCount(waitOrderPool, itemList, totalBudgetOrderNum, lastOrderDeliveryTime);
                }
            } else {
                //4、当前没有绑定数据，筛选其他满足条件的数据
                schedulingCount(waitOrderPool, itemList, totalBudgetOrderNum, lastOrderDeliveryTime);
            }
        }
    }

    private List<TeamPositioning> getTeamPositioningList(List<MasterPlan> filterMasterPlanList, List<String> lineidList) {
        List<TeamPositioning> lineDates = teamPositioningBiz.queryList(TeamPositioningQueryDto.builder().lineIdList(lineidList).build());
        if (CollUtil.isEmpty(lineDates)) {
            String joining = filterMasterPlanList.stream().map(MasterPlan::getHangerLineName).collect(Collectors.joining(","));
            throw new ServiceException("主数据分配的产线:" + joining + ",班组定位未设置");
        }
        List<TeamPositioning> teamPositionings = lineDates.stream().filter(f -> f.getCustomizeTime() == null && f.getStartTime() == null).toList();
        if (CollUtil.isNotEmpty(teamPositionings)) {
            String joining = teamPositionings.stream().map(TeamPositioning::getLineName).collect(Collectors.joining(","));
            throw new ServiceException("主数据分配的产线:" + joining + ",班组排产时间未设置");
        }
        return lineDates;
    }

    private boolean isCompleteBoolean(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, int totalBudgetOrderNum, LocalDate lastOrderDeliveryTime, List<TeamPositioning> lineDates) {
        boolean completeBoolean = Boolean.FALSE;
        for (TeamPositioning lineDate : lineDates) {
            //计算日期时间
            LocalDate calculateDate = lineDate.getCustomizeTime();
            if (lineDate.getStartTime() != null && lineDate.getStartTime().compareTo(lineDate.getCustomizeTime()) > 0) {
                calculateDate = lineDate.getStartTime();
            }

            //班组排产最晚时间
            if (calculateDate.compareTo(lastOrderDeliveryTime) < 0) {
                //可排天数
                int days = Period.between(calculateDate, lastOrderDeliveryTime).getDays();

                //班组计划日产量 todo 到时候需要找出日产量来源
                BigDecimal tenHoursEfficiency = BigDecimal.ZERO;
                OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
                efficiencyQueryDto.setTeamPositioningId(lineDate.getId());
                efficiencyQueryDto.setDataStyleClassifyId(waitOrderPool.getStyleClassifyId());
                efficiencyQueryDto.setLtOrderQuantity(waitOrderPool.getTotalOrderNum());
                efficiencyQueryDto.setSortColumn("-orderQuantity");
                OrderEfficiency orderEfficiency = orderEfficiencyBiz.queryByModel(efficiencyQueryDto);
                if (ObjectUtil.isEmpty(orderEfficiency)) {
                    OrderEfficiency orderEfficiency1 = orderEfficiencyBiz.queryByModel(OrderEfficiencyQueryDto.builder().dataStyleClassifyId("ALL").teamPositioningId(lineDate.getId()).build());
                    if (ObjectUtil.isNotEmpty(orderEfficiency1)) {
                        tenHoursEfficiency = orderEfficiency1.getTenHoursEfficiency();
                    }
                } else {
                    tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
                }
                int dayYield = 0;
                if (waitOrderPool.getSah().compareTo(BigDecimal.ZERO) != 0) {
                    //人数 * 效率 * 10小时 除以  sah
                    dayYield = BigDecimal.valueOf(lineDate.getPeopleNumber()).multiply(tenHoursEfficiency).multiply(BigDecimal.valueOf(10)).divide(waitOrderPool.getSah(), 0, RoundingMode.HALF_UP).intValue();
                }
                //预产量
                int lineYield = days * dayYield;

                //剩余时间计算的产量 > 订单数量 ---> 说明当前产线可以生成这个订单数据
                if (lineYield > totalBudgetOrderNum) {
                    //当前产线可直接完成对应订单，直接分配数据
                    randomAllocationLine(Collections.singletonList(lineDate), waitOrderPool, itemList);
                    completeBoolean = Boolean.TRUE;
                    break;
                }
            }
        }
        return completeBoolean;
    }

    private List<WaitOrderPool> getWaitOrderPoolList(List<WaitOrderPool> waitOrderPools, Map<LocalDate, List<WaitOrderPool>> firstOrderDeliveryTimeGroup) {
        List<WaitOrderPool> poolArrayList = new ArrayList<>(waitOrderPools.size());
        if (firstOrderDeliveryTimeGroup.size() != waitOrderPools.size()) {
            //重新计算 总SAH最大值
            for (Map.Entry<LocalDate, List<WaitOrderPool>> listEntry : firstOrderDeliveryTimeGroup.entrySet()) {
                List<WaitOrderPool> orderPools = listEntry.getValue();
                //没有同等交期的数据不需要计算  总SAH值
                if (orderPools.size() > 1) {
                    //订单总数还是预排总数？
                    List<WaitOrderPool> orderPoolList = orderPools.stream().sorted(Comparator.comparing(m -> m.getSah().multiply(BigDecimal.valueOf(m.getTotalOrderNum())))).toList();
                    poolArrayList.addAll(orderPoolList);
                } else {
                    poolArrayList.addAll(orderPools);
                }
            }
        } else {
            //没有相同订单交期时间不需要重新计算
            poolArrayList = waitOrderPools;
        }
        return poolArrayList;
    }

    private void checkDateTime(List<WaitOrderPoolItem> itemViewDtos) {
        itemViewDtos.forEach(f -> {
            if (f.getOrderDeliveryTime() == null) {
                throw new ServiceException("订单交期未设置，预排产失败!");
            }
            if (f.getBudgetOrderNum() == null) {
                throw new ServiceException("预排产数量未设置，预排产失败!");
            }
        });
    }


    /**
     * 预排产计算 筛选对应的产线数据
     *
     * @param waitOrderPool
     * @param itemList
     * @param totalBudgetOrderNum
     * @param lastOrderDeliveryTime
     */
    private void schedulingCount(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, int totalBudgetOrderNum, LocalDate lastOrderDeliveryTime) {

        //查询所有符合条件时间的产线
        List<TeamPositioning> otherLineDates = getOtherLineDates(lastOrderDeliveryTime, waitOrderPool);

        //3.1.2.2 筛选预产量达到订单交期数量的班组
        //筛选预产量达到订单交期数量的班组  (预产量= 计划日目标产量 * 可排产天数)
        //计划日目标产量 = 班组人数 * 款SAH * 10小时效率 todo ?
        AtomicReference<TeamPositioning> maxSchedulingLineDate = new AtomicReference<>();
        AtomicReference<Integer> maxNum = new AtomicReference<>(0);
        //班组定位初始化
        List<TeamPositioning> schedulingLineDates = getSchedulingLineDates(waitOrderPool, totalBudgetOrderNum, lastOrderDeliveryTime, otherLineDates, maxNum, maxSchedulingLineDate);

        //3.1.2.3 没有达标班组, 直接取最大数量班组 或者随机
        if (CollUtil.isEmpty(schedulingLineDates)) {
            notSchedulingLineDateSetLine(waitOrderPool, itemList, otherLineDates, maxSchedulingLineDate);
            //随机处理玩直接返回
            return;
        }

        //3.1.2.4 无达标班组, 取预产量最大的班组  没有匹配的 预产量直接取产量最大的班组
        //3.1.2.4.1 查询符合条件的班组定位
        if (checkFilterLineDateList(waitOrderPool, itemList, schedulingLineDates)) {
            return;
        }


        //3.1.2.4.2 班组查询权重(正序排序)
        SchedulingWeightQueryDto schedulingWeightQueryDto = SchedulingWeightQueryDto.builder().build();
        schedulingWeightQueryDto.setSortColumn("+sort");
        List<SchedulingWeight> schedulingWeights = schedulingWeightBiz.queryList(schedulingWeightQueryDto);
        //班组权重未设置(随机处理)
        //查询权重，没有就按照随机来　
        if (CollUtil.isEmpty(schedulingWeights)) {
            randomAllocationLine(schedulingLineDates, waitOrderPool, itemList);
            return;
        }




        //3.1.2.4.3 按照班组定位遍历处理符合条件的班组
        List<TeamPositioning> filterateLineList = new ArrayList<>();
        for (SchedulingWeight schedulingWeight : schedulingWeights) {

            //优先权重规则,查询权重类型
            Integer priorityRule = schedulingWeight.getPriorityRule();


            //3.1.2.4.4 权重 = 随机
            if (priorityRule.equals(PriorityRuleEnum.RANDOM.getCode())) {
                filterateLineList.addAll(schedulingLineDates);
                break;
            }


            //3.1.2.4.5 权重 = 班组效率
            //班组效率
            if (priorityRule.equals(PriorityRuleEnum.TEAM_EFFICIENCY.getCode())) {

                //过滤出符合前置条件班组去班组定位查
                List<String> lineIdList = getLineIdList(schedulingLineDates, filterateLineList);

                //根据产线寻找符合的班组定位
                List<TeamPositioning> teamPositionings = teamPositioningBiz.queryList(TeamPositioningQueryDto.builder().lineIdList(lineIdList).build());
                List<String> teamPositioningIdList = teamPositionings.stream().map(TeamPositioning::getLineId).toList();
                //班组效率(符合班组定位主键、款式品类)
                OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
                efficiencyQueryDto.setTeamPositioningIdList(teamPositioningIdList);
                efficiencyQueryDto.setDataStyleClassifyId(waitOrderPool.getStyleClassifyId());
                efficiencyQueryDto.setLtOrderQuantity(waitOrderPool.getTotalOrderNum());
                efficiencyQueryDto.setSortColumn("-orderQuantity");
                List<OrderEfficiency> orderEfficiencies = orderEfficiencyBiz.queryList(efficiencyQueryDto);
                //没有设置效率
                if (CollUtil.isEmpty(orderEfficiencies)) {
                    //没有设置班组效率(返回进入下一个班组处理)
                    continue;
                }

                //只过滤出一个产线,直接返回不需要再处理
                if (orderEfficiencies.size() == 1) {
                    List<String> fileterLineIdList = orderEfficiencies.stream().map(OrderEfficiency::getLineId).toList();
                    filterateLineList = schedulingLineDates.stream().filter(f -> fileterLineIdList.contains(f.getLineId())).toList();
                    break;
                }

                //过滤班组效率数据
                List<TeamPositioning> filterList = getTeamPositioningList(schedulingLineDates, filterateLineList, orderEfficiencies);
                filterateLineList.clear();
                filterateLineList.addAll(filterList);
                //只剩一条数据,结束权重筛选
                if (filterateLineList.size() == 1) {
                    break;
                }
            }


            //3.1.2.4.6 权重 = 班组空挡时间
            List<TeamPositioning> filterLineList1 = getTeamPositioningList(lastOrderDeliveryTime, schedulingLineDates, filterateLineList, priorityRule);
            filterateLineList.clear();
            filterateLineList.addAll(filterLineList1);
            if (filterateLineList.size() == 1) {
                break;
            }


            //3.1.2.4.7 权重 = 班组款式品类定位顺序
            List<TeamPositioning> filterLineList2 = getTeamPositioningList(waitOrderPool, schedulingLineDates, filterateLineList, priorityRule);
            filterateLineList.clear();
            filterateLineList.addAll(filterLineList2);
            if (filterateLineList.size() == 1) {
                break;
            }


            //班组顺序排序
            List<TeamPositioning> filterLineList3 = getFilterateLineList(waitOrderPool, itemList, schedulingLineDates, filterateLineList, priorityRule);
            filterateLineList.clear();
            filterateLineList.addAll(filterLineList3);
            if (filterateLineList.size() == 1) {
                break;
            }
        }

        //按照查询出来的数据随机分配即可
        randomAllocationLine(filterateLineList, waitOrderPool, itemList);
    }

    private List<String> getLineIdList(List<TeamPositioning> schedulingLineDates, List<TeamPositioning> filterateLineList) {
        List<String> lineIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(filterateLineList)) {
            lineIdList = filterateLineList.stream().map(TeamPositioning::getLineId).toList();
        } else {
            lineIdList = schedulingLineDates.stream().map(TeamPositioning::getLineId).toList();
        }
        return lineIdList;
    }

    private boolean checkFilterLineDateList(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, List<TeamPositioning> schedulingLineDates) {
        List<String> lineIds = getLineIdList(waitOrderPool);
        if (CollUtil.isNotEmpty(lineIds)) {
            List<TeamPositioning> filterLineDateList = schedulingLineDates.stream().filter(f -> lineIds.contains(f.getLineId())).toList();
            //查询不到匹配的班组定位,选取其中随机一个数据优化
            if (CollUtil.isEmpty(filterLineDateList)) {
                randomAllocationLine(schedulingLineDates, waitOrderPool, itemList);
                return true;
            }

        }
        return false;
    }

    private List<TeamPositioning> getTeamPositioningList(List<TeamPositioning> schedulingLineDates,
                                                         List<TeamPositioning> filterateLineList, Integer priorityRule) {
        if (priorityRule.equals(PriorityRuleEnum.RANDOM.getCode())) {

            if (CollUtil.isNotEmpty(filterateLineList)) {
                //原先权重已经过滤出最优产线直接返回 结束当前循环
                return null;
            }
            //随机类型,  产线随机处理
//            filterateLineList = schedulingLineDates;
            //随机直接返回(结束当前循环)
//            return null;
            return schedulingLineDates;
        }
        return filterateLineList;
    }

    private List<TeamPositioning> getTeamPositioningList(List<TeamPositioning> schedulingLineDates, List<TeamPositioning> filterateLineList, List<OrderEfficiency> orderEfficiencies) {
        //过滤符合效率条件的班组(因为设计问题只能多次筛选过滤)
        LinkedHashMap<String, List<OrderEfficiency>> linkedHashMap = orderEfficiencies.stream().collect(Collectors.groupingBy(OrderEfficiency::getId, LinkedHashMap::new, Collectors.toList()));
        //过滤最接近订单数量的效率 (产线效率列表)
        List<OrderEfficiency> efficiencies = new ArrayList<>(linkedHashMap.size());
        for (Map.Entry<String, List<OrderEfficiency>> entry : linkedHashMap.entrySet()) {
            OrderEfficiency efficiency = entry.getValue().stream().sorted(Comparator.comparing(OrderEfficiency::getTenHoursEfficiency).reversed()).iterator().next();
            efficiencies.add(efficiency);
        }

        //班组效率排序(效率最大的排前面)
        List<OrderEfficiency> efficiencyList = efficiencies.stream().sorted(Comparator.comparing(OrderEfficiency::getTenHoursEfficiency).reversed()).toList();
        //拿出第一个效率数据
        OrderEfficiency efficiency = efficiencyList.iterator().next();
        //比较是否 是否有多个效率同样的产线
        List<String> eqLineIdList = efficiencyList.stream().filter(f -> f.getTenHoursEfficiency().compareTo(efficiency.getTenHoursEfficiency()) == 0).map(OrderEfficiency::getLineId).collect(Collectors.toList());

        //已有过滤产线数据
        if (CollUtil.isNotEmpty(filterateLineList)) {
            filterateLineList = filterateLineList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        } else {
            filterateLineList = schedulingLineDates.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        }
        return filterateLineList;
    }

    private List<TeamPositioning> getTeamPositioningList(LocalDate lastOrderDeliveryTime,
                                                         List<TeamPositioning> schedulingLineDates,
                                                         List<TeamPositioning> filterateLineList, Integer priorityRule) {
        if (priorityRule.equals(PriorityRuleEnum.TEAM_IDLE_TIME.getCode())) {
           return getTeamIdleTimeLineList(lastOrderDeliveryTime, filterateLineList, schedulingLineDates);
        }
        return filterateLineList;
    }

    private List<TeamPositioning> getTeamPositioningList(WaitOrderPool waitOrderPool, List<TeamPositioning> schedulingLineDates, List<TeamPositioning> filterateLineList, Integer priorityRule) {
        if (priorityRule.equals(PriorityRuleEnum.TEAM_STYLE_CATEGORY_ORDER.getCode())) {
            return getTeamStyleCategoryOrderLineList(waitOrderPool, filterateLineList, schedulingLineDates);
        }
        return filterateLineList;
    }

    private List<TeamPositioning> getFilterateLineList(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, List<TeamPositioning> schedulingLineDates, List<TeamPositioning> filterateLineList, Integer priorityRule) {
        if (priorityRule.equals(PriorityRuleEnum.TEAM_ORDER.getCode())) {
            return getTeamOrderLineList(waitOrderPool, itemList, filterateLineList, schedulingLineDates);
        }
        return filterateLineList;
    }

    private void notSchedulingLineDateSetLine(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, List<TeamPositioning> otherLineDates, AtomicReference<TeamPositioning> maxSchedulingLineDate) {
        if (maxSchedulingLineDate.get() != null) {
            randomAllocationLine(Collections.singletonList(maxSchedulingLineDate.get()), waitOrderPool, itemList);
        } else {
            randomAllocationLine(otherLineDates, waitOrderPool, itemList);
        }
    }

//    private List<TeamPositioning> getOtherLineDates(WaitOrderPool waitOrderPool, List<TeamPositioning> otherLineDates) {
//        //查询符合所有条件的班组
//        List<String> filterLineIdList = getLineIdList(waitOrderPool);
//        //这一步骤其实不会判空的
//        if (CollUtil.isNotEmpty(filterLineIdList)) {
//            List<TeamPositioning> teamPositionings = otherLineDates.stream().filter(f -> filterLineIdList.contains(f.getLineId())).toList();
//            if (CollUtil.isNotEmpty(teamPositionings)) {
//                otherLineDates = teamPositionings;
//            }
//
//        }
//        return otherLineDates;
//    }

    private List<TeamPositioning> getTeamOrderLineList(WaitOrderPool waitOrderPool, List<WaitOrderPoolItem> itemList, List<TeamPositioning> filterateLineList, List<TeamPositioning> schedulingLineDates) {
        if (CollUtil.isNotEmpty(filterateLineList)) {
            filterateLineList = filterateLineList.stream().sorted(Comparator.comparing(TeamPositioning::getSequence)).toList();
        } else {
            filterateLineList = schedulingLineDates.stream().sorted(Comparator.comparing(TeamPositioning::getSequence)).toList();
        }

        //如果按照班组顺序来，取第一个即可
        TeamPositioning teamPositioning = filterateLineList.get(0);
        List<TeamPositioning> teamPositionings = filterateLineList.stream().filter(f -> f.getSequence().equals(teamPositioning.getSequence())).toList();
        if (teamPositionings.size() == 1) {
//            randomAllocationLine(Collections.singletonList(teamPositioning), waitOrderPool, itemList);
            return List.of(teamPositioning);
        }

        return teamPositionings;
    }

    private List<TeamPositioning> getTeamStyleCategoryOrderLineList(WaitOrderPool waitOrderPool, List<TeamPositioning> filterateLineList, List<TeamPositioning> schedulingLineDates) {
        List<String> lineIdList = getLineIdList(schedulingLineDates, filterateLineList);

        List<TeamPositioning> teamPositioningList = teamPositioningBiz.queryList(TeamPositioningQueryDto.builder().lineIdList(lineIdList).build());
        //过滤出来排序数据
        List<SchedulingLineDateViewDto> lineDateViewDtos = teamPositioningList.stream().map(m -> {

            SchedulingLineDateViewDto dateViewDto = SchedulingLineDateViewDto.builder().build();
            dateViewDto.setLineId(m.getLineId());

            String dataStyleClassifyId = m.getDataStyleClassifyId();
            if (dataStyleClassifyId.equals("ALL")) {
                dateViewDto.setStyleClassifyIdNum(1);
            }
            List<String> dataStyleClassifyIdList = Arrays.stream(dataStyleClassifyId.split(",")).toList();
            //品类排序(初始化数据按照最高来)
            int index = 999;
            for (int i = 0; i < dataStyleClassifyIdList.size(); i++) {
                if (dataStyleClassifyIdList.get(i).equals(waitOrderPool.getStyleClassifyId())) {
                    index = i + 1;
                    break;
                }
            }

            dateViewDto.setStyleClassifyIdNum(index);
            return dateViewDto;
        }).toList();


        //拿第一个相当于品类选的第一个的 进行比较
        SchedulingLineDateViewDto lineDateViewDto = lineDateViewDtos.iterator().next();
        List<String> eqLineIdList = lineDateViewDtos.stream().filter(f -> f.getStyleClassifyIdNum().equals(lineDateViewDto.getStyleClassifyIdNum())).map(SchedulingLineDateViewDto::getLineId).collect(Collectors.toList());

        //已有过滤产线数据
        if (CollUtil.isNotEmpty(filterateLineList)) {
            filterateLineList = filterateLineList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        } else {
            filterateLineList = schedulingLineDates.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        }
        return filterateLineList;
    }

    private static List<TeamPositioning> getTeamIdleTimeLineList(LocalDate lastOrderDeliveryTime, List<TeamPositioning> filterateLineList, List<TeamPositioning> schedulingLineDates) {
        List<TeamPositioning> schedulingLineDateList = filterateLineList;
        if (CollUtil.isEmpty(filterateLineList)) {
            schedulingLineDateList = schedulingLineDates;
        }

        List<SchedulingLineDateViewDto> lineDateViewDtos = schedulingLineDateList.stream().map(m -> {
            //计算日期时间
            LocalDate calculateDate = m.getCustomizeTime();
            if (m.getStartTime() != null && m.getStartTime().compareTo(m.getCustomizeTime()) > 0) {
                calculateDate = m.getStartTime();
            }

            long daysBetween = ChronoUnit.DAYS.between(lastOrderDeliveryTime, calculateDate);
            SchedulingLineDateViewDto lineDateViewDto = SchedulingLineDateViewDto.builder().build();
            lineDateViewDto.setLineId(m.getLineId());
            lineDateViewDto.setSpareDay((int) daysBetween);
            return lineDateViewDto;

        }).sorted(Comparator.comparing(SchedulingLineDateViewDto::getSpareDay).reversed()).toList();


        //拿第一个相当于空档期最大的进行比较
        SchedulingLineDateViewDto lineDateViewDto = lineDateViewDtos.iterator().next();
        List<String> eqLineIdList = lineDateViewDtos.stream().filter(f -> f.getSpareDay().equals(lineDateViewDto.getSpareDay())).map(SchedulingLineDateViewDto::getLineId).collect(Collectors.toList());


        //已有过滤产线数据
        if (CollUtil.isNotEmpty(filterateLineList)) {
            filterateLineList = filterateLineList.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        } else {
            filterateLineList = schedulingLineDates.stream().filter(f -> eqLineIdList.contains(f.getLineId())).toList();
        }
        return filterateLineList;
    }

    private List<TeamPositioning> getSchedulingLineDates(WaitOrderPool waitOrderPool, int totalBudgetOrderNum, LocalDate lastOrderDeliveryTime, List<TeamPositioning> otherLineDates, AtomicReference<Integer> maxNum, AtomicReference<TeamPositioning> maxSchedulingLineDate) {
        List<TeamPositioning> schedulingLineDates = otherLineDates.stream().filter(lineDate -> {
            //计算日期时间
            LocalDate calculateDate = lineDate.getCustomizeTime();
            if (lineDate.getStartTime() != null && lineDate.getStartTime().compareTo(lineDate.getCustomizeTime()) > 0) {
                calculateDate = lineDate.getStartTime();
            }

            //可排天数
            int days = Period.between(calculateDate, lastOrderDeliveryTime).getDays() + 1;
            //班组计划日产量 todo 到时候需要找出日产量来源  ----> 计算规则可能有问题
            //（10小时计划效率*人数*上班时长/SAH ）
            //计划日目标产量 = 班组人数 * 款SAH * 10小时效率 todo ?
            //班组效率(符合班组定位主键、款式品类)
            //效率默认百分之百
            BigDecimal tenHoursEfficiency = BigDecimal.valueOf(100);

            OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
            efficiencyQueryDto.setTeamPositioningId(lineDate.getId());
            efficiencyQueryDto.setDataStyleClassifyId(waitOrderPool.getStyleClassifyId());
            efficiencyQueryDto.setLtOrderQuantity(waitOrderPool.getTotalOrderNum());
            efficiencyQueryDto.setSortColumn("-orderQuantity");
            OrderEfficiency orderEfficiency = orderEfficiencyBiz.queryByModel(efficiencyQueryDto);
            if (ObjectUtil.isEmpty(orderEfficiency)) {
                OrderEfficiency orderEfficiency1 = orderEfficiencyBiz.queryByModel(OrderEfficiencyQueryDto.builder().dataStyleClassifyId("ALL").teamPositioningId(lineDate.getId()).build());
                if (ObjectUtil.isNotEmpty(orderEfficiency1)) {
                    tenHoursEfficiency = orderEfficiency1.getTenHoursEfficiency();
                }
            } else {
                tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
            }
            int dayYield = 0;
            if (waitOrderPool.getSah().compareTo(BigDecimal.ZERO) != 0) {
                dayYield = BigDecimal.valueOf(lineDate.getPeopleNumber()).multiply(tenHoursEfficiency).multiply(BigDecimal.valueOf(10)).divide(waitOrderPool.getSah(), 0, RoundingMode.HALF_UP).intValue();
            }

            //预产量
            int lineYield = days * dayYield;

            //筛选出其中最大的产线,防止过滤不出对应的产线直接取当前产线
            if (lineYield > maxNum.get()) {
                maxNum.set(lineYield);
                maxSchedulingLineDate.set(lineDate);
            }

            if (lineYield > totalBudgetOrderNum) {
                return true;
            }
            return false;
        }).toList();
        return schedulingLineDates;
    }

    private List<TeamPositioning> getOtherLineDates(LocalDate lastOrderDeliveryTime, WaitOrderPool waitOrderPool) {

        //3.1.2.1 筛选开始排产时间在订单交期范围的班组 （因为会存在 自定义时间和已排产开始时间 不同取最晚的）
        QueryWrapper<TeamPositioning> dateQueryWrapper = new QueryWrapper<>();
        dateQueryWrapper.and(q -> {
            q.or(j -> {
                j.le("customize_time", lastOrderDeliveryTime);
            });
            q.or(j -> {
                j.le("start_time", lastOrderDeliveryTime);
            });
        });


        List<TeamPositioning> positionings = teamPositioningBiz.queryByWrapper(dateQueryWrapper);
        if (CollUtil.isEmpty(positionings)) {
            throw new ServiceException(lastOrderDeliveryTime + ",订单交期匹配不到班组排班日期未设置，预排产失败!");
        }
        //需要过滤一下符合条件的数据
        List<TeamPositioning> otherLineDates = positionings.stream().filter(f -> {

            LocalDate filterDate = f.getCustomizeTime();
            if (f.getStartTime() != null) {
                filterDate = f.getStartTime();
            }

            //因为会查到没有设置规则的数据
            if (StrUtil.isBlank(f.getBrandId())
                    || StrUtil.isBlank(f.getDataStyleClassifyId())
                    || StrUtil.isBlank(f.getStageDictionaryDetailCode())
                    || StrUtil.isBlank(f.getUdClothingDictionaryDetailCode())
                    || StrUtil.isBlank(f.getKnitWovenDictionaryDetailCode())) {
                return false;
            }


            return filterDate.compareTo(lastOrderDeliveryTime) <= 0;
        }).toList();
        if (CollUtil.isEmpty(otherLineDates)) {
            throw new ServiceException("没有匹配规则的班组定位!");
        }


        //查询符合所有条件的班组
        List<String> filterLineIdList = getLineIdList(waitOrderPool);
        //这一步骤其实不会判空的
        if (CollUtil.isNotEmpty(filterLineIdList)) {
            List<TeamPositioning> teamPositionings = otherLineDates.stream().filter(f -> filterLineIdList.contains(f.getLineId())).toList();
            if (CollUtil.isNotEmpty(teamPositionings)) {
                otherLineDates = teamPositionings;
            }

        }
        return otherLineDates;

//        return otherLineDates;
    }

}
