package com.cnatii.mom.report.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.utils.ListUtils;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.service.YieldApproveService;
import com.cnatii.mom.report.vo.output.YieldApproveGetUndoneVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 吊挂产量上报数据
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/yieldApprove")
public class YieldApproveRemote {

    @Resource
    private YieldApproveBiz biz;
    @Resource
    private YieldApproveDao yieldApproveDao;
    @Resource
    private YieldApproveService service;

    @PostMapping("/getUndoneList")
    @Operation(summary = "获取吊挂产量上报数据")
    public List<YieldApproveGetUndoneVo> getUndoneList(@RequestBody String tenantId) {
        List<YieldApproveGetUndoneVo> undoneList = yieldApproveDao.getUndoneList(tenantId,null);
        return undoneList;
    }

    @PostMapping("/getOutLineUndoneList")
    @Operation(summary = "获取吊挂产量上报数据")
    public List<YieldApproveOutLineUndoneDto> getOutLineUndoneList(@RequestBody String tenantId) {
        List<YieldApproveOutLineUndoneDto> undoneList = yieldApproveDao.getOutLineUndoneList(tenantId,null);
        return undoneList;
    }

    @PostMapping("/deleteOutLineSubmitPrintNextId")
    @Operation(summary = "处理线外已上报但又有未提交的顺序号")
    public List<YieldApproveOutLineUndoneDto> deleteOutLineSubmitPrintNextId(@RequestBody String tenantId) {
        List<YieldApproveOutLineUndoneDto> undoneList = yieldApproveDao.getOffLineSubmitPrintNextId(tenantId);
        LocalDateTime now = LocalDateTime.now();
        for (YieldApproveOutLineUndoneDto undone : undoneList) {
            biz.update(new LambdaUpdateWrapper<YieldApprove>()
                    .eq(YieldApprove::getArticleNo, undone.getArticleNo())
                    .eq(YieldApprove::getPrintNextId, undone.getPrintNextId())
                    .eq(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode())
                    .eq(YieldApprove::getDelFlag, false)
                    .eq(YieldApprove::getReportType, YieldApproveReportType.OFF_LINE.getCode())

                    .set(YieldApprove::getDelFlag, true)
                    .set(YieldApprove::getRemark, "已报顺序号清理")
                    .set(YieldApprove::getUpdateTime, now));
        }
        return undoneList;
    }

    @PostMapping("/autoCommit")
    @Operation(summary = "自动提交")
    public void autoCommit() {
        service.autoCommit();
    }


    /**
     * @param queryYieldApproveDto
     * @return
     */
    @PostMapping("/queryList")
    @Operation(summary = "获取吊挂产量上报数据")
    public List<YieldApproveViewDto> queryList(@RequestBody YieldApproveQueryDto queryYieldApproveDto) {
        return YieldApproveMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryYieldApproveDto));
    }

    /**
     * @param ids
     * @return
     */
    @PostMapping("/batchUpdateApproveStatusEnd")
    @Operation(summary = "批量修改上传状态")
    public void batchUpdateApproveStatusEnd(@RequestBody List<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        List<List<String>> data = ListUtils.splitList(ids, 500);
        for (List<String> datum : data) {
            //不需要修改更新时间，只要更新上次工资系统状态
            biz.update(new LambdaUpdateWrapper<YieldApprove>()
                    .in(YieldApprove::getId, datum)
                    .set(YieldApprove::getApproveStatus, YieldApproveStatus.END.getCode())
                    .set(YieldApprove::getSyncTime, now));
        }
    }

    /**
     * @param list
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<YieldApproveAddDto> list) {
        return biz.batchAddBySpecial(list);
    }
}
