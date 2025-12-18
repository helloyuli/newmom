package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankImageProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessLineBalanceViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankUserBalanceViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.vo.input.RankDoneVo;
import com.cnatii.mom.hanger.vo.input.RankPostVo;
import com.cnatii.mom.hanger.vo.input.RankPutVo;
import com.cnatii.mom.hanger.vo.input.RankSyncPostVo;
import com.cnatii.mom.hanger.vo.output.RankGetVo;
import com.cnatii.mom.hanger.vo.output.RankImageProcessGetVo;
import com.cnatii.mom.hanger.vo.output.RankProcessLineBalanceGetVo;
import com.cnatii.mom.hanger.vo.output.RankUserBalanceGetVo;
import com.cnatii.mom.hanger.vo.query.RankQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankMapper {

    RankMapper INSTANCE = Mappers.getMapper(RankMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankAddDto }
     */
    RankAddDto postVo2Dto(RankPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Rank }
     */
    Rank addDto2Entity(RankAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Rank }>
     */
    List<Rank> addDtoList2Entity(List<RankAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankModifyDto }
     */
    RankModifyDto putVo2Dto(RankPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Rank }
     */
    Rank modifyDto2Entity(RankModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankQueryDto }
     */
    RankQueryDto queryVo2Dto(RankQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankViewDto }
     */
    RankViewDto entity2ViewDto(Rank source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankViewDto }>
     */
    List<RankViewDto> entityList2ViewDtoList(List<Rank> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankGetVo }
     */
    RankGetVo entity2Vo(Rank source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankGetVo }>
     */
    List<RankGetVo> entityList2VoList(List<Rank> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankGetVo }
     */
    RankGetVo viewDto2Vo(RankViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankGetVo }>
     */
    List<RankGetVo> viewDtoList2Vo(List<RankViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankViewDto }>
     */
    PageInfo<RankViewDto> entityPage2ViewPage(PageInfo<Rank> source);

    /**
     * 添加同步vo2 dto
     *
     * @param source 来源
     * @return {@link RankSyncAddDto }
     */
    RankSyncAddDto addSyncVo2Dto(RankSyncPostVo source);

    /**
     * 排名图像处理视图dto2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link RankImageProcessGetVo }>
     */
    List<RankImageProcessGetVo> rankImageProcessViewDto2Vo(List<RankImageProcessViewDto> source);

    /**
     * 排名用户平衡视图dto2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link RankUserBalanceGetVo }>
     */
    List<RankUserBalanceGetVo> rankUserBalanceViewDto2Vo(List<RankUserBalanceViewDto> source);

    /**
     * 秩线平衡视图dto2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessLineBalanceGetVo }>
     */
    List<RankProcessLineBalanceGetVo> rankLineBalanceViewDto2Vo(List<RankProcessLineBalanceViewDto> source);


    /**
     * 完成vo2修改dto
     *
     * @param source 来源
     * @return {@link RankModifyDto }
     */
    RankModifyDto doneVo2ModifyDto(RankDoneVo source);
}
