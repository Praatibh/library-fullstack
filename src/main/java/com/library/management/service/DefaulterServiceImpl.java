package com.library.management.service;

import com.library.management.model.Defaulter;
import com.library.management.model.IssuedBook;
import com.library.management.repository.DefaulterRepository;
import com.library.management.repository.IssuedBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DefaulterServiceImpl implements DefaulterService {

    @Autowired
    private IssuedBookRepository issuedBookRepository;

    @Autowired
    private DefaulterRepository defaulterRepository;

    @Override
    public List<Defaulter> getDefaulters() {
        defaulterRepository.deleteAll();
        List<IssuedBook> overdueBooks = issuedBookRepository.findAll().stream()
                .filter(ib -> ib.getReturn_date() == null && ib.getDue_date().before(Timestamp.from(Instant.now())))
                .collect(Collectors.toList());

        for (IssuedBook issuedBook : overdueBooks) {
            Defaulter defaulter = new Defaulter();
            defaulter.setStudent(issuedBook.getStudent());
            defaulter.setBook(issuedBook.getBook());
            long daysOverdue = ChronoUnit.DAYS.between(issuedBook.getDue_date().toInstant(), Instant.now());
            defaulter.setDues_amount(new BigDecimal(daysOverdue * 5));
            defaulterRepository.save(defaulter);
        }
        return defaulterRepository.findAll();
    }
}
