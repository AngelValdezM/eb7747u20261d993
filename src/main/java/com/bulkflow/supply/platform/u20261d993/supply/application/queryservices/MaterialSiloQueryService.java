package com.bulkflow.supply.platform.u20261d993.supply.application.queryservices;

import com.bulkflow.supply.platform.u20261d993.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;

public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}
