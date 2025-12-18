package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ReportGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupBatchModifyDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.product.entity.ReportGroup;
import com.cnatii.mom.product.vo.input.ReportGroupBatchPutVo;
import com.cnatii.mom.product.vo.input.ReportGroupPostVo;
import com.cnatii.mom.product.vo.input.ReportGroupPutVo;
import com.cnatii.mom.product.vo.output.ReportGroupGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工汇总表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportGroupMapper {

    ReportGroupMapper INSTANCE = Mappers.getMapper(ReportGroupMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupAddDto }
     */
    ReportGroupAddDto postVo2Dto(ReportGroupPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReportGroup }
     */
    ReportGroup addDto2Entity(ReportGroupAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroup }>
     */
    List<ReportGroup> addDtoList2Entity(List<ReportGroupAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupModifyDto }
     */
    ReportGroupModifyDto putVo2Dto(ReportGroupPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReportGroup }
     */
    ReportGroup modifyDto2Entity(ReportGroupModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ReportGroupQueryDto }
     */
    ReportGroupQueryDto queryVo2Dto(ReportGroupQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ReportGroupViewDto }
     */
    ReportGroupViewDto entity2ViewDto(ReportGroup source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupViewDto }>
     */
    List<ReportGroupViewDto> entityList2ViewDtoList(List<ReportGroup> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReportGroupGetVo }
     */
    ReportGroupGetVo entity2Vo(ReportGroup source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupGetVo }>
     */
    List<ReportGroupGetVo> entityList2VoList(List<ReportGroup> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ReportGroupGetVo }
     */
    ReportGroupGetVo viewDto2Vo(ReportGroupViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportGroupGetVo }>
     */
    List<ReportGroupGetVo> viewDtoList2Vo(List<ReportGroupViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReportGroupViewDto }>
     */
    PageInfo<ReportGroupViewDto> entityPage2ViewPage(PageInfo<ReportGroup> source);


    ReportGroupBatchModifyDto batchPutVo2Dto(ReportGroupBatchPutVo putVo);
}
