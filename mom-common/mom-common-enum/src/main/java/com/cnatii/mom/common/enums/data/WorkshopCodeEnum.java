package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工段编码
 *
 * @author zhuangwj
 * @date 2023/11/22
 */
@Getter
public enum WorkshopCodeEnum implements EnumMessage {
    /*
   裁剪-裁剪报工crop_bed_detail
    */
    CJ("裁剪", "CJ"),
    /*
  拉布-裁剪报工InstructSpreaderDetail
   */
    LB("拉布", "LB"),
    /*
   外发印绣花-裁片外发crop_dispatch
    */
    WFYXH("外发印花", "WFYXH"),
    WFXH("外发绣花", "WFXH"),
    /*
   烫画-裁片外发crop_dispatch
    */
    TH("烫画", "TH"),
    TH1("贴合", "TH1"),
    /*
  烫画-裁片外发crop_dispatch
   */
    CR("充绒", "CR"),
    /*
   激切胶冲孔-裁片外发crop_dispatch
    */
    QJCK("激/切胶冲孔", "QJCK"),
    /*
   裁剪验片-裁片验片  线外报工有工段无工序
    */
    CJYP("裁剪验片", "CJYP"),
    /*
   印绣花验片-印绣花验片 线外报工有工段无工序
    */
    YXHYP("印绣花验片", "YXHYP"),
    /*
  裁片超市
   */
    CPCS("裁片超市", "CPCS"),
    /*
   验烫画-印绣花验片 线外报工有工段无工序
    */
    YTH("验烫画", "YTH"),
    /*
   烫画组烫胶-线外报工
    */
    THZTJ("烫画组烫胶", "THZTJ"),
    /*
   仓库线外组-线外报工
    */
    CKXWZ("仓库线外组", "CKXWZ"),
    /*
   烫画组烫膜-线外报工
    */
    THZTM("烫画组烫膜", "THZTM"),
    /*
   模版车间-线外报工
    */
    MB("模版", "MB"),
    /*
    配套线外组-线外报工
     */
    PTZXW("配套线外组", "PTZXW"),
    /*
  模版车间-线外报工
   */
    DG("吊挂", "DG"),
    /*
  模版车间-线外报工
   */
    FZXW("缝制线外", "FZXW"),
    /**
     * 编号
     */
    BH("编号", "BH"),

    /**
     * 车缝
     */
    CF("车缝", "CF"),
    /**
     * 配送车间
     */
    PSCJ("配送车间", "PSCJ");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    WorkshopCodeEnum(String name, String code) {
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
        WorkshopCodeEnum[] values = values();

        for (WorkshopCodeEnum materialType : values) {
            if (materialType.getCode().equals(code)) {
                return materialType.getName();
            }
        }
        return null;
    }


    /**
     * 通过code返回Name
     *
     * @param name name
     * @return {@link String}
     */
    public static String getCodeByName(String name) {
        WorkshopCodeEnum[] values = values();

        for (WorkshopCodeEnum materialType : values) {
            if (materialType.getName().equals(name)) {
                return materialType.getCode();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
