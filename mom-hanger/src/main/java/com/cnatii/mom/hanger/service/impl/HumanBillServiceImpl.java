package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.HumanBillBiz;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.RankBiz;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.entity.ReceiveLog;
import com.cnatii.mom.hanger.service.HumanBillService;
import com.cnatii.mom.hanger.service.ReceiveLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

/**
 * <p>
 * 手工打菲 服务实现类
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Service
public class HumanBillServiceImpl implements HumanBillService {
    @Resource
    private HumanBillBiz humanBillBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private ReceiveLogService receiveLogService;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private RankBiz rankBiz;

    /**
     * 新增手工打菲
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(HumanBillAddDto addDto) {
        // 1.根据产线ID查询对应的产线信息
        Line line = lineBiz.queryById(addDto.getLineId());

        if (line == null || Optional.ofNullable(line).isEmpty()) {
            throw new ServiceException("产线不存在");
        }

        addDto.setLineCode(line.getLineCode());
        addDto.setLineName(line.getLineName());

        // 2.新增手工打菲
        return humanBillBiz.add(addDto);
    }

    /**
     * 编辑手工打菲产线信息
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateLine(HumanBillModifyDto modifyDto) {

        HumanBill humanBill = humanBillBiz.queryById(modifyDto.getId());
        if (Objects.isNull(humanBill)) {
            throw new ServiceException("手工打菲信息不存在");
        }
        if (humanBill.getMakeStatus()) {
            throw new ServiceException("手工打菲已生成单件流，无法编辑");
        }
        if (StrUtil.isBlank(modifyDto.getLineId())) {
            throw new ServiceException("手工打菲产线未选择");
        }

        // 1.根据产线ID查询对应的产线信息
        Line line = lineBiz.queryById(modifyDto.getLineId());
        if (Objects.isNull(line)) {
            throw new ServiceException("产线不存在");
        }
        modifyDto.setLineCode(line.getLineCode());
        modifyDto.setLineName(line.getLineName());

        return humanBillBiz.update(modifyDto);
    }

    /**
     * 手工校准菲票信息
     *
     * @param id
     * @return
     */
    @Override
    public Boolean alignBill(String id) {
        // 1.根据手工打菲ID查询手工打菲信息
        HumanBill humanBill = humanBillBiz.queryById(id);

        if (humanBill == null || Optional.ofNullable(humanBill).isEmpty()) {
            throw new ServiceException("手工打菲信息不存在");
        }

        if (StrUtil.isBlank(humanBill.getLineId())) {
            throw new ServiceException("手工打菲产线未维护");
        }

        // 2.更新单件流表|更新日产量报表|更新领裁日志表
        // 3.更新手工打菲同步菲票状态
        humanBill.setAlignStatus(Boolean.TRUE);
        humanBill.setAlignUpdater(LoginHelper.getUsername());
        humanBill.setAlignTime(LocalDateTime.now());

        if (humanBillBiz.updateById(humanBill)) {
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
    }

    /**
     * 生成单件流
     *
     * @param id
     * @return
     */
    @Override
    public Boolean makeSingleFlow(String id) {
        // 1.根据手工打菲ID查询手工打菲信息
        HumanBill humanBill = humanBillBiz.queryById(id);

        if (humanBill == null || Optional.ofNullable(humanBill).isEmpty()) {
            throw new ServiceException("手工打菲信息不存在");
        }
        if (StrUtil.isBlank(humanBill.getLineId())) {
            throw new ServiceException("手工打菲产线未维护");
        }

        // 2.批量初始化需要生成的单件流
        List<HangerSingleFlowAddDto> addSingleFlowDtoList = getHangerSingleFlowAddDtos(humanBill);

        // 3.保存对应的单件流
        if (!singleFlowBiz.batchAdd(addSingleFlowDtoList)) {
            return Boolean.FALSE;
        }

        // 4.添加领裁日志
        ReceiveLog receiveLog = ReceiveLog.builder()
                .articleNo(humanBill.getArticleNo())
                .lineId(humanBill.getLineId())
                .lineCode(humanBill.getLineCode())
                .lineName(humanBill.getLineName())
                .printId(humanBill.getId())
                .num(humanBill.getNumber())
                .build();

        if (!receiveLogService.addReceiveLog(receiveLog)) {
            return Boolean.FALSE;
        }

        // 5.更新手工打菲生成单件流状态
        humanBill.setMakeStatus(Boolean.TRUE);
        humanBill.setMakeUpdater(LoginHelper.getUsername());
        humanBill.setMakeTime(LocalDateTime.now());

        if (humanBillBiz.updateById(humanBill)) {
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
    }

    /**
     * 生成单件流信息
     *
     * @param humanBill
     * @return
     */
    private List<HangerSingleFlowAddDto> getHangerSingleFlowAddDtos(HumanBill humanBill) {
        List<HangerSingleFlowAddDto> addSingleFlowDtoList = new ArrayList<>();

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(
                ModelColourGroupQueryDto.builder()
                        .colourArticleNo(humanBill.getArticleNo())
                        .build()
        );

        // 根据产线、货号、款号查询人机信息
        Rank rank = rankBiz.queryByModel(RankQueryDto.builder()
                .eqArticleNo(humanBill.getArticleNo())
                .eqLineId(humanBill.getLineId())
                .eqModelCode(humanBill.getModelCode()).build()
        );

        // 根据人机信息获取款式ID
        String modelId = humanBill.getId();
        if (Optional.ofNullable(rank).isPresent()) {
            modelId = rank.getModelId();
        }

        // 循环赋值单件流信息
        for (int i = 1; i <= humanBill.getNumber(); i++) {
            HangerSingleFlowAddDto singleFlowDto = new HangerSingleFlowAddDto();
            singleFlowDto.setSingleFlowCode(generateSingleFlowCode(i));
            singleFlowDto.setSingleFlowStatus(Boolean.FALSE);
            singleFlowDto.setMinPackageId(humanBill.getId());
            singleFlowDto.setLineId(humanBill.getLineId());
            singleFlowDto.setLineCode(humanBill.getLineCode());
            singleFlowDto.setLineName(humanBill.getLineName());
            singleFlowDto.setModelId(modelId);
            singleFlowDto.setModelCode(humanBill.getModelCode());
            singleFlowDto.setModelPartId(humanBill.getId());
            singleFlowDto.setModelPartCode(articleNoIndexPartCode.getOrDefault(humanBill.getArticleNo(), PartCodeStatus.INDEX.getValue()));
            singleFlowDto.setModelPartName("手工单件流");
            singleFlowDto.setArticleNo(humanBill.getArticleNo());
            singleFlowDto.setMeasures(humanBill.getMeasures());
            singleFlowDto.setColor(humanBill.getColor());
            singleFlowDto.setCropTimes(1);
            singleFlowDto.setPartCode(articleNoIndexPartCode.getOrDefault(humanBill.getArticleNo(), PartCodeStatus.INDEX.getValue()));
            singleFlowDto.setMaterialCode("手工单件流");
            singleFlowDto.setMaterialName("手工单件流");
            singleFlowDto.setStyleClassifyName(humanBill.getArticleNo());
            singleFlowDto.setBedNumber(1);
            singleFlowDto.setNextId(humanBill.getNextId());
            singleFlowDto.setPackageNumber("1/1");
            singleFlowDto.setPiecesCopy("1/1");
            singleFlowDto.setPgNumber("1/1");
            singleFlowDto.setNumber(humanBill.getNumber());
            singleFlowDto.setSort(1);
            singleFlowDto.setCode("1" + "-" + humanBill.getNumber());

            addSingleFlowDtoList.add(singleFlowDto);
        }

        return addSingleFlowDtoList;
    }

    /**
     * 生成裁片上架单件流编码
     *
     * @return string
     */
    public static String generateSingleFlowCode(int currentSerialNumber) {
        // 吊挂对应单件流编码标识
        String HANGER_SINGLE_FLOW = "SF";

        // 返回对应的编码值
        return HANGER_SINGLE_FLOW + String.format("%04d", currentSerialNumber);
    }

    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }
}
