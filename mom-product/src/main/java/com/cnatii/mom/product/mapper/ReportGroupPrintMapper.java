package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ReportGroupPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupPrintViewDto;
import com.cnatii.mom.product.entity.ReportGroupPrint;
import com.cnatii.mom.product.vo.input.ReportGroupPrintPostVo;
import com.cnatii.mom.product.vo.input.ReportGroupPrintPutVo;
import com.cnatii.mom.product.vo.output.ReportGroupPrintGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupPrintQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工汇总查询表 转换器
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportGroupPrintMapper {

    ReportGroupPrintMapper INSTANCE = Mappers.getMapper(ReportGroupPrintMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupPrintAddDto }
     */
    ReportGroupPrintAddDto postVo2Dto(ReportGroupPrintPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReportGroupPrint }
     */
    ReportGroupPrint addDto2Entity(ReportGroupPrintAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupPrint }>
     */
    List<ReportGroupPrint> addDtoList2Entity(List<ReportGroupPrintAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupPrintModifyDto }
     */
    ReportGroupPrintModifyDto putVo2Dto(ReportGroupPrintPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReportGroupPrint }
     */
    ReportGroupPrint modifyDto2Entity(ReportGroupPrintModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupPrintQueryDto }
     */
    ReportGroupPrintQueryDto queryVo2Dto(ReportGroupPrintQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ReportGroupPrintViewDto }
     */
    ReportGroupPrintViewDto entity2ViewDto(ReportGroupPrint source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupPrintViewDto }>
     */
    List<ReportGroupPrintViewDto> entityList2ViewDtoList(List<ReportGroupPrint> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReportGroupPrintGetVo }
     */
    ReportGroupPrintGetVo entity2Vo(ReportGroupPrint source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupPrintGetVo }>
     */
    List<ReportGroupPrintGetVo> entityList2VoList(List<ReportGroupPrint> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ReportGroupPrintGetVo }
     */
    ReportGroupPrintGetVo viewDto2Vo(ReportGroupPrintViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupPrintGetVo }>
     */
    List<ReportGroupPrintGetVo> viewDtoList2Vo(List<ReportGroupPrintViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReportGroupPrintViewDto }>
     */
    PageInfo<ReportGroupPrintViewDto> entityPage2ViewPage(PageInfo<ReportGroupPrint> source);
}
