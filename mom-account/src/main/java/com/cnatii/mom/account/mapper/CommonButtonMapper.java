package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.vo.input.EasyPoiCommonButtonVo;
import com.cnatii.mom.common.account.dto.add.CommonButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.CommonButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.cnatii.mom.account.entity.CommonButton;
import com.cnatii.mom.account.vo.input.CommonButtonPostVo;
import com.cnatii.mom.account.vo.input.CommonButtonPutVo;
import com.cnatii.mom.account.vo.output.CommonButtonGetVo;
import com.cnatii.mom.account.vo.query.CommonButtonQueryVo;
import com.cnatii.mom.common.account.dto.add.CommonButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.CommonButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 公共按钮表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CommonButtonMapper {
    /**
     * 创建CommonButtonMapper的单例实例，通过Mappers.getMapper自动获取其实现类
     */
    CommonButtonMapper INSTANCE = Mappers.getMapper(CommonButtonMapper.class);

    /**
     * 将CommonButtonPostVo转换为CommonButtonAddDt
     *
     * @param source
     * @return
     */
    CommonButtonAddDto postVo2Dto(CommonButtonPostVo source);

    /**
     * 将CommonButtonAddDto转换为CommonButton实体
     *
     * @param source
     * @return
     */
    CommonButton addDto2Entity(CommonButtonAddDto source);

    /**
     * 将CommonButtonAddDto的列表转换为CommonButton实体的列表
     *
     * @param source
     * @return
     */
    List<CommonButton> addDtoList2Entity(List<CommonButtonAddDto> source);

    /**
     * 将CommonButtonPutVo转换为CommonButtonModifyDto
     *
     * @param source
     * @return
     */
    CommonButtonModifyDto putVo2Dto(CommonButtonPutVo source);

    /**
     * 将CommonButtonModifyDto转换为CommonButton实
     *
     * @param source
     * @return
     */
    CommonButton modifyDto2Entity(CommonButtonModifyDto source);

    /**
     * 将CommonButtonQueryVo转换为CommonButtonQueryDto
     *
     * @param source
     * @return
     */
    CommonButtonQueryDto queryVo2Dto(CommonButtonQueryVo source);

    /**
     * 将CommonButton转换为CommonButtonViewDto
     *
     * @param source
     * @return
     */
    CommonButtonViewDto entity2ViewDto(CommonButton source);

    /**
     * 将CommonButton的列表转换为CommonButtonViewDto的列表
     *
     * @param source
     * @return
     */
    List<CommonButtonViewDto> entityList2ViewDtoList(List<CommonButton> source);

    /**
     * 将CommonButton转换为CommonButtonGetVo
     *
     * @param source
     * @return
     */
    CommonButtonGetVo entity2Vo(CommonButton source);

    /**
     * 将CommonButton的列表转换为CommonButtonGetVo的列表
     *
     * @param source
     * @return
     */
    List<CommonButtonGetVo> entityList2VoList(List<CommonButton> source);

    /**
     * 将CommonButtonViewDto转换为CommonButtonGetVo
     *
     * @param source
     * @return
     */
    CommonButtonGetVo viewDto2Vo(CommonButtonViewDto source);

    /**
     * 将CommonButtonViewDto的列表转换为CommonButtonGetVo的列表
     *
     * @param source
     * @return
     */
    List<CommonButtonGetVo> viewDtoList2Vo(List<CommonButtonViewDto> source);

    /**
     * 将CommonButton的分页结果转换为CommonButtonViewDto的分页结果
     *
     * @param source
     * @return
     */
    PageInfo<CommonButtonViewDto> entityPage2ViewPage(PageInfo<CommonButton> source);

    List<CommonButtonAddDto> easypoiList2AddList(List<EasyPoiCommonButtonVo> source);
}
