package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.report.client.AppProductOrderClient;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.List;

public class AppProductOrderFallback implements AppProductOrderClient {
    @Override
    public Boolean queryDayProductionListNew(AppProductOrderQueryDto queryVo) {
        return false;
    }
}
