package com.library.management.repository;

import com.library.management.model.Defaulter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DefaulterRepository extends JpaRepository<Defaulter, Integer> {
}
