package org.spring.springprojectloan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoantransactionService {
    @Autowired
    private LoantransactionRemote remote;
    public Loantransaction implementSave(Loantransaction loan){
        return remote.save(loan);
    }
    public List<Loantransaction> implementFindAll(){
        return remote.findAll();
    }
    public Optional<Loantransaction> implementFindById(int id){
        return remote.findById(id);
    }
    public void implementDeleteById(int id) {
        remote.deleteById(id);
    }
    public List<Loantransaction> implementFindAllByLoanamountBetween(double start, double end){
        return remote.findAllByLoanamountBetween(start, end);
    }

    public List<Loantransaction> getAll() {
        return remote.findAll();

    }


    public List<Loantransaction> implementFindAllByLoantype(String type) {
        return remote.findAllByLoantype(type);
    }
}
