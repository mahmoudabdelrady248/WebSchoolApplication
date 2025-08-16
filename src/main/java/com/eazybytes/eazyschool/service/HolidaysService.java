package com.eazybytes.eazyschool.service;

import com.eazybytes.eazyschool.model.Holiday;
import com.eazybytes.eazyschool.repository.HolidaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HolidaysService {
    private final HolidaysRepository holidaysRepository;
    @Autowired
    public HolidaysService(HolidaysRepository holidaysRepository){
        this.holidaysRepository = holidaysRepository;
    }

    public Iterable<Holiday> findAllHolidays() {
        return this.holidaysRepository.findAll();
    }
}
