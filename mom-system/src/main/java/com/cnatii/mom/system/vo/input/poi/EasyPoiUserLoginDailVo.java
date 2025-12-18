package com.cnatii.mom.system.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * 用户登录报表导入对象
 *
 * @author WangY
 * @date 2024/12/23
 */
@Data
public class EasyPoiUserLoginDailVo {
    /**
     * 使用年月
     */
    @Excel(name = "使用年月")
    private String usedDate;

    /**
     * 工号
     */
    @Excel(name = "工号")
    private String workNo;

}
