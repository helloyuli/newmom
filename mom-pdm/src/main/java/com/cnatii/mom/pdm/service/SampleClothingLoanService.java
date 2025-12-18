package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLoanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLoanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLoanViewDto;
import com.cnatii.mom.pdm.vo.input.SampleClothingLoanPostVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLoanGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLoanQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 样衣借出表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SampleClothingLoanService {


    /**
     * 我的样衣列表
     * @param querySampleClothingLoanVo
     * @return
     */
    RestResult<List<SampleClothingLoanGetVo>> mySampleClothingPage(SampleClothingLoanQueryVo querySampleClothingLoanVo);


    /**
     * 新增借出
     * @param addDto
     * @return
     */
    Boolean add(SampleClothingLoanAddDto addDto);

    /**
     * 查询详情
     * @param id
     * @return
     */
    SampleClothingLoanGetVo queryById(String id);

    /**
     * 扫码提交转借
     * @param param
     * @return
     */
    Boolean scanSubmit(String param);

    /**
     * 借出样衣数
     * @param queryDto
     * @return
     */
    SampleClothingLoanGetVo queryBorrowedSampleQuantity(SampleClothingLoanQueryDto queryDto);
}
