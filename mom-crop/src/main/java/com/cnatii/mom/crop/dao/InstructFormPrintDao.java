package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录 Dao 接口
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Mapper
public interface InstructFormPrintDao extends BaseMapper<InstructFormPrint> {


    /**
     * 批量更新打印次数
     * @param instructFormPrintList
     * @return
     */
    public int updateBatchById(List<InstructFormPrint> instructFormPrintList);
}