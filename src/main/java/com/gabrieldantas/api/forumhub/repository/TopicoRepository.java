package com.gabrieldantas.api.forumhub.repository;

import com.gabrieldantas.api.forumhub.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TopicoRepository extends JpaRepository<Topico, Long> {

}
