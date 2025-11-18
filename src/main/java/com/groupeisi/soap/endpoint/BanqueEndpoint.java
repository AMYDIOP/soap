package com.groupeisi.soap.endpoint;

import com.groupeisi.soap.generated.*;
import com.groupeisi.soap.service.BanqueService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class BanqueEndpoint {

    private static final String NAMESPACE_URI = "http://www.groupeisi.com/banque";
    private final BanqueService banqueService;

    public BanqueEndpoint(BanqueService banqueService) {
        this.banqueService = banqueService;
    }

    // Ajout client
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addClientRequest")
    @ResponsePayload
    public ClientResponse addClient(@RequestPayload AddClientRequest request) {
        ClientInfo client = request.getClient();
        var saved = banqueService.addClient(client.getNumeroTel(), client.getSolde());

        ClientInfo cli = new ClientInfo();
        cli.setNumeroTel(saved.getNumeroTel());
        cli.setSolde(saved.getSolde());

        ServiceStatus status = new ServiceStatus();
        status.setStatus("SUCCESS");
        status.setMessage("Client ajouté avec succès");

        ClientResponse response = new ClientResponse();
        response.setClient(cli);
        response.setStatus(status);
        return response;
    }

    // Consultation solde
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public SoldeResponse getSolde(@RequestPayload GetSoldeRequest request) {
        Long solde = banqueService.getSolde(request.getTel());

        SoldeResponse response = new SoldeResponse();
        response.setSolde(solde);
        return response;
    }

    // Transfert d'argent
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addTransferRequest")
    @ResponsePayload
    public TransferResponse addTransfer(@RequestPayload AddTransferRequest request) {
        TransferInfo transfer = request.getTransfer();

        var trx = banqueService.transfer(
            transfer.getNumberSender(),
            transfer.getNumberReceive(),
            transfer.getAmountSent()
        );

        TransferInfo info = new TransferInfo();
        info.setNumberSender(trx.getNumberSender());
        info.setNumberReceive(trx.getNumberReceive());
        info.setAmountSent(trx.getAmountSent());

        ServiceStatus status = new ServiceStatus();
        status.setStatus("SUCCESS");
        status.setMessage("Transfert effectué avec succès");

        TransferResponse response = new TransferResponse();
        response.setTransfer(info);
        response.setStatus(status);
        return response;
    }

    // Paiement
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addPaymentRequest")
    @ResponsePayload
    public PaymentResponse addPayment(@RequestPayload AddPaymentRequest request) {
        PaymentInfo payment = request.getPayment();

        var pay = banqueService.payment(
            payment.getNumberReceive(),
            payment.getAmountSent()
        );

        PaymentInfo info = new PaymentInfo();
        info.setNumberReceive(pay.getNumberReceive());
        info.setAmountSent(pay.getAmountSent());

        ServiceStatus status = new ServiceStatus();
        status.setStatus("SUCCESS");
        status.setMessage("Paiement effectué avec succès");

        PaymentResponse response = new PaymentResponse();
        response.setPayment(info);
        response.setStatus(status);
        return response;
    }
}
