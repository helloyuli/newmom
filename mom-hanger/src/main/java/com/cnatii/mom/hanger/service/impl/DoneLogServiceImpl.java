package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.dto.query.DoneLogQueryDto;
import com.cnatii.mom.hanger.biz.CarrierBiz;
import com.cnatii.mom.hanger.biz.DoneLogBiz;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.service.DoneLogService;
import com.cnatii.mom.hanger.vo.query.DoneLogCarrierQueryVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 吊挂完工流水表信息 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Slf4j
@Service
public class DoneLogServiceImpl implements DoneLogService {
    private final DoneLogBiz doneLogBiz;

    @Resource
    private CarrierBiz carrierBiz;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Autowired
    public DoneLogServiceImpl(DoneLogBiz doneLogBiz) {
        this.doneLogBiz = doneLogBiz;
    }

    @Override
    public boolean putQuantity(String date) {
        List<DoneLog> list = doneLogBiz.groupByDate(date);
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(i -> {

            });
        }
        return true;
    }

    /**
     * 查询吊挂已完成/未完成流水表信息列表
     *
     * @param queryVo 查询吊挂完工流水表信息vo
     * @return 吊挂完工流水表信息列表
     */
    @Override
    public List<DoneLog> queryByCarrier(DoneLogCarrierQueryVo queryVo) {
        // 1.根据衣架号查询对应衣架列表信息
        Carrier carrier = carrierBiz.queryById(queryVo.getCarrierId());

        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("衣架信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());

        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }

        // 3.根据衣架ID和货号和单件流ID查询报工工序信息
        DoneLogQueryDto queryDoneLogDto = new DoneLogQueryDto();
        queryDoneLogDto.setEqCarrierId(carrier.getId());
        queryDoneLogDto.setEqArticleNo(singleFlow.getArticleNo());
        queryDoneLogDto.setSingleFlowId(singleFlow.getId());
        queryDoneLogDto.setSortColumn("-sortNum");
        List<DoneLog> doneLogDtos = doneLogBiz.queryList(queryDoneLogDto);

        // 4.返回数据查询结果
        return doneLogDtos;
    }
}
