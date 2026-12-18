package com.empujecomunitario.service;

import com.empujecomunitario.entity.Donation;

import java.util.List;

public interface IDonationService {
    List<Donation> findAll();
}