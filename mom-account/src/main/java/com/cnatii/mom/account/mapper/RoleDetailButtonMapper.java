package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.vo.input.RoleDetailButtonPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailButtonPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailButtonGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailButtonQueryVo;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailButtonViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 权限详情按钮表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RoleDetailButtonMapper {

    RoleDetailButtonMapper INSTANCE = Mappers.getMapper(RoleDetailButtonMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailButtonAddDto }
     */
    RoleDetailButtonAddDto postVo2Dto(RoleDetailButtonPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetailButton }
     */
    RoleDetailButton addDto2Entity(RoleDetailButtonAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailButton }>
     */
    List<RoleDetailButton> addDtoList2Entity(List<RoleDetailButtonAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailButtonModifyDto }
     */
    RoleDetailButtonModifyDto putVo2Dto(RoleDetailButtonPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetailButton }
     */
    RoleDetailButton modifyDto2Entity(RoleDetailButtonModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailButtonQueryDto }
     */
    RoleDetailButtonQueryDto queryVo2Dto(RoleDetailButtonQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RoleDetailButtonViewDto }
     */
    RoleDetailButtonViewDto entity2ViewDto(RoleDetailButton source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailButtonViewDto }>
     */
    List<RoleDetailButtonViewDto> entityList2ViewDtoList(List<RoleDetailButton> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailButtonGetVo }
     */
    RoleDetailButtonGetVo entity2Vo(RoleDetailButton source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailButtonGetVo }>
     */
    List<RoleDetailButtonGetVo> entityList2VoList(List<RoleDetailButton> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailButtonGetVo }
     */
    RoleDetailButtonGetVo viewDto2Vo(RoleDetailButtonViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailButtonGetVo }>
     */
    List<RoleDetailButtonGetVo> viewDtoList2Vo(List<RoleDetailButtonViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RoleDetailButtonViewDto }>
     */
    PageInfo<RoleDetailButtonViewDto> entityPage2ViewPage(PageInfo<RoleDetailButton> source);

    List<RoleDetailButton> viewDtoList2EntityList(List<RoleDetailButtonViewDto> source);
}
