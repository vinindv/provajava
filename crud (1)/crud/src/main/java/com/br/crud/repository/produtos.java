package com.br.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface produtos extends JpaRepository<produtos, Long> {
}
