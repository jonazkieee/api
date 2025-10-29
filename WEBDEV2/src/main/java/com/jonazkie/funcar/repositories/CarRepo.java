package com.jonazkie.funcar.repositories;

import com.jonazkie.funcar.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepo extends JpaRepository<Car, Integer> {
}
