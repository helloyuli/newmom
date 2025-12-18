package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.InstructFormCropInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息设置表 Dao 接口
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Mapper
public interface InstructFormCropInfoDao extends BaseMapper<InstructFormCropInfo> {


    /**
     * 工作指令单id 查询序号
     * @param instructFormId
     * @return
     */
    public List<InstructFormCropInfo> queryByInstructFormId(@Param(value="instructFormId") String instructFormId);

    /**
     * 根据主键修改
     * @param instructFormId
     * @return
     */
    public int updateInstructFormCropInfoById(@Param(value="instructFormId") String instructFormId);

}
