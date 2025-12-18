package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.report.entity.YearProductionDetail;
import com.cnatii.mom.report.vo.input.YearProductionDetailPostVo;
import com.cnatii.mom.report.vo.input.YearProductionDetailPutVo;
import com.cnatii.mom.report.vo.output.YearProductionDetailGetVo;
import com.cnatii.mom.report.vo.query.YearProductionDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 转换器
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YearProductionDetailMapper {

    YearProductionDetailMapper INSTANCE = Mappers.getMapper(YearProductionDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link YearProductionDetailAddDto }
     */
    YearProductionDetailAddDto postVo2Dto(YearProductionDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link YearProductionDetail }
     */
    YearProductionDetail addDto2Entity(YearProductionDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionDetail }>
     */
    List<YearProductionDetail> addDtoList2Entity(List<YearProductionDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link YearProductionDetailModifyDto }
     */
    YearProductionDetailModifyDto putVo2Dto(YearProductionDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link YearProductionDetail }
     */
    YearProductionDetail modifyDto2Entity(YearProductionDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YearProductionDetailQueryDto }
     */
    YearProductionDetailQueryDto queryVo2Dto(YearProductionDetailQueryVo source);


    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionDetailViewDto }>
     */
    List<YearProductionDetailViewDto> entityList2ViewDtoList(List<YearProductionDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link YearProductionDetailGetVo }
     */
    YearProductionDetailGetVo entity2Vo(YearProductionDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionDetailGetVo }>
     */
    List<YearProductionDetailGetVo> entityList2VoList(List<YearProductionDetail> source);


    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionDetailGetVo }>
     */
    List<YearProductionDetailGetVo> viewDtoList2Vo(List<YearProductionDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YearProductionDetailViewDto }>
     */
    PageInfo<YearProductionDetailViewDto> entityPage2ViewPage(PageInfo<YearProductionDetail> source);
}
