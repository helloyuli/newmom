package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowPutVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowToPostVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowShowGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位工序流 转换器
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankProcessFlowMapper {

    RankProcessFlowMapper INSTANCE = Mappers.getMapper(RankProcessFlowMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowAddDto }
     */
    RankProcessFlowAddDto postVo2Dto(RankProcessFlowPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessFlow }
     */
    RankProcessFlow addDto2Entity(RankProcessFlowAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlow }>
     */
    List<RankProcessFlow> addDtoList2Entity(List<RankProcessFlowAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowModifyDto }
     */
    RankProcessFlowModifyDto putVo2Dto(RankProcessFlowPutVo source);

    /**
     * 将vo列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowModifyDto }>
     */
    List<RankProcessFlowModifyDto> putVoList2DtoList(List<RankProcessFlowPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessFlow }
     */
    RankProcessFlow modifyDto2Entity(RankProcessFlowModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowQueryDto }
     */
    RankProcessFlowQueryDto queryVo2Dto(RankProcessFlowQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankProcessFlowViewDto }
     */
    RankProcessFlowViewDto entity2ViewDto(RankProcessFlow source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowViewDto }>
     */
    List<RankProcessFlowViewDto> entityList2ViewDtoList(List<RankProcessFlow> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankProcessFlowGetVo }
     */
    RankProcessFlowGetVo entity2Vo(RankProcessFlow source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowGetVo }>
     */
    List<RankProcessFlowGetVo> entityList2VoList(List<RankProcessFlow> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankProcessFlowGetVo }
     */
    RankProcessFlowGetVo viewDto2Vo(RankProcessFlowViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowGetVo }>
     */
    List<RankProcessFlowGetVo> viewDtoList2Vo(List<RankProcessFlowViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    PageInfo<RankProcessFlowViewDto> entityPage2ViewPage(PageInfo<RankProcessFlow> source);

    /**
     * 实体2添加列表
     *
     * @param modelProcessFlowList 模型工艺流程表
     * @return {@link List }<{@link RankProcessFlowAddDto }>
     */
    List<RankProcessFlowAddDto> entity2AddList(List<ProcessFlow> modelProcessFlowList);

    /**
     * 张贴到vo2 dto
     *
     * @param postVo 后置vo
     * @return {@link RankProcessFlowToAddDto }
     */
    RankProcessFlowToAddDto postToVo2Dto(RankProcessFlowToPostVo postVo);

    /**
     * 要排序模型
     *
     * @param processLibList 进程库列表
     * @return {@link List }<{@link RankProcessFlow }>
     */
    List<RankProcessFlow> modelToRank(List<ProcessFlowViewDto> processLibList);

    /**
     * 显示视图2显示vo
     *
     * @param showViewDtoList 显示视图dto列表
     * @return {@link List }<{@link RankProcessFlowShowGetVo }>
     */
    List<RankProcessFlowShowGetVo> showView2ShowVo(List<RankProcessFlowShowViewDto> showViewDtoList);

    /**
     * 流列表2级流列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlow }>
     */
    List<RankProcessFlow> flowList2RankFlowList(List<ProcessFlow> source);
}
