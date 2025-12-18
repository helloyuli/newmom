package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 检验按钮状态(1:可用 0:不可用)
 *
 * @author lfh
 * @date 2024 /04/16 15:30
 */
@Getter
public enum InoutReceiptType implements EnumMessage {

    /**
     * Purchase receipt type.
     */
    PURCHASE_IN("采购入库", "1"),

    /**
     * Production receipt type.
     */
    PRODUCTION_IN("生产入库", "2"),

    /**
     * Requisition return receipt type.
     */
    REQUISITION_RETURN_IN("领用退回入库", "3"),

    /**
     * Transfer receipt type.
     */
    TRANSFER_IN("调拨入库", "4"),

    /**
     * Move receipt type.
     */
    MOVE_IN("移入出库", "5"),

    /**
     * Inventory shortage receipt type.
     */
    INVENTORY_SHORTAGE_IN("盘盈入库", "6"),

    /**
     * Other receipt type.
     */
    OTHER_IN("其他入库", "7"),

    /**
     * Return receipt type.
     */
    COLLECT_OUT("领用出库", "8"),

    /**
     * Sales receipt type.
     */
    SALES_OUT("销售出库", "9"),

    /**
     * Transfer receipt type.
     */
    TRANSFER_OUT("调拨出库", "10"),

    /**
     * Move receipt type.
     */
    REAMOVE_OUT("移出出库", "11"),

    /**
     * Inventory deficiency receipt type.
     */
    INVENTORY_DEFICIENCY_OUT("盘亏出库", "12"),

    /**
     * Other receipt type.
     */
    OTHER_OUT("其他出库", "13"),

    /**
     * Return receipt type.
     */
    RETURN_OUT("退货出库", "14");

    private final String code;
    private final String name;

    InoutReceiptType(String name, String code) {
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
        InoutReceiptType[] values = values();

        for (InoutReceiptType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
