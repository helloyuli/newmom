package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSumViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageApproveViewDto;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.vo.input.YieldApproveBatchPutVo;
import com.cnatii.mom.report.vo.input.YieldApprovePutVo;
import com.cnatii.mom.report.vo.output.YieldApproveGetUndoneExportVo;
import com.cnatii.mom.report.vo.output.YieldApproveGetUndoneVo;
import com.cnatii.mom.report.vo.output.YieldApproveGetVo;
import com.cnatii.mom.report.vo.output.YieldApproveSumGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂产量上报表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YieldApproveMapper {

    YieldApproveMapper INSTANCE = Mappers.getMapper(YieldApproveMapper.class);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link YieldApprove }
     */
    YieldApprove addDto2Entity(YieldApproveAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApprove }>
     */
    List<YieldApprove> addDtoList2Entity(List<YieldApproveAddDto> source);

    YieldApproveModifyDto putVo2Dto(YieldApprovePutVo source);

    YieldApproveModifyDto putVo2BaDto(YieldApproveBatchPutVo source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YieldApproveQueryDto }
     */
    YieldApproveQueryDto queryVo2Dto(YieldApproveQueryVo source);

    YieldApproveViewDto entity2ViewDto(YieldApprove source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    List<YieldApproveViewDto> entityList2ViewDtoList(List<YieldApprove> source);
    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveViewDto }>
     */
    List<ThirdWageApproveViewDto> entityList2WageDtoList(List<YieldApprove> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link YieldApproveGetVo }
     */
    YieldApproveGetVo entity2Vo(YieldApprove source);

    List<YieldApproveGetVo> entityList2VoList(List<YieldApprove> source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveGetVo }>
     */
    List<YieldApproveGetVo> viewDtoList2Vo(List<YieldApproveViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YieldApproveViewDto }>
     */
    PageInfo<YieldApproveViewDto> entityPage2ViewPage(PageInfo<YieldApprove> source);


    List<YieldApproveSumGetVo> sumViewDtoList2Vo(List<YieldApproveSumViewDto> source);

    /**
     * 工序分页对象转换成统计视图
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YieldApproveSumViewDto }>
     */
    PageInfo<YieldApproveSumViewDto> processPage2SumViewPage(PageInfo<RankProcessFlowViewDto> source);

    List<YieldApproveSumViewDto> processList2SumViewList(List<RankProcessFlowViewDto> source);

    PageInfo<YieldApproveSumViewDto> dispatchProcessPage2SumViewPage(PageInfo<DispatchProcessViewDto> viewDtoPageInfo);

    /**
     *  获取未完成列表转换成导出视图
     *
     * @param source  来源
     * @return {@link List }<{@link YieldApproveGetUndoneExportVo }>
     */
    List<YieldApproveGetUndoneExportVo> viewDtoList2ExportVo(List<YieldApproveGetUndoneVo> source);

    class YieldApproveModifyDto {
    }
}
