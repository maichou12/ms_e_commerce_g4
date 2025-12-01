package isi.com.compte_service.repository;

import isi.com.compte_service.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;
public interface CompteRepository extends JpaRepository<Compte, Long> {
    Optional<Compte> findByNumCompte(UUID numCompte);
}
