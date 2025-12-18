package com.cnatii.mom.third.service.impl;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.third.service.TaHangerService;
import com.cnatii.mom.third.thirdparty.tahanger.TaHangerClient;
import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author csy
 * @since 2025-12-08
 */
@Service
@Slf4j
public class TaHangerServiceImpl implements TaHangerService {

    @Resource
    private TaHangerClient taHangerClient;

    /**
     * 新增制单信息
     */
    private static final String SUNRISE_MOM_ADD = "/api/Sunrise/AddMom";

    /**
     * 获取产量明细接口
     */
    private static final String SUNRISE_GET_WORK_DETAIL = "/api/Sunrise/GetWorkDetail";

    /**
     * 默认限制条数
     */
    private static final Integer DEFAULT_LIMIT = 1000;


    /**
     * 新增制单信息
     *
     * @param paramMap 新增制单信息
     * @return Boolean
     */
    @Override
    public Boolean addMom(Map<String, Object> paramMap) {
        log.info("新增制单信息:{}", JsonUtils.toJsonString(paramMap));
        if (paramMap == null) {
            throw new ServiceException("新增制单参数不可为空!");
        }

        // 3.调用新增制单接口
        Object object = taHangerClient.postBody(ThirdApiCode.TAHANGERADDMOM, SUNRISE_MOM_ADD, paramMap, new TypeReference<>() {
        });
        if (object == null) {
            return Boolean.FALSE;
        }

        log.info("新增制单信息结果:{}", JsonUtils.toJsonString(object));
        return Boolean.TRUE;
    }

    /**
     * 获取产量明细
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @param preLastId 上次最后ID
     * @param limit     限制条数
     * @return 产量明细数据
     */
    @Override
    public List<WorkDetailVo> getWorkDetail(LocalDate startDate, LocalDate endDate, Integer preLastId, Integer limit) {
        log.info("获取产量明细,开始日期:{},结束日期:{},上次最后ID:{},限制条数:{}", startDate, endDate, preLastId, limit);
        if (startDate == null) {
            throw new ServiceException("开始日期不可为空");
        }
        if (endDate == null) {
            throw new ServiceException("结束日期不可为空");
        }


        // 3.处理参数
        if (preLastId == null) {
            preLastId = 0;
        }
        if (limit == null || limit == 0) {
            limit = DEFAULT_LIMIT;
        }

        // 4.将日期转换为0点的ISO 8601格式
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atStartOfDay();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        String startDateTimeStr = startDateTime.atZone(ZoneOffset.UTC).format(formatter);
        String endDateTimeStr = endDateTime.atZone(ZoneOffset.UTC).format(formatter);

        // 5.组装接口调用参数
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("StartDateTime", startDateTimeStr);
        paramMap.put("EndDateTime", endDateTimeStr);
        paramMap.put("PreLastID", preLastId);
        paramMap.put("Limit", limit);
        // 6.调用获取产量明细接口（直接根据泛型转换，避免多次序列化）
        List<WorkDetailVo> dataList = taHangerClient.postBody(ThirdApiCode.TAHANGERGETWORKDETAIL, SUNRISE_GET_WORK_DETAIL, paramMap,
                new TypeReference<>() {
                });
        if (dataList == null) {
            throw new ServiceException("获取产量明细失败，返回结果为空");
        }
        return dataList;
    }
}

