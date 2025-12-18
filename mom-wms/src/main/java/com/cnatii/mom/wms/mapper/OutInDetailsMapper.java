package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInDetailsModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInDetailsQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.cnatii.mom.wms.entity.OutInDetails;
import com.cnatii.mom.wms.vo.input.OutInDetailsPostVo;
import com.cnatii.mom.wms.vo.input.OutInDetailsPutVo;
import com.cnatii.mom.wms.vo.output.OutInDetailsGetVo;
import com.cnatii.mom.wms.vo.query.OutInDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 出入库明细 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutInDetailsMapper {

    OutInDetailsMapper INSTANCE = Mappers.getMapper(OutInDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OutInDetailsAddDto }
     */
    OutInDetailsAddDto postVo2Dto(OutInDetailsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OutInDetails }
     */
    OutInDetails addDto2Entity(OutInDetailsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OutInDetails }>
     */
    List<OutInDetails> addDtoList2Entity(List<OutInDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OutInDetailsModifyDto }
     */
    OutInDetailsModifyDto putVo2Dto(OutInDetailsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OutInDetails }
     */
    OutInDetails modifyDto2Entity(OutInDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OutInDetailsQueryDto }
     */
    OutInDetailsQueryDto queryVo2Dto(OutInDetailsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OutInDetailsViewDto }
     */
    OutInDetailsViewDto entity2ViewDto(OutInDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInDetailsViewDto }>
     */
    List<OutInDetailsViewDto> entityList2ViewDtoList(List<OutInDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OutInDetailsGetVo }
     */
    OutInDetailsGetVo entity2Vo(OutInDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInDetailsGetVo }>
     */
    List<OutInDetailsGetVo> entityList2VoList(List<OutInDetails> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OutInDetailsGetVo }
     */
    OutInDetailsGetVo viewDto2Vo(OutInDetailsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutInDetailsGetVo }>
     */
    List<OutInDetailsGetVo> viewDtoList2Vo(List<OutInDetailsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OutInDetailsViewDto }>
     */
    PageInfo<OutInDetailsViewDto> entityPage2ViewPage(PageInfo<OutInDetails> source);
}
