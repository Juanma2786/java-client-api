package com.example.clientapi.repository;

import com.example.clientapi.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // podés agregar búsquedas por email, nombre, etc.
}
