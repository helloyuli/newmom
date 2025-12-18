package com.cnatii.mom.hanger.ina.vo;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Builder
@Data
public class InaStationInfo implements Serializable {

    private String site;
    private String line_code;
    private String station_code;
    private Integer station_type;
    private Integer station_state;
    private String station_type_name;
    private String station_status_name;

}
