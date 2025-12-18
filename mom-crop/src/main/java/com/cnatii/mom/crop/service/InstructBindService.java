package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructBindDetail;
import com.cnatii.mom.crop.vo.input.CropInfoPostVo;
import com.cnatii.mom.crop.vo.input.InstructBindPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintCreateVo;
import com.cnatii.mom.crop.vo.output.BindMeasureQualityVo;
import com.cnatii.mom.crop.vo.output.CropInstructFormGetVo;
import com.cnatii.mom.crop.vo.output.CropPlanTimesGetVo;
import com.cnatii.mom.crop.vo.output.MeasureQualityVo;

import java.util.List;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
public interface InstructBindService {


    /**
     * 组装B布种顺序号
     * @param instructFormPrintCreateVo
     * @param articleNo
     * @return
     */
    ProductCropPlanTimesViewDto queryPlanTimesByPrintCreateVo(InstructFormPrintCreateVo instructFormPrintCreateVo, String articleNo);

    /**
     * 组装B布种尺码顺序号件数,累加数据
     * @param queryDto
     * @return
     */
    List<InstructBindDetailViewDto> queryListByInfo(InstructBindQueryDto queryDto);

    /**
     * 组装B布种尺码顺序号件数
     * @param cropInfoPostVo
     * @return
     */
    public int queryByInstructId(CropInfoPostVo cropInfoPostVo,String measure, Integer sort);


    /**
     * 获取工作任务单下所有绑定尺码信息
     * @param cropInfoPostVo
     * @return
     */
    public String queryByAll(CropInstructForm cropInstructForm, CropInfoPostVo cropInfoPostVo,String measure);

    /**
     * 根据条件查询待绑定的尺码信息
     * @param queryInstructBindDto
     * @return
     */

    public BindMeasureQualityVo queryList(InstructBindQueryDto queryInstructBindDto);

    Boolean createPrintV2(InstructBindAddDto addDto);

    /**
     *  创建裁剪拉布补裁菲票
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    Boolean createRestockPrint(InstructBindAddDto addDto);

//    /**
//     * 卷包菲票生成裁剪拉布菲票B布种绑定记录
//     * @param addDto
//     * @return
//     */
//    Boolean createClothPrint(InstructBindAddDto addDto);
//

}
