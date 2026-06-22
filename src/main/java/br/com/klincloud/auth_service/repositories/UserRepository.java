package br.com.klincloud.auth_service.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.klincloud.auth_service.models.UserModel;

@Repository
public interface UserRepository extends JpaRepository<UserModel, UUID>{
    public Optional<UserModel> findById(UUID id);
    public Optional<UserModel> findByUsername(String username);
    public List<UserModel> findAll();

}
