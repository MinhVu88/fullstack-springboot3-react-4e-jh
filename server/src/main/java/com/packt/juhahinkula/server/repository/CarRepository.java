package com.packt.juhahinkula.server.repository;

import org.springframework.data.repository.CrudRepository;

import com.packt.juhahinkula.server.domain.Car;

public interface CarRepository extends CrudRepository<Car, Long> {}