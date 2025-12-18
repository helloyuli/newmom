package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
public interface MatingKittingProgressService {

    /**
     * 批量添加主数据
     * @param batchAdd
     * @return
     */
    Boolean batchAdd(List<MatingKittingProgressAddDto> batchAdd);

    /**
     * 批量修改订单数量
     * @param batchModify
     * @return
     */
    Boolean batchModifyOrderNum(List<MatingKittingProgressModifyDto> batchModify);
    /**
     * 批量修改数量
     * @param batchModify
     * @return
     */
    Boolean batchModifyNum(List<MatingKittingProgressModifyDto> batchModify);

    /**
     * 分页查询
     * @param progressDto
     * @return
     */
    PageInfo<MatingKittingProgressViewDto> queryMatingKittingProgressPage(MatingKittingProgressQueryDto progressDto);

    /**
     *
     * @param supermarketSummaryList
     * @return
     */
    List<String> checkSupermarket(List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList);
}
