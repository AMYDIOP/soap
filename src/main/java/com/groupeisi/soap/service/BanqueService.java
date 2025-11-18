package com.groupeisi.soap.service;

import com.groupeisi.soap.model.Banque;
import com.groupeisi.soap.model.TransferModel;
import com.groupeisi.soap.model.PaymentModel;
import com.groupeisi.soap.repository.BanqueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BanqueService {

    private final BanqueRepository banqueRepository;

    public BanqueService(BanqueRepository banqueRepository) {
        this.banqueRepository = banqueRepository;
    }
    public Banque addClient(Long numeroTel, Long solde) {

        Banque banque = new Banque();
        banque.setNumeroTel(numeroTel);
        banque.setSolde(solde);

        return banqueRepository.save(banque);
    }


    public Long getSolde(Long tel) {

        Banque banque = banqueRepository.findByNumeroTel(tel);

        if (banque == null) {
            throw new RuntimeException("Client introuvable avec le numéro : " + tel);
        }

        return banque.getSolde();
    }

    @Transactional
    public TransferModel transfer(Long sender, Long receiver, Long amount) {

        Banque emetteur = banqueRepository.findByNumeroTel(sender);
        Banque recepteur = banqueRepository.findByNumeroTel(receiver);

        if (emetteur == null || recepteur == null) {
            throw new RuntimeException("Sender ou Receiver introuvable");
        }

        if (emetteur.getSolde() < amount) {
            throw new RuntimeException("Solde insuffisant chez l'émetteur");
        }

        emetteur.setSolde(emetteur.getSolde() - amount);
        recepteur.setSolde(recepteur.getSolde() + amount);

        banqueRepository.save(emetteur);
        banqueRepository.save(recepteur);

        // on retourne un modèle compatible avec TransferInfo
        TransferModel model = new TransferModel();
        model.setNumberSender(sender);
        model.setNumberReceive(receiver);
        model.setAmountSent(amount);

        return model;
    }

    @Transactional
    public PaymentModel payment(Long receiver, Long amount) {

        Banque recepteur = banqueRepository.findByNumeroTel(receiver);

        if (recepteur == null) {
            throw new RuntimeException("Receiver introuvable");
        }

        recepteur.setSolde(recepteur.getSolde() + amount);
        banqueRepository.save(recepteur);

        // modèle compatible avec PaymentInfo
        PaymentModel model = new PaymentModel();
        model.setNumberReceive(receiver);
        model.setAmountSent(amount);

        return model;
    }
}
