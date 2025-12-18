package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.cnatii.mom.hanger.entity.WarehsRules;
import com.cnatii.mom.hanger.vo.input.WarehsRulesPostVo;
import com.cnatii.mom.hanger.vo.input.WarehsRulesPutVo;
import com.cnatii.mom.hanger.vo.output.WarehsRulesGetVo;
import com.cnatii.mom.hanger.vo.query.WarehsRulesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 入库规则 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-03-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarehsRulesMapper {

    WarehsRulesMapper INSTANCE = Mappers.getMapper(WarehsRulesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WarehsRulesAddDto }
     */
    WarehsRulesAddDto postVo2Dto(WarehsRulesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WarehsRules }
     */
    WarehsRules addDto2Entity(WarehsRulesAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WarehsRules }>
     */
    List<WarehsRules> addDtoList2Entity(List<WarehsRulesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WarehsRulesModifyDto }
     */
    WarehsRulesModifyDto putVo2Dto(WarehsRulesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WarehsRules }
     */
    WarehsRules modifyDto2Entity(WarehsRulesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WarehsRulesQueryDto }
     */
    WarehsRulesQueryDto queryVo2Dto(WarehsRulesQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WarehsRulesViewDto }
     */
    WarehsRulesViewDto entity2ViewDto(WarehsRules source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehsRulesViewDto }>
     */
    List<WarehsRulesViewDto> entityList2ViewDtoList(List<WarehsRules> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WarehsRulesGetVo }
     */
    WarehsRulesGetVo entity2Vo(WarehsRules source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehsRulesGetVo }>
     */
    List<WarehsRulesGetVo> entityList2VoList(List<WarehsRules> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WarehsRulesGetVo }
     */
    WarehsRulesGetVo viewDto2Vo(WarehsRulesViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehsRulesGetVo }>
     */
    List<WarehsRulesGetVo> viewDtoList2Vo(List<WarehsRulesViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WarehsRulesViewDto }>
     */
    PageInfo<WarehsRulesViewDto> entityPage2ViewPage(PageInfo<WarehsRules> source);
}
