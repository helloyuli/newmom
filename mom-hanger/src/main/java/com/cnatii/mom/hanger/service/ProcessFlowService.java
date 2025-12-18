package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ModelProcessSortDeleteLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式信息-款式工序流 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
public interface ProcessFlowService {


    /**
     * 款式工序流同步接口
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean syncProcess(ProcessFlowSyncAddDto addDto);


    /**
     * 删除工序同步
     *
     * @param deleteSyncDto 删除同步dto
     * @return {@link Boolean}
     */
    Boolean deleteSyncProcess(ProcessFlowDeleteSyncDto deleteSyncDto);


    /**
     * 分阶段同步工序
     *
     * @param syncDto 同步到
     * @return {@link Boolean}
     */
    Boolean stageSyncProcess(ProcessFlowSyncAddDto syncDto);

    /**
     * 拷贝其他款式货号下的工序顺序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean copyOtherModelProcessLib(ProcessFlowModifyDto modifyDto);



    /**
     * 查询款式工序流
     *
     * @param modelProcessLibQueryDto 模型进程库查询dto
     */
    List<ProcessFlowShowViewDto> queryProcessLibFlow(ProcessFlowQueryDto modelProcessLibQueryDto);


    /**
     * 款式工序流，跨部件连线方法
     *
     * @param addDto 添加dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    List<ProcessFlowShowViewDto> lineTo(ProcessFlowToAddDto addDto);


    /**
     * 删除连线
     *
     * @param deleteDto 删除dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    List<ProcessFlowShowViewDto> deleteLine(ModelProcessSortDeleteLineViewDto deleteDto);


    /**
     * 修改节点
     *
     * @param addDto 添加dto
     * @return {@link List}<{@link ProcessFlowShowViewDto}>
     */
    List<ProcessFlowShowViewDto> modifyPoint(ProcessFlowToAddDto addDto);


    /**
     * 款式工序流保存接口
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean allSave(ProcessFlowToAddDto addDto);


    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ProcessFlowViewDto}>
     */
    PageInfo<ProcessFlowViewDto> queryPage(ProcessFlowQueryDto queryDto);

    /**
     * 款式工序流查询列表接口
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProcessFlowViewDto}>
     */
    List<ProcessFlowViewDto> queryList(ProcessFlowQueryDto queryDto);

    /**
     * 导出款式工序流
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportExcel(ProcessFlowQueryDto queryDto, HttpServletResponse response);


    /**
     * @Description: 款式工序流导入（仅更新顺序号）
     * @Author: sxm
     * @Date: 2024/4/2 11:08
     */
    Boolean importExcel(MultipartFile file, String modelId, String articleNo);
}
