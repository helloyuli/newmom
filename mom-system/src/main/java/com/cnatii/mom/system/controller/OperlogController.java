package com.cnatii.mom.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.cnatii.mom.common.core.domain.R;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.common.web.core.BaseController;
import com.cnatii.mom.system.vo.sysvbo.bo.SysOperLogBo;
import com.cnatii.mom.system.vo.sysvbo.vo.SysOperLogVo;
import com.cnatii.mom.system.service.OperLogService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 操作日志记录
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/operlog")
public class OperlogController extends BaseController {

    private final OperLogService operLogService;

    /**
     * 获取操作日志记录列表
     */
    //   @SaCheckPermission("monitor:operlog:list")
    @PostMapping("/page")
    public TableDataInfo<SysOperLogVo> list(@RequestBody SysOperLogBo operLog) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(operLog.getIndex());
        pageQuery.setPageSize(operLog.getSize());
        return operLogService.selectPageOperLogList(operLog, pageQuery);
    }

    /**
     * 导出操作日志记录列表
     */
    @SaCheckPermission("monitor:operlog:export")
    @PostMapping("/export")
    public void export(SysOperLogBo operLog, HttpServletResponse response) {
        List<SysOperLogVo> list = operLogService.selectOperLogList(operLog);
        ExcelUtil.exportExcel(list, "操作日志", SysOperLogVo.class, response);
    }

    /**
     * 批量删除操作日志记录
     *
     * @param operIds 日志ids
     */
    @SaCheckPermission("monitor:operlog:remove")
    @DeleteMapping("/{operIds}")
    public R<Void> remove(@PathVariable Long[] operIds) {
        return toAjax(operLogService.deleteOperLogByIds(operIds));
    }

    /**
     * 清理操作日志记录
     */
    @SaCheckPermission("monitor:operlog:remove")
    @DeleteMapping("/clean")
    public R<Void> clean() {
        operLogService.cleanOperLog();
        return R.ok();
    }
}
