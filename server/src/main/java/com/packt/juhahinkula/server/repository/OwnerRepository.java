package com.packt.juhahinkula.server.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.packt.juhahinkula.server.domain.Owner;

public interface OwnerRepository extends CrudRepository<Owner, Long> {
	Optional<Owner> findByLastName(String lastName);
}