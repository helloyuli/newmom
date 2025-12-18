package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The enum Time.
 *
 * @author sxm
 * @describe 产量时间段
 * @date 2024 /3/14 17:04
 */
@Getter
@AllArgsConstructor
public enum Time {
    //当对应班组在看板中上班时间为8:00-21:10时，展现时段为8:00-10:00,、10:00-12:00、13:30-15:30、15:30-17:30、18:10-21:10
    //当对应班组在看板中上班时间为8:00-20:10时，展现时段为8:00-10:00,、10:00-12:00、13:30-15:30、15:30-17:30、18:10-20:10
    //当对应班组在看板中上班时间为8:00-17:30时，展现时段为8:00-10:00,、10:00-12:00、13:30-15:30、15:30-17:30
    /**
     * 8:00-10:00
     */
    EIGHT_TO_TEN("08:00-10:00", LocalTime.of(6, 0), LocalTime.of(9, 59, 59)),
    /**
     * 10:00-12:00
     */
    TEN_TO_TWELVE("10:00-12:00", LocalTime.of(10, 0), LocalTime.of(11, 59, 59)),
    /**
     * 13:30-15:30
     */
    TWELVE_TO_FIFTEEN("13:30-15:30", LocalTime.of(13, 00), LocalTime.of(15, 29, 59)),
    /**
     * 15:30-17:30
     */
    FIFTEEN_TO_EIGHTEEN("15:30-17:30", LocalTime.of(15, 30), LocalTime.of(17, 30, 59)),
    /**
     * 18:10-20:10
     */
    EIGHTEEN_TO_TWENTY("18:10-20:10", LocalTime.of(18, 10), LocalTime.of(20, 9, 59)),
    /**
     * 18:10-21:10
     */
    EIGHTEEN_TO_TWENTY_ONE("18:10-21:10", LocalTime.of(18, 10), LocalTime.of(21, 9, 59));

    /**
     * @describe 报表显示时间
     **/
    private final String time;

    /**
     * @describe 实际产量计算开始时间
     **/
    private final LocalTime startTime;

    /**
     * @describe 实际产量计算结束时间
     **/
    private final LocalTime endTime;

    /**
     * Gets time str.
     *
     * @return the time str
     */
    public static List<String> getTimeStr(Integer timeCode) {
        List<String> timeStrList = new ArrayList<>();
        timeStrList.add("08:00-10:00");
        timeStrList.add("10:00-12:00");
        timeStrList.add("13:30-15:30");
        timeStrList.add("15:30-17:30");
        if (WorkTimeEnum.ELEVEN.getCode().equals(timeCode)){
            timeStrList.add("18:10-21:10");
        }
        if (WorkTimeEnum.TEN.getCode().equals(timeCode)){
            timeStrList.add("18:10-20:10");
        }
        return timeStrList;
    }
}
