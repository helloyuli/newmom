package com.cnatii.mom.hanger.ina.vo;

import java.io.Serializable;
import lombok.Data;

@Data
public class TagAttribute implements Serializable  {
    /**
     * 标签属性
     */

        /**
         * 属性（字段编码）(例如：Style、Color; 需要提前配置属性范围，只接收配置范围内属性;出具《约定属性表》
         * 	)
         */
        private String Attribute;

        /**
         * 属性名称（字段描述）(例如：款式、颜色	)
         */
        private String AttributeName;

        /**
         * 属性详情名(例如：红色、白色	)
         */
        private String AttributeDetailName;

        /**
         * 属性详情值（料号） (例如：red、white	)
         */
        private String AttributeDetailValue;
}
