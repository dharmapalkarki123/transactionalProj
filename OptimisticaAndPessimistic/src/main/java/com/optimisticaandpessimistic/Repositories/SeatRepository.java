package com.optimisticaandpessimistic.Repositories;

import com.optimisticaandpessimistic.Entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat,Long> {

}
