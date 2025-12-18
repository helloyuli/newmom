package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormAllocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormAllocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormAllocationViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.vo.input.CropObject;
import com.cnatii.mom.crop.vo.output.CropInstructFormGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormAllocationGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderGetVo;
import com.cnatii.mom.crop.vo.query.CropInstructFormQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪任务单分配表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
public interface InstructFormAllocationService {

    /**
     * 裁剪任务 分配
     *
     * @param cropInstructFormAddDtoListLast
     * @param mergeInstructformAllStatus 合并裁剪指令单 0-不合并 1-合并
     * @return
     */
    Boolean allocation(List<CropInstructFormAddDto> cropInstructFormAddDtoListLast,Boolean mergeInstructformAllStatus);

    /**
     * 获取所有分配拉布机的裁剪任务单列表信息
     *
     * @return
     */
    List<InstructSpreaderGetVo> queryListSpreader(CropInstructFormQueryDto cropInstructFormQueryDto);

    /**
     * 查询裁剪任务单列表---> 部分完成、已完成(查询拉布记录)
     *
     * @param cropInstructFormQueryDto
     * @return
     */
    PageInfo<InstructSpreaderGetVo> queryListRecordSpreaderPage(CropInstructFormQueryDto cropInstructFormQueryDto);



    /**
     * 裁剪任务已分配、菲票打印页面
     * @param queryCropCropInstructFormDto
     * @return
     */
    RestResult<List<InstructFormAllocationGetVo>> queryListPageList(CropInstructFormQueryDto queryCropCropInstructFormDto);



    /**
     * 查询拉布机裁剪报表
     * @return
     */
    List<JSONObject> querySpreaderReport();

    /**
     * 查询拉布机分配明细
     * @param param
     * @return
     */
    List<JSONObject> querySpreaderReportDetail(String param);

    /**
     * 拉布记录查询分包数据
     * @param queryDto
     * @return
     */
    List<InstructFormRelationViewDto> fenbaoBySameParam(InstructFormRelationQueryDto queryDto);
}
