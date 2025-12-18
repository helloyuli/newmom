package com.cnatii.mom.hanger.ina.vo;

import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;


@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HangerQuery implements Serializable {

    private String carrier_code;
    private Position current_position;
    private Position destination_position;

}
