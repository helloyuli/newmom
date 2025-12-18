package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 领裁汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-04-10
 */
public interface ReceiveLogService {
    /**
     * 新增
     *
     * @param vo
     * @return
     */
    Boolean add(ReceiveLogViewDto vo);

    /**
     * 删除
     *
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 修改
     *
     * @param vo
     * @return
     */
    Boolean modify(ReceiveLogViewDto vo);

    /**
     * 批量导入工序
     *
     * @param file       文件
     * @return {@link Boolean}
     */
    String importData(MultipartFile file);
    /**
     * 导出报表
     *
     * @param param
     * @param response
     */
    void export(ReceiveLogQueryDto param, HttpServletResponse response);

    /**
     * 分页查询列表
     *
     * @param queryDto
     * @return
     */
    PageInfo<ReceiveLogViewDto> queryReceiveLogPage(ReceiveLogQueryDto queryDto);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     * @author lifuhao
     * @date 2025/05/20 14:16:43
     */
    List<ReceiveLogViewDto> queryList(ReceiveLogQueryDto queryDto);
}
