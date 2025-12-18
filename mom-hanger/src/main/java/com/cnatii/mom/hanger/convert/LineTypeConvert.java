package com.cnatii.mom.hanger.convert;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.cnatii.mom.common.enums.hanger.LineType;
import lombok.extern.slf4j.Slf4j;

/**
 * 线内线外转换器
 *
 * @author WangY
 * @date 2024/04/16
 */
@Slf4j
public class LineTypeConvert implements Converter<Integer> {

    @Override
    public Class<?> supportJavaTypeKey() {
        return Integer.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }

    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        if (cellData == null || cellData.getType() == null) {
            return null;
        }
        String stringValue = cellData.getStringValue();
        for (LineType value : LineType.values()) {
            if (value.getName().equals(stringValue)) {
                return value.getCode();
            }
        }
        return null;

    }

    @Override
    public WriteCellData<?> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        if (value == null) {
            return new WriteCellData<>("");
        }
        return new WriteCellData<>(LineType.getNameByCode(value));
    }



}
