package com.cnatii.mom.hanger.remote;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.hanger.biz.CarrierLogBiz;
import com.cnatii.mom.hanger.biz.DoneLogBiz;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.CarrierLog;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.entity.SingleFlow;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * <p>
 * 吊挂垃圾数据清理
 * </p>
 *
 * @author csy
 * @since 2025/10/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/hangerDataClearing")
public class HangerDataClearingRemote {

    @Resource
    CarrierLogBiz carrierLogBiz;

    @Resource
    DoneLogBiz doneLogBiz;

    @Resource
    SingleFlowBiz singleFlowBiz;

    /**
     * 删除吊挂衣架流水记录信息
     * (整年内，最大1天的数据量为40w。删除5万数据量消耗的时间是2s内)
     * <p>
     * 1.每日凌晨2点执行,保留45天的数据(1个半月)
     * 2.频次5分钟/5万条,1小时/12次数据维度
     * 3.参数：指定删除日期(默认当前日期,例如2025-10-23),指定删除数量(默认5万)
     *
     * @return Boolean
     * @date 2025/10/23
     */
    @PostMapping("/cleanHangerCarrierLog")
    Boolean cleanHangerCarrierLog(@RequestBody String jobParam) {
        //删除数据的系统日期
        String nowDate = LocalDate.now().minusDays(45).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        //删除日期
        String delDate;

        //删除数量
        Integer delCount;

        JSONObject jsonObject = JSON.parseObject(jobParam);
        if (StrUtil.isBlank(jobParam)) {
            delDate = nowDate;
            delCount = 50000;
        } else {
            delDate = jsonObject.getString("delDate") == null ? nowDate : jsonObject.getString("delDate");
            delCount = jsonObject.getInteger("delCount") == null ? 50000 : jsonObject.getInteger("delCount");
        }

        log.info("1.删除吊挂衣架流水记录信息开始,删除日期:{},删除数量:{}", delDate, delCount);

        LocalDateTime delStartTime = LocalDateTimeUtil.convertStringToLDT(delDate + " 00:00:00");
        LocalDateTime delEndTime = LocalDateTimeUtil.convertStringToLDT(delDate + " 23:59:59");

        log.info("2.删除吊挂衣架流水记录信息开始,组装删除开始时间:{},组装删除结束时间:{}", delStartTime, delEndTime);

        QueryWrapper<CarrierLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.between("create_time", delStartTime, delEndTime);
        queryWrapper.last("limit " + delCount);
        return carrierLogBiz.remove(queryWrapper);
    }

    /**
     * 删除吊挂衣架员工做工日志信息
     *
     * @param jobParam
     * @return
     */
    @PostMapping("/cleanHangerDoneLog")
    Boolean cleanHangerDoneLog(@RequestBody String jobParam) {
        QueryWrapper<DoneLog> queryWrapper = new QueryWrapper<>();

        //参数
        JSONObject parseObject = JSON.parseObject(jobParam);
        //租户
        String tenantId = parseObject.getOrDefault("tenantId", TenantEnum.CHANGTING.getCode()).toString();
        queryWrapper.eq("tenant_id", tenantId);


        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //时间(指定删除日期)
        if (parseObject.containsKey("appointLocalDateTime")) {
            //删除指定
            LocalDateTime localDateTime = LocalDateTime.parse(parseObject.getString("appointLocalDateTime"), dateTimeFormatter);
            queryWrapper.eq("create_time", localDateTime);
        } else if (parseObject.containsKey("beforeLocalDateTime")) {
            //删除指定时间之前的的数据
            LocalDateTime localDateTime = LocalDateTime.parse(parseObject.getString("beforeLocalDateTime"), dateTimeFormatter);
            queryWrapper.lt("create_time", localDateTime);
        } else if (parseObject.containsKey("intervalLocalDateTime")) {
            //删除时间区间数据
            JSONArray intervalArray = parseObject.getJSONArray("intervalLocalDateTime");
            LocalDateTime startTime = LocalDateTime.parse(intervalArray.getString(0), dateTimeFormatter);
            LocalDateTime endTime = LocalDateTime.parse(intervalArray.getString(1), dateTimeFormatter);
            queryWrapper.between("create_time", startTime, endTime);
        } else {

            Integer reserveDay = 180;
            if (parseObject.containsKey("reserveDay")) {
                reserveDay = parseObject.getInteger("reserveDay");
            }
            //默认当前天减去20天
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime localDateTime = now.minusDays(reserveDay);
            queryWrapper.lt("create_time", localDateTime);
        }


        queryWrapper.select("id");
        long count = doneLogBiz.count(queryWrapper);
        //分批删除垃圾日志信息
        if (count > 0) {
            long l = count / 5000;
            long cycleNum = count % 5000 == 0 ? l : l + 1;
            for (long i = 0; i < cycleNum; i++) {
                queryWrapper.last("limit 5000");
                doneLogBiz.remove(queryWrapper);
            }
        }


        return true;
    }

    /**
     * 删除已经使用或无效的单件流数据
     *
     * @param jobParam
     * @return
     */
    @PostMapping("/cleanHangerSingleFlow")
    Boolean cleanHangerSingleFlow(@RequestBody String jobParam) {


        QueryWrapper<SingleFlow> queryWrapper = new QueryWrapper<>();

        //参数
        JSONObject parseObject = JSON.parseObject(jobParam);
        //租户
        String tenantId = parseObject.getOrDefault("tenantId", TenantEnum.CHANGTING.getCode()).toString();
        queryWrapper.eq("tenant_id", tenantId);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //时间(指定删除日期)
        if (parseObject.containsKey("appointLocalDateTime")) {
            //删除指定
            LocalDateTime localDateTime = LocalDateTime.parse(parseObject.getString("appointLocalDateTime"), dateTimeFormatter);
            queryWrapper.eq("create_time", localDateTime);
        } else if (parseObject.containsKey("beforeLocalDateTime")) {
            //删除指定时间之前的的数据
            LocalDateTime localDateTime = LocalDateTime.parse(parseObject.getString("beforeLocalDateTime"), dateTimeFormatter);
            queryWrapper.lt("create_time", localDateTime);
        } else if (parseObject.containsKey("intervalLocalDateTime")) {
            //删除时间区间数据
            JSONArray intervalArray = parseObject.getJSONArray("intervalLocalDateTime");
            LocalDateTime startTime = LocalDateTime.parse(intervalArray.getString(0), dateTimeFormatter);
            LocalDateTime endTime = LocalDateTime.parse(intervalArray.getString(1), dateTimeFormatter);
            queryWrapper.between("create_time", startTime, endTime);
        } else {
            Integer reserveDay = 180;
            if (parseObject.containsKey("reserveDay")) {
                reserveDay = parseObject.getInteger("reserveDay");
            }
            //默认当前天减去20天
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime localDateTime = now.minusDays(reserveDay);
            queryWrapper.lt("create_time", localDateTime);
        }


        queryWrapper.select("id");
        long count = singleFlowBiz.count(queryWrapper);
        //分批删除垃圾日志信息
        if (count > 0) {
            long l = count / 5000;
            long cycleNum = count % 5000 == 0 ? l : l + 1;
            for (long i = 0; i < cycleNum; i++) {
                queryWrapper.last("limit 5000");
                singleFlowBiz.remove(queryWrapper);
            }
        }
        return true;
    }

}
