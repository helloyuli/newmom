package com.cnatii.mom.hanger.service;


import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowAsyncVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 人机排位工序流 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
public interface RankProcessFlowService {

    /**
     * @describe 同步人机排位工序流
     * @author sxm
     * @date 2024/1/6 14:59
     **/
    void syncHangerRankProcessFlow(String modelId, String articleNo);

    Boolean allSave(RankProcessFlowToAddDto addDto);

    List<RankProcessFlowShowViewDto> queryProcessLibFlow(RankProcessFlowQueryDto rankProcessLibQueryDto);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankProcessFlowViewDto}>
     */
    List<RankProcessFlowViewDto> queryList(RankProcessFlowQueryDto queryDto);

    /**
     * 分页查询工序
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    PageInfo<RankProcessFlowViewDto> queryPage(RankProcessFlowQueryDto queryDto);


    /**
     * 同步人机排位工序流
     *
     * @param asyncVo 异步Vo
     * @return {@link Boolean}
     */
    Boolean asyncFlow(RankProcessFlowAsyncVo asyncVo);


    /**
     * 修改人机排位工序线内线外类型
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean changeLineType(RankProcessFlowModifyDto modifyDto);


    /**
     * 批量修改人机排位工序线内线外类型
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    Boolean batchChangeLineType(RankProcessFlowAddDto addDto);

    /**
     * 人机排位工序流导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportLineFlow(RankProcessFlowQueryDto queryDto, HttpServletResponse response);


    /**
     * 人机排位工序流导入更新
     *
     * @param file   文件
     * @param rankId 人机排位主表主键
     * @return {@link Boolean}
     */
    Boolean importLineFlow(MultipartFile file, String rankId);

    /**
     * 更改行流排序
     * 修改人机排位工序流序号
     *
     * @param modifyDtoList 修改dto列表
     * @param rankId        等级id
     * @return {@link Boolean}
     */
    Boolean changeLineFlowSort(String rankId, List<RankProcessFlowModifyDto> modifyDtoList);


    /**
     * 人机排位工序流主动同步款式工序流
     *
     * @param rankId 等级id
     */
    void syncRankProcessFlow(String rankId);

    /**
     * 修改回流标志
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean changeReFlow(RankProcessFlowModifyDto modifyDto);


    /**
     * 批量修改回流标志
     *
     * @param queryDto 查询dto
     * @return {@link Boolean }
     */
    Boolean batchChangeReFlow(RankProcessFlowQueryDto queryDto);

    /**
     * 查询当前人机部件信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link RankProcessFlowViewDto }>
     */
    List<RankProcessFlowViewDto> queryComponentList(RankProcessFlowQueryDto queryDto);
}
