package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.cnatii.mom.hanger.vo.input.HumanBillPostVo;
import com.cnatii.mom.hanger.vo.input.HumanBillPutVo;
import com.cnatii.mom.hanger.vo.output.HumanBillGetVo;
import com.cnatii.mom.hanger.vo.query.HumanBillQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 手工打菲 转换器
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface HumanBillMapper {

    HumanBillMapper INSTANCE = Mappers.getMapper(HumanBillMapper.class);

    /**
     * postVo2Dto
     *
     * @param source
     * @return
     */
    HumanBillAddDto postVo2Dto(HumanBillPostVo source);

    /**
     * addDto2Entity
     *
     * @param source
     * @return
     */
    HumanBill addDto2Entity(HumanBillAddDto source);

    /**
     * 将dto添加到list2实体
     *
     * @param source 来源
     * @return {@link List }<{@link HumanBill }>
     */
    List<HumanBill> addDtoList2Entity(List<HumanBillAddDto> source);

    /**
     * 将vo2 dto放入
     *
     * @param source 来源
     * @return {@link HumanBillModifyDto }
     */
    HumanBillModifyDto putVo2Dto(HumanBillPutVo source);

    /**
     * 修改Dto转换成实体
     *
     * @param source 来源
     * @return {@link HumanBill }
     */
    HumanBill modifyDto2Entity(HumanBillModifyDto source);

    /**
     * 查询vo2 dto
     *
     * @param source 来源
     * @return {@link HumanBillQueryDto }
     */
    HumanBillQueryDto queryVo2Dto(HumanBillQueryVo source);

    /**
     * 实体对象转换成VO对象查看dto
     *
     * @param source 来源
     * @return {@link HumanBillViewDto }
     */
    HumanBillViewDto entity2ViewDto(HumanBill source);

    /**
     * 实体列表2视图dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HumanBillViewDto }>
     */
    List<HumanBillViewDto> entityList2ViewDtoList(List<HumanBill> source);

    /**
     * 实体对象转换成VO对象 vo
     *
     * @param source 来源
     * @return {@link HumanBillGetVo }
     */
    HumanBillGetVo entity2Vo(HumanBill source);

    /**
     * 实体对象列表转换成VO对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link HumanBillGetVo }>
     */
    List<HumanBillGetVo> entityList2VoList(List<HumanBill> source);

    /**
     * 视图DTO转换成VO
     *
     * @param source 来源
     * @return {@link HumanBillGetVo }
     */
    HumanBillGetVo viewDto2Vo(HumanBillViewDto source);

    /**
     * 查看dto列表2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link HumanBillGetVo }>
     */
    List<HumanBillGetVo> viewDtoList2Vo(List<HumanBillViewDto> source);

    /**
     * 实体页面2视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HumanBillViewDto }>
     */
    PageInfo<HumanBillViewDto> entityPage2ViewPage(PageInfo<HumanBill> source);
}
