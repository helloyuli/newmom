package com.cnatii.mom.product.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class ProductionRefreshEvent extends ApplicationEvent {

    private final List<String> productionNumberList;

    public ProductionRefreshEvent(Object source, List<String> productionNumberList) {
        super(source);
        this.productionNumberList = productionNumberList;
    }
}