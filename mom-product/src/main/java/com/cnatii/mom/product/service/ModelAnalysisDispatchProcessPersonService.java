package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessPersonQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工序派工员工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchProcessPersonService {

    /**
     * 保存工序派工员工表
     *
     * @param personModifyDto 工序派工员工表新增参数
     * @return 新增结果
     */
    Boolean saveOrUpdate(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto);

    /**
     * 查询工序派工员工表列表
     *
     * @param queryVo 查询参数
     * @return 工序派工员工表列表
     */
    List<JSONObject> queryUserList(ModelAnalysisDispatchProcessPersonQueryVo queryVo);

    /**
     * 批量保存工序派工员工表
     * @param personModifyDto
     * @return
     */
    Boolean batchSaveOrUpdate(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto);

    /**
     * 删除工序派工员工表
     * @param personModifyDto
     * @return
     */
    Boolean deleteByProcess(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto);

    /**
     * 修改工序派工员工表启用状态
     * @param personModifyDto
     * @return
     */
    Boolean updateOpenFlagByProcess(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto);

    /**
     * 查询工序派工员工表树形结构
     *
     * @param queryVo 查询参数
     * @return 工序派工员工表树形结构
     */
//    List<JSONObject> queryDeptTree(ModelAnalysisDispatchProcessPersonQueryVo queryVo);
}
