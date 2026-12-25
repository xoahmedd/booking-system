package com.xopoirier.booking_system.shared;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

public abstract class BaseService<T, ID> {
    private final BaseRepo<T, ID> baseRepo;
    public BaseService(BaseRepo<T, ID> baseRepo) {
        this.baseRepo=baseRepo;
    }

    public List<T> getAll(){
        return baseRepo.findAll();
    }

    public Optional<T> getById(ID id){
        return baseRepo.findById(id);
    }

    @Transactional
    public T save(T entity){
        return baseRepo.save(entity);
    }

    @Transactional
    public void delete(T entity){
        baseRepo.delete(entity);
    }

    @Transactional
    public void deleteById(ID id){
        baseRepo.deleteById(id);
    }


}
