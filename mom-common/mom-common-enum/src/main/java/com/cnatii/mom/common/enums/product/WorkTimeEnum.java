package com.cnatii.mom.common.enums.product;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalTime;

/**
 * The enum Work time enum.
 */
@Getter
@AllArgsConstructor
public enum WorkTimeEnum {
    /**
     * Eleven work time enum.
     */
    ELEVEN(1, LocalTime.of(8, 0, 0), LocalTime.of(21, 10, 0), 11),
    /**
     * Ten work time enum.
     */
    TEN(2, LocalTime.of(8, 0, 0), LocalTime.of(20, 10, 0), 10),
    /**
     * Eight work time enum.
     */
    EIGHT(3, LocalTime.of(8, 0, 0), LocalTime.of(17, 30, 0), 8);

    private Integer code;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer workTime;

    /**
     * Gets work time by code.
     *
     * @param code the code
     * @return the work time by code
     */
    public static WorkTimeEnum getWorkTimeByCode(Integer code) {
        for (WorkTimeEnum workTimeEnum : WorkTimeEnum.values()) {
            if (workTimeEnum.getCode().equals(code)) {
                return workTimeEnum;
            }
        }
        return null;
    }

    /**
     * Gets work time code by time.
     *
     * @param startTime the start time
     * @param endTime   the end time
     * @return the work time code by time
     */
    public static Integer getWorkTimeCodeByTime(LocalTime startTime, LocalTime endTime) {
        for (WorkTimeEnum workTimeEnum : WorkTimeEnum.values()) {
            if (workTimeEnum.getStartTime().equals(startTime) && workTimeEnum.getEndTime().equals(endTime)) {
                return workTimeEnum.getCode();
            }
        }
        return null;
    }

    /**
     * Gets work time by time.
     *
     * @param startTime the start time
     * @param endTime   the end time
     * @return the work time by time
     */
    public static Integer getWorkTimeByTime(LocalTime startTime, LocalTime endTime) {
        for (WorkTimeEnum workTimeEnum : WorkTimeEnum.values()) {
            if (workTimeEnum.getStartTime().equals(startTime) && workTimeEnum.getEndTime().equals(endTime)) {
                return workTimeEnum.getWorkTime();
            }
        }
        return null;
    }
}
