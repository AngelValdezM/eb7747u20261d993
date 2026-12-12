package com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u20261d993.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20261d993.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.assemblers.MaterialSiloPersistenceAssembler;
import com.bulkflow.supply.platform.u20261d993.supply.infrastructure.persistence.jpa.repositories.MaterialSiloPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MaterialSiloRepositoryImpl implements MaterialSiloRepository {

    private final MaterialSiloPersistenceRepository persistenceRepository;

    public MaterialSiloRepositoryImpl(MaterialSiloPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return persistenceRepository.findById(id).map(MaterialSiloPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<MaterialSilo> findAll() {
        return persistenceRepository.findAll().stream()
                .map(MaterialSiloPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public MaterialSilo save(MaterialSilo materialSilo) {
        // No findById here: the entity carries the version read at the start of the request
        var saved = persistenceRepository.save(MaterialSiloPersistenceAssembler.toPersistenceFromDomain(materialSilo));
        return MaterialSiloPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsAny() {
        return persistenceRepository.count() > 0;
    }
}
