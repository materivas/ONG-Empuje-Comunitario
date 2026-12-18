package com.empujecomunitario.serviceImpl;

import com.empujecomunitario.entity.Donation;
import com.empujecomunitario.repository.IDonationRepository;
import com.empujecomunitario.service.IDonationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationService implements IDonationService {
    private final IDonationRepository donationRepository;

    public DonationService(IDonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    @Override
    public List<Donation> findAll() {
        return donationRepository.findAll();
    }
}