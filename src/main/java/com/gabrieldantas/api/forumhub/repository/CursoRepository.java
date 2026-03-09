package com.gabrieldantas.api.forumhub.repository;

import com.gabrieldantas.api.forumhub.domain.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
