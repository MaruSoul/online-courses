package ua.opnu.labwork4.module.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork4.module.model.Module;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
}
