package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.CarrierStatus;
import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.CarrierReplaceService;
import com.cnatii.mom.hanger.service.CarrierService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂衣架更换表流水信息 服务实现类
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarrierReplaceServiceImpl implements CarrierReplaceService {

    private final CarrierReplaceBiz carrierReplaceBiz;

    private final CarrierBiz carrierBiz;

    private final CarrierService carrierService;

    private final StationBiz stationBiz;

    private final DoneLogBiz doneLogBiz;

    private final CarrierLogBiz carrierLogBiz;

    private final LineBiz lineBiz;

    private final OverhaulBiz overhaulBiz;

    private final SingleFlowBiz singleFlowBiz;

    /**
     * 衣架更换流水分页查询
     *
     * @param queryCarrierReplaceDto 查询条件
     * @return
     */
    @Override
    public PageInfo<CarrierReplaceViewDto> queryPage(CarrierReplaceQueryDto queryCarrierReplaceDto) {
        PageInfo<CarrierReplaceViewDto> pageInfo = carrierReplaceBiz.queryCarrierReplacePage(queryCarrierReplaceDto);
        if (pageInfo == null) {
            return null;
        }
        List<String> lineIds = pageInfo.getList().stream().map(CarrierReplaceViewDto::getCurrentLineId).collect(Collectors.toList());
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIds).build());
        List<String> stationIds = pageInfo.getList().stream().map(x -> {
            List<String> ids = new ArrayList<>();
            if (CommonStringUtils.isNotBlank(x.getCurrentStationId())) {
                ids.add(x.getCurrentStationId());
            }
            return ids;
        }).flatMap(List::stream).collect(Collectors.toList());
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIds).build());

        for (CarrierReplaceViewDto data : pageInfo.getList()) {
            if (CommonStringUtils.isNotBlank(data.getCurrentLineId())) {
                Line line = lines.stream().filter(s -> s.getId().equals(data.getCurrentLineId())).findFirst().orElse(null);
                if (line != null) {
                    data.setCurrentLine(line.getLineName());
                }
            }
            if (CommonStringUtils.isNotBlank(data.getCurrentStationId())) {
                Station line = stationList.stream().filter(s -> s.getId().equals(data.getCurrentStationId())).findFirst().orElse(null);
                if (line != null) {
                    data.setCurrentStation(line.getStationName());
                }
            }
        }

        return pageInfo;
    }

    /**
     * 衣架更换
     *
     * @param addCarrierReplaceDto 提交衣架数据
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean replaceCarrier(CarrierReplaceAddDto addCarrierReplaceDto) {
        String oldCarrierCode = addCarrierReplaceDto.getOldCarrierCode();
        String newCarrierCode = addCarrierReplaceDto.getNewCarrierCode();
        if (CommonStringUtils.isEmpty(oldCarrierCode) || CommonStringUtils.isEmpty(newCarrierCode)) {
            throw new ServiceException("衣架编号输入不全");
        }

        // 查询旧衣架是否存在
        Carrier oldcarrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(oldCarrierCode).build());
        if (Objects.isNull(oldcarrier)) {
            throw new ServiceException("衣架编码不存在:" + oldCarrierCode);
        }

        // 校验新衣架是否未清空
        Carrier newcarrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(newCarrierCode).build());
        if (!Objects.isNull(newcarrier)) {
            if (CommonStringUtils.isNotEmpty(newcarrier.getSingleFlowId())) {
                throw new ServiceException("衣架还存在单件信息:" + newCarrierCode + ",未清空衣架无法绑定");
            }
        }

        if (Objects.isNull(newcarrier)) {
            newcarrier = this.addCarrier(newCarrierCode, oldcarrier.getCurrentLineId(), oldcarrier.getCurrentStationId());
        }

        // 复制衣架信息
        BeanUtils.copyProperties(oldcarrier, newcarrier, "id", "code");
        carrierBiz.updateById(newcarrier);


        // 更新报工记录数据
        handleDoneLog(oldcarrier, newcarrier);

        // 更新衣架流水表
        handleCarrierLog(oldcarrier, newcarrier);

        // 更新返修记录
        handleOverhaul(oldcarrier, newcarrier);

        // 更新单件流衣架号
        handleSingleFlow(newcarrier);


        // 新增更换衣架操作流水
        Boolean addStatus = addCarrierReplace(oldCarrierCode, newcarrier);
        if (!addStatus) {
            throw new ServiceException("添加衣架更换流水失败");
        }
        // 清除旧衣架信息
        Boolean removeStatus = carrierService.removeCarrierSingleFlow(oldCarrierCode);
        if (!removeStatus) {
            throw new ServiceException("清空旧衣架失败");
        }

        return removeStatus;
    }

    private void handleSingleFlow(Carrier newcarrier) {
        SingleFlow singleFlow = singleFlowBiz.queryById(newcarrier.getSingleFlowId());
        if (Optional.ofNullable(singleFlow).isPresent()) {
            singleFlow.setCarrierCode(newcarrier.getCode());
            singleFlowBiz.updateById(singleFlow);
        }
    }

    private void handleOverhaul(Carrier oldcarrier, Carrier newcarrier) {
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .eqCarrierCode(oldcarrier.getCode())
                .eqSingleFlowId(oldcarrier.getSingleFlowId())
                .build();
        List<Overhaul> overhaulList = overhaulBiz.queryList(queryOverhaulDto);
        if (CollUtil.isNotEmpty(overhaulList)) {
            for (Overhaul overhaul : overhaulList) {
                overhaul.setCarrierCode(newcarrier.getCode());
            }

            overhaulBiz.updateBatchById(overhaulList);
        }
    }

    private void handleCarrierLog(Carrier oldcarrier, Carrier newcarrier) {
        CarrierLogQueryDto carrierLogQueryDto = CarrierLogQueryDto.builder()
                .eqCarrierCode(oldcarrier.getCode())
                .singleFlowId(oldcarrier.getSingleFlowId())
                .build();
        List<CarrierLog> carrierLogList = carrierLogBiz.queryList(carrierLogQueryDto);

        if (CollUtil.isNotEmpty(carrierLogList)) {
            for (CarrierLog carrierLog : carrierLogList) {
                carrierLog.setCarrierId(newcarrier.getId());
                carrierLog.setCarrierCode(newcarrier.getCode());
            }
            carrierLogBiz.updateBatchById(carrierLogList);
        }
    }

    private void handleDoneLog(Carrier oldcarrier, Carrier newcarrier) {
        DoneLogQueryDto queryDtoA = DoneLogQueryDto.builder()
                .eqCarrierId(oldcarrier.getId())
                .eqArticleNo(oldcarrier.getArticleNo())
                .singleFlowId(oldcarrier.getSingleFlowId())
                .build();
        List<DoneLog> doneLogListA = doneLogBiz.queryList(queryDtoA);
        if (CollUtil.isNotEmpty(doneLogListA)) {
            for (DoneLog doneLog : doneLogListA) {
                doneLog.setCarrierId(newcarrier.getId());
                doneLog.setCarrierCode(newcarrier.getCode());
            }
            doneLogBiz.updateBatchById(doneLogListA);
        }
    }

    /**
     * 新增更换衣架流水
     *
     * @param oldCarrierCode
     * @param newcarrier
     * @return
     */
    private Boolean addCarrierReplace(String oldCarrierCode, Carrier newcarrier) {
        // 获取当前登录人信息
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 封装衣架替换信息
        CarrierReplaceAddDto carrierReplaceAddDto = new CarrierReplaceAddDto();
        carrierReplaceAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        carrierReplaceAddDto.setOldCarrierCode(oldCarrierCode);
        carrierReplaceAddDto.setNewCarrierCode(newcarrier.getCode());
        carrierReplaceAddDto.setSingleFlowId(newcarrier.getSingleFlowId());
        carrierReplaceAddDto.setStyle(newcarrier.getStyle());
        carrierReplaceAddDto.setArticleNo(newcarrier.getArticleNo());
        carrierReplaceAddDto.setCurrentLineId(newcarrier.getCurrentLineId());
        carrierReplaceAddDto.setCurrentStationId(newcarrier.getCurrentStationId());
        carrierReplaceAddDto.setNextStationId(newcarrier.getNextStationId());
        carrierReplaceAddDto.setInOrbitCode(newcarrier.getInOrbitCode());
        carrierReplaceAddDto.setNextOrbitCode(newcarrier.getNextOrbitCode());
        if (loginUser == null) {
            carrierReplaceAddDto.setCreator("admin");
            carrierReplaceAddDto.setCreateName("admin");
        } else {
            carrierReplaceAddDto.setCreator(loginUser.getUserId());
            carrierReplaceAddDto.setCreateName(loginUser.getUsername());
        }
        carrierReplaceAddDto.setCreateTime(LocalDateTime.now());

        return carrierReplaceBiz.add(carrierReplaceAddDto);
    }

    /**
     * 新增衣架
     *
     * @param carrierCode
     * @param lineId
     * @param stationId
     * @return
     */
    private Carrier addCarrier(String carrierCode, String lineId, String stationId) {
        HangerCarrierAddDto addDto = new HangerCarrierAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setCode(carrierCode);
        addDto.setCurrentLineId(lineId);
        addDto.setStatus(CarrierStatus.CITY.getCode());
        addDto.setCurrentStationId(stationId);
        addDto.setPrevStationId(null);
        addDto.setNextStationId(null);
        addDto.setIsAutoFillSpecial(true);
        String id = carrierBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("新增衣架失败:" + carrierCode);
        }
        return carrierBiz.queryById(id);
    }
}

