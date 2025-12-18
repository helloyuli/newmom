package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 款详情条码详情表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface ModelDetailBarcodeDao extends BaseMapper<ModelDetailBarcode> {
    int totoalCount(ModelDetailBarcodeQueryDto queryDto);

}
