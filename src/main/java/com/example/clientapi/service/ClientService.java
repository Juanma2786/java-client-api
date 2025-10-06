package com.example.clientapi.service;

import com.example.clientapi.exception.ResourceNotFoundException;
import com.example.clientapi.model.Client;
import com.example.clientapi.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public List<Client> listAll() {
        return repo.findAll();
    }

    public Client findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id " + id));
    }

    public Client create(Client client) {
        client.setId(null);
        return repo.save(client);
    }

    public Client update(Long id, Client updated) {
        Client existing = findById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Client existing = findById(id);
        repo.delete(existing);
    }
}
