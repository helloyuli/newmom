package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 Dao 接口
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper
public interface InstructFormCropSortDao extends BaseMapper<InstructFormCropSort> {


    /**
     * 根据设置id 查询序号
     * @param instructFormId
     * @return
     */
    public List<InstructFormCropSort> queryByInstructFormId(@Param(value="instructFormId") String instructFormId);


    /**
     * 根据工作指令单主键修改
     * @param instructFormId
     * @return
     */
    public int updateInstructFormCropSortById(@Param(value="instructFormId")String instructFormId);

    /**
     * 批量更新顺序号
     * @param instructFormCropSortList
     * @return
     */
    public int updateBatchById(List<InstructFormCropSort> instructFormCropSortList);

    List<InstructFormCropSortViewDto> queryCropSortPlanPage(@Param(Constants.WRAPPER) Wrapper<InstructFormCropSort> queryWrapper);
}
