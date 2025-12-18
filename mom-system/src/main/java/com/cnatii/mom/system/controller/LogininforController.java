package com.cnatii.mom.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.R;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.web.core.BaseController;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.service.LogininforService;
import com.cnatii.mom.system.vo.sysvbo.bo.SysLogininforBo;
import com.cnatii.mom.system.vo.sysvbo.vo.SysLogininforVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统访问记录
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/logininfor")
public class LogininforController extends BaseController {

    private final LogininforService logininforService;

    /**
     * 获取系统访问记录列表
     */
    @PostMapping("/page")
    public TableDataInfo<SysLogininforVo> list(@RequestBody SysLogininforBo logininfor) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(logininfor.getIndex());
        pageQuery.setPageSize(logininfor.getSize());
        return logininforService.selectPageLogininforList(logininfor, pageQuery);
    }

    /**
     * 导出系统访问记录列表
     */
    @SaCheckPermission("monitor:logininfor:export")
    @PostMapping("/export")
    public void export(SysLogininforBo logininfor, HttpServletResponse response) {
        List<SysLogininforVo> list = logininforService.selectLogininforList(logininfor);
        ExcelUtil.exportExcel(list, "登录日志", SysLogininforVo.class, response);
    }

    /**
     * 批量删除登录日志
     *
     * @param infoIds 日志ids
     */
    @SaCheckPermission("monitor:logininfor:remove")
    @DeleteMapping("/{infoIds}")
    public R<Void> remove(@PathVariable Long[] infoIds) {
        return toAjax(logininforService.deleteLogininforByIds(infoIds));
    }

    /**
     * 清理系统访问记录
     */
    @SaCheckPermission("monitor:logininfor:remove")
    @DeleteMapping("/clean")
    public R<Void> clean() {
        logininforService.cleanLogininfor();
        return R.ok();
    }

    /*@SaCheckPermission("monitor:logininfor:unlock")
    @Log(title = "账户解锁", businessType = BusinessType.OTHER)
    @GetMapping("/unlock/{userName}")
    public R<Void> unlock(@PathVariable("userName") String userName) {
        String loginName = GlobalConstants.LOGIN_ERR_CNT_KEY + userName;
        if (RedisUtils.hasKey(loginName)) {
            RedisUtils.deleteObject(loginName);
        }
        return R.ok();
    }*/


    /**
     * 操作日志
     */
    @PostMapping("/operationLogQuery")
    public RestResult<List<SysLogininforVo>> operationLogQuery(@RequestBody SysLogininforBo logininfor) {
        List<SysLogininforVo> getVoList = new ArrayList<>();
        Page page = PageMapper.INSTANCE.mapping(new PageInfo(new ArrayList<>()));
        return RestResult.success(getVoList, page);
    }

}
