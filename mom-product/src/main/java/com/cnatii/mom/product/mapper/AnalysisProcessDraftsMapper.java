package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.product.entity.AnalysisProcessDrafts;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.vo.input.AnalysisProcessDraftsPostVo;
import com.cnatii.mom.product.vo.input.AnalysisProcessDraftsPutVo;
import com.cnatii.mom.product.vo.input.EasyPoiAnalysisProcessDrafts;
import com.cnatii.mom.product.vo.input.poi.EasyPoiBatchAnalysisProcessDrafts;
import com.cnatii.mom.product.vo.output.AnalysisProcessDraftsGetVo;
import com.cnatii.mom.product.vo.query.AnalysisProcessDraftsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序分析草稿箱表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AnalysisProcessDraftsMapper {

    AnalysisProcessDraftsMapper INSTANCE = Mappers.getMapper(AnalysisProcessDraftsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsAddDto }
     */
    AnalysisProcessDraftsAddDto postVo2Dto(AnalysisProcessDraftsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AnalysisProcessDrafts }
     */
    AnalysisProcessDrafts addDto2Entity(AnalysisProcessDraftsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AnalysisProcessDrafts }>
     */
    List<AnalysisProcessDrafts> addDtoList2Entity(List<AnalysisProcessDraftsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsModifyDto }
     */
    AnalysisProcessDraftsModifyDto putVo2Dto(AnalysisProcessDraftsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AnalysisProcessDrafts }
     */
    AnalysisProcessDrafts modifyDto2Entity(AnalysisProcessDraftsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsQueryDto }
     */
    AnalysisProcessDraftsQueryDto queryVo2Dto(AnalysisProcessDraftsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsViewDto }
     */
    AnalysisProcessDraftsViewDto entity2ViewDto(AnalysisProcessDrafts source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    List<AnalysisProcessDraftsViewDto> entityList2ViewDtoList(List<AnalysisProcessDrafts> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsGetVo }
     */
    AnalysisProcessDraftsGetVo entity2Vo(AnalysisProcessDrafts source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AnalysisProcessDraftsGetVo }>
     */
    List<AnalysisProcessDraftsGetVo> entityList2VoList(List<AnalysisProcessDrafts> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsGetVo }
     */
    AnalysisProcessDraftsGetVo viewDto2Vo(AnalysisProcessDraftsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AnalysisProcessDraftsGetVo }>
     */
    List<AnalysisProcessDraftsGetVo> viewDtoList2Vo(List<AnalysisProcessDraftsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AnalysisProcessDraftsViewDto }>
     */
    PageInfo<AnalysisProcessDraftsViewDto> entityPage2ViewPage(PageInfo<AnalysisProcessDrafts> source);

    /**
     * 简单poi2添加dto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsAddDto }
     */
    AnalysisProcessDraftsAddDto easyPoi2AddDto(EasyPoiAnalysisProcessDrafts source);

    AnalysisProcessDraftsAddDto easyPoiBatch2AddDto(EasyPoiBatchAnalysisProcessDrafts source);

    /**
     * 数据dto2产品dto
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsAddDto }
     */
    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "creator", ignore = true),
            @Mapping(target = "createName", ignore = true),
            @Mapping(target = "updater", ignore = true),
            @Mapping(target = "updateName", ignore = true),
            @Mapping(target = "updateTime", ignore = true),
    })
    AnalysisProcessDraftsAddDto dataDto2ProductDto(DataProcessLibViewDto source);

    /**
     * 草案vo2分析添加dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisProcessAddDto }
     */
    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "workshop", source = "workshopCode"),
            @Mapping(target = "component", source = "componentCode"),
    })
    ModelAnalysisProcessAddDto draftsVo2AnalysisAddDto(AnalysisProcessDrafts source);

    /**
     * 模型分析vo2草案vo
     *
     * @param source 来源
     * @return {@link AnalysisProcessDraftsAddDto }
     */
    AnalysisProcessDraftsAddDto modelAnalysisVo2DraftVo(ModelAnalysisProcess source);

    @Mappings({
            @Mapping(target = "processId", source = "id")
    })
    ModelAnalysisProcessAddDto dataProcessLib2AddDto(DataProcessLibViewDto source);

}
