package com.cnatii.mom.third.thirdparty.sap.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class SapGetItemResult<T> {
    private List<T> item;
}
