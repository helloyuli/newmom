package com.cnatii.mom.crop.es.entity;

import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;

/**
 * @ClassName DocumentPrint
 * @Description 包次打印次数记录
 * @Author fyname
 * @Date 2023-11-05 10:25
 * @Version 1.0
 */
@Data
@IndexName(value = "documentprint")
public class PackagePrint {

    /**
     * es中的唯一id,如果你想自定义es中的id为你提供的id,比如MySQL中的id,请将注解中的type指定为customize,如此id便支持任意数据类型)
     * 同裁剪包次打印主键
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String id;

    /**
     * 文档内容,指定了类型及存储/查询分词器
     */
    @IndexField(value = "print_number")
    private Integer printNumber;

}
