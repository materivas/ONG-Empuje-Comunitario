package com.grpc_server.service;

import com.grpc_server.entity.Donation;
import com.grpc_server.entity.Inventory;
import com.grpc_server.exception.donation.DonationException;

import java.util.List;

public interface IDonationService {
    List<Donation> findAll();
    Donation save(Donation donation) throws DonationException;
    boolean existsByCategoryAndDescriptionAndMadeByOurselves(Inventory.Category category, String description, Boolean madeByOurselves);
    void updateStock(List<Donation> donations) throws DonationException;
    boolean existsByCategoryAndDescription(Inventory.Category category, String description);
    Donation findByCategoryAndDescription(Inventory.Category category, String description);
}
