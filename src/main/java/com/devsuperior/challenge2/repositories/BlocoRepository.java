package com.devsuperior.challenge2.repositories;

import com.devsuperior.challenge2.entities.Bloco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlocoRepository extends JpaRepository<Bloco, Long> {

}
