package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainDetailModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.cnatii.mom.hanger.vo.input.KanbanMaintainDetailPostVo;
import com.cnatii.mom.hanger.vo.input.KanbanMaintainDetailPutVo;
import com.cnatii.mom.hanger.vo.output.KanbanMaintainDetailGetVo;
import com.cnatii.mom.hanger.vo.query.KanbanMaintainDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 看板数据维护明细 转换器
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface KanbanMaintainDetailMapper {

    KanbanMaintainDetailMapper INSTANCE = Mappers.getMapper(KanbanMaintainDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailAddDto }
     */
    KanbanMaintainDetailAddDto postVo2Dto(KanbanMaintainDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetail }
     */
    KanbanMaintainDetail addDto2Entity(KanbanMaintainDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainDetail }>
     */
    List<KanbanMaintainDetail> addDtoList2Entity(List<KanbanMaintainDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailModifyDto }
     */
    KanbanMaintainDetailModifyDto putVo2Dto(KanbanMaintainDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetail }
     */
    KanbanMaintainDetail modifyDto2Entity(KanbanMaintainDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailQueryDto }
     */
    KanbanMaintainDetailQueryDto queryVo2Dto(KanbanMaintainDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailViewDto }
     */
    KanbanMaintainDetailViewDto entity2ViewDto(KanbanMaintainDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     */
    List<KanbanMaintainDetailViewDto> entityList2ViewDtoList(List<KanbanMaintainDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailGetVo }
     */
    KanbanMaintainDetailGetVo entity2Vo(KanbanMaintainDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainDetailGetVo }>
     */
    List<KanbanMaintainDetailGetVo> entityList2VoList(List<KanbanMaintainDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link KanbanMaintainDetailGetVo }
     */
    KanbanMaintainDetailGetVo viewDto2Vo(KanbanMaintainDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainDetailGetVo }>
     */
    List<KanbanMaintainDetailGetVo> viewDtoList2Vo(List<KanbanMaintainDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link KanbanMaintainDetailViewDto }>
     */
    PageInfo<KanbanMaintainDetailViewDto> entityPage2ViewPage(PageInfo<KanbanMaintainDetail> source);
}
