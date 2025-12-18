package com.cnatii.mom.hanger.ina.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HangerLocation {

    private String  carrier_code;
    private String  site;
    private String  line_code;
    private String  station_code;
    private String  infeed_code;
    private Boolean  permission_in;

}
