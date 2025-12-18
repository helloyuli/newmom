package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.TransferTimeRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferTimeRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferTimeRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferTimeRuleViewDto;
import com.cnatii.mom.product.entity.TransferTimeRule;
import com.cnatii.mom.product.vo.input.TransferTimeRulePostVo;
import com.cnatii.mom.product.vo.input.TransferTimeRulePutVo;
import com.cnatii.mom.product.vo.output.TransferTimeRuleGetVo;
import com.cnatii.mom.product.vo.query.TransferTimeRuleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转款时间规则 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TransferTimeRuleMapper {

    TransferTimeRuleMapper INSTANCE = Mappers.getMapper(TransferTimeRuleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link TransferTimeRuleAddDto }
     */
    TransferTimeRuleAddDto postVo2Dto(TransferTimeRulePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link TransferTimeRule }
     */
    TransferTimeRule addDto2Entity(TransferTimeRuleAddDto source);

    /**
     * 将dto2添加到
     *
     * @param source 来源
     * @return {@link TransferTimeRuleModifyDto }
     */
    TransferTimeRuleModifyDto addDto2Dto(TransferTimeRuleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link TransferTimeRule }>
     */
    List<TransferTimeRule> addDtoList2Entity(List<TransferTimeRuleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link TransferTimeRuleModifyDto }
     */
    TransferTimeRuleModifyDto putVo2Dto(TransferTimeRulePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link TransferTimeRule }
     */
    TransferTimeRule modifyDto2Entity(TransferTimeRuleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link TransferTimeRuleQueryDto }
     */
    TransferTimeRuleQueryDto queryVo2Dto(TransferTimeRuleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link TransferTimeRuleViewDto }
     */
    TransferTimeRuleViewDto entity2ViewDto(TransferTimeRule source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferTimeRuleViewDto }>
     */
    List<TransferTimeRuleViewDto> entityList2ViewDtoList(List<TransferTimeRule> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TransferTimeRuleGetVo }
     */
    TransferTimeRuleGetVo entity2Vo(TransferTimeRule source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferTimeRuleGetVo }>
     */
    List<TransferTimeRuleGetVo> entityList2VoList(List<TransferTimeRule> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TransferTimeRuleGetVo }
     */
    TransferTimeRuleGetVo viewDto2Vo(TransferTimeRuleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferTimeRuleGetVo }>
     */
    List<TransferTimeRuleGetVo> viewDtoList2Vo(List<TransferTimeRuleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link TransferTimeRuleViewDto }>
     */
    PageInfo<TransferTimeRuleViewDto> entityPage2ViewPage(PageInfo<TransferTimeRule> source);
}
