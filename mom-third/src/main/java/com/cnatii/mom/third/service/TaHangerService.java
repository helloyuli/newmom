package com.cnatii.mom.third.service;

import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author csy
 * @since 2025-12-08
 */
public interface TaHangerService {

    /**
     * 新增制单信息
     *
     * @param paramMap 参数
     */
    Boolean addMom(Map<String, Object> paramMap);

    /**
     * 获取产量明细
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @param preLastId 上次最后ID
     * @param limit     限制条数
     * @return 产量明细数据
     */
    List<WorkDetailVo> getWorkDetail(LocalDate startDate, LocalDate endDate, Integer preLastId, Integer limit);
}
