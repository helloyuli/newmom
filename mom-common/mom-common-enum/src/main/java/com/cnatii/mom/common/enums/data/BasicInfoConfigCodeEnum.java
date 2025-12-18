package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 基础信息配置枚举
 *
 * @author zhuangwj
 * @date 2023/09/13
 */
@Getter
public enum BasicInfoConfigCodeEnum implements EnumMessage {
    /**
     * IOT园区
     */
    IOT_PARK(" IOT园区", "iotPark"),
    /**
     * 忽略配套报工工段
     * {"code":"忽略的款号","name":"忽略的工段用;分割"}
     */
    CROPIGNOREWORKSHOPCODE("忽略配套报工工段", "cropIgnoreWorkshopCode"),
    /**
     * 账单日期
     * {"code":"月份","name":"账单日(截止时间)"}
     */
    BILLDATA("账单日期", "billData"),
    /**
     * 吊挂负责人
     */
    HANGEROWNER("吊挂负责人", "hangerOwner"),
    /**
     * 吊挂上报忽略工序
     */
    HANGERIGNOREPROCESSCODE("吊挂上报忽略工序", "hangerIgnoreProcessCode"),
    /**
     * 计件工资充公部门代码
     */
    CONFISCATEDEPTCODE("计件工资充公部门代码", "pieceworkConfiscateDeptCode"),
    /**
     * 吊挂上报忽略工号
     */
    HANGERIGNOREUSERWORKCODE("吊挂上报忽略工号", "hangerIgnoreUserWorkCode"),
    /**
     * 吊挂货号翻单处理
     */
    HANGERARTICLENOCHANGE("吊挂货号翻单处理", "hangerArticleNoChange"),
    /**
     * 吊挂双件流
     */
    HANGERTWOPIECEFLOW("吊挂双件流", "hangerTwoPieceFlow"),
    /**
     * 吊挂审核推送名单
     */
    HANGERAPPROVEUSERLIST("吊挂审核推送名单", "hangerApproveUserList"),
    /**
     * 长汀车缝机器人
     */
    SEWINGROBOTBYCT("长汀车缝机器人", "sewingRobotByCT"),

    /**
     * 长汀加工方案机器人
     */
    WORKSCHEMEROBOTBYCT("长汀加工方案机器人", "workSchemeRobotByCT"),

    /**
     * 邮件抄送领导邮箱默认回写(工号)
     */
    EMAILWORKNO("采购订单抄送领导邮箱默认回写(工号)", "emailworkNo"),

    /**
     * 邮件抄送仓储负责人（工号）
     */
    WMSEMAILWORKNO("邮件抄送仓储负责人（工号）", "wmsEmailworkNo"),


    /**
     * 吊挂平衡率（工号）
     */
    YIELDBALANCERATINGWORKNO("车缝-吊挂产量平衡率预警通知负责人（工号）", "yieldBalanceRatingWorkNo"),

    /**
     * sap信息
     */
    SAPDATA("sap信息", "sapData"),

    /**
     * 配套工价同步财务系统工段和部门映射
     */
    CROWORKSHOPWAGEROUTEPRICE("配套工价同步财务系统工段和部门映射", "croWorkshopWageRoutePrice"),

    /**
     * 配套工价同步财务系统工段和部门映射(新)
     */
    CROWORKSHOPWAGEROUTEPRICE_NEW("配套工价同步财务系统工段和部门映射(新)", "croWorkshopWageRoutePriceNew"),

    /**
     * 配套报工审核通知组长配置(工号)
     */
    RECORDCROPAUTOMATICREVIEWWORKNO("配套报工审核通知组长配置(工号)", "recordCropAutomaticReviewWorkNo");

    private final String code;
    private final String name;

    BasicInfoConfigCodeEnum(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        BasicInfoConfigCodeEnum[] values = values();

        for (BasicInfoConfigCodeEnum areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }
}
