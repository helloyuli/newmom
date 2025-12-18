package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerSingleFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.vo.input.SingleFlowPostVo;
import com.cnatii.mom.hanger.vo.input.SingleFlowPutVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.SingleFlowQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片上架单件流表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SingleFlowMapper {

    SingleFlowMapper INSTANCE = Mappers.getMapper(SingleFlowMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerSingleFlowAddDto }
     */
    HangerSingleFlowAddDto postVo2Dto(SingleFlowPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SingleFlow }
     */
    SingleFlow addDto2Entity(HangerSingleFlowAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SingleFlow }>
     */
    List<SingleFlow> addDtoList2Entity(List<HangerSingleFlowAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerSingleFlowModifyDto }
     */
    HangerSingleFlowModifyDto putVo2Dto(SingleFlowPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SingleFlow }
     */
    SingleFlow modifyDto2Entity(HangerSingleFlowModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerSingleFlowQueryDto }
     */
    HangerSingleFlowQueryDto queryVo2Dto(SingleFlowQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerSingleFlowViewDto }
     */
    HangerSingleFlowViewDto entity2ViewDto(SingleFlow source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerSingleFlowViewDto }>
     */
    List<HangerSingleFlowViewDto> entityList2ViewDtoList(List<SingleFlow> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SingleFlowGetVo }
     */
    SingleFlowGetVo entity2Vo(SingleFlow source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SingleFlowGetVo }>
     */
    List<SingleFlowGetVo> entityList2VoList(List<SingleFlow> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SingleFlowGetVo }
     */
    SingleFlowGetVo viewDto2Vo(HangerSingleFlowViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SingleFlowGetVo }>
     */
    List<SingleFlowGetVo> viewDtoList2Vo(List<HangerSingleFlowViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerSingleFlowViewDto }>
     */
    PageInfo<HangerSingleFlowViewDto> entityPage2ViewPage(PageInfo<SingleFlow> source);

    /**
     * print2单流
     *
     * @param instructFormPrintViewDto 指示表单打印视图dto
     * @return {@link HangerSingleFlowAddDto }
     */
    HangerSingleFlowAddDto print2SingleFlow(InstructFormPrintViewDto instructFormPrintViewDto);
}
