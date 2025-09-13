package org.spring.springprojectloan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoantransactionRemote extends JpaRepository<Loantransaction,Integer> {
    List<Loantransaction> findAllByLoanamountBetween(double start, double end);
    List<Loantransaction> findAllByLoantype(String type);
}
