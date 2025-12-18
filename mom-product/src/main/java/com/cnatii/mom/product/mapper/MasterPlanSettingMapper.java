package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanSettingAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanSettingModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanSettingQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanSettingViewDto;
import com.cnatii.mom.product.entity.MasterPlanSetting;
import com.cnatii.mom.product.vo.input.MasterPlanSettingPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanSettingPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanSettingGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanSettingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-预排设置 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanSettingMapper {


    MasterPlanSettingMapper INSTANCE = Mappers.getMapper(MasterPlanSettingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanSettingAddDto }
     */
    MasterPlanSettingAddDto postVo2Dto(MasterPlanSettingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanSetting }
     */
    MasterPlanSetting addDto2Entity(MasterPlanSettingAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanSetting }>
     */
    List<MasterPlanSetting> addDtoList2Entity(List<MasterPlanSettingAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanSettingModifyDto }
     */
    MasterPlanSettingModifyDto putVo2Dto(MasterPlanSettingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanSetting }
     */
    MasterPlanSetting modifyDto2Entity(MasterPlanSettingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanSettingQueryDto }
     */
    MasterPlanSettingQueryDto queryVo2Dto(MasterPlanSettingQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanSettingViewDto }
     */
    MasterPlanSettingViewDto entity2ViewDto(MasterPlanSetting source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanSettingViewDto }>
     */
    List<MasterPlanSettingViewDto> entityList2ViewDtoList(List<MasterPlanSetting> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanSettingGetVo }
     */
    MasterPlanSettingGetVo entity2Vo(MasterPlanSetting source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanSettingGetVo }>
     */
    List<MasterPlanSettingGetVo> entityList2VoList(List<MasterPlanSetting> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanSettingGetVo }
     */
    MasterPlanSettingGetVo viewDto2Vo(MasterPlanSettingViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanSettingGetVo }>
     */
    List<MasterPlanSettingGetVo> viewDtoList2Vo(List<MasterPlanSettingViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanSettingViewDto }>
     */
    PageInfo<MasterPlanSettingViewDto> entityPage2ViewPage(PageInfo<MasterPlanSetting> source);
}
