package com.edge.demo.unit;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface UnitRepository extends CrudRepository<Unit, Long> {

    List<Unit> findByShort_name(String short_name);

    List<Unit> findBylong_name(String long_name);

    Unit findById(long id);

    List<Unit> retrieveAllUnits();

}