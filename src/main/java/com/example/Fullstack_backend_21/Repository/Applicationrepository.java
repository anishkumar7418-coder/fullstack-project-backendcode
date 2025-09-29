package com.example.Fullstack_backend_21.Repository;

import com.example.Fullstack_backend_21.Model.Applicationtable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Applicationrepository extends JpaRepository<Applicationtable,Integer> {
}
