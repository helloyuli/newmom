package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.cnatii.mom.product.entity.LossesRule;
import com.cnatii.mom.product.vo.input.LossesRulePostVo;
import com.cnatii.mom.product.vo.input.LossesRulePutVo;
import com.cnatii.mom.product.vo.output.LossesRuleGetVo;
import com.cnatii.mom.product.vo.query.LossesRuleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 面料采购损耗 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LossesRuleMapper {

    LossesRuleMapper INSTANCE = Mappers.getMapper(LossesRuleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LossesRuleAddDto }
     */
    LossesRuleAddDto postVo2Dto(LossesRulePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link LossesRule }
     */
    LossesRule addDto2Entity(LossesRuleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LossesRule }>
     */
    List<LossesRule> addDtoList2Entity(List<LossesRuleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LossesRuleModifyDto }
     */
    LossesRuleModifyDto putVo2Dto(LossesRulePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link LossesRule }
     */
    LossesRule modifyDto2Entity(LossesRuleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LossesRuleQueryDto }
     */
    LossesRuleQueryDto queryVo2Dto(LossesRuleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link LossesRuleViewDto }
     */
    LossesRuleViewDto entity2ViewDto(LossesRule source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossesRuleViewDto }>
     */
    List<LossesRuleViewDto> entityList2ViewDtoList(List<LossesRule> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LossesRuleGetVo }
     */
    LossesRuleGetVo entity2Vo(LossesRule source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossesRuleGetVo }>
     */
    List<LossesRuleGetVo> entityList2VoList(List<LossesRule> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LossesRuleGetVo }
     */
    LossesRuleGetVo viewDto2Vo(LossesRuleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossesRuleGetVo }>
     */
    List<LossesRuleGetVo> viewDtoList2Vo(List<LossesRuleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LossesRuleViewDto }>
     */
    PageInfo<LossesRuleViewDto> entityPage2ViewPage(PageInfo<LossesRule> source);
}
