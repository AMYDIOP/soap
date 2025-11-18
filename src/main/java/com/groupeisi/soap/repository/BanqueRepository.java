package com.groupeisi.soap.repository;

import com.groupeisi.soap.model.Banque;
import org.springframework.data.jpa.repository.JpaRepository;



public interface BanqueRepository extends JpaRepository<Banque, Long> {

    Banque findByNumeroTel(Long numeroTel);
}
