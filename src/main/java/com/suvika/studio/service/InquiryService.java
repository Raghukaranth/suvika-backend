package com.suvika.studio.service;

import com.suvika.studio.model.ContactForm;
import com.suvika.studio.model.PreBookingForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class InquiryService {
    private static final Logger log = LoggerFactory.getLogger(InquiryService.class);
    private final List<ContactForm> contactSubmissions = new ArrayList<>();
    private final List<PreBookingForm> preBookingSubmissions = new ArrayList<>();

    public void saveContact(ContactForm contactForm) {
        contactSubmissions.add(contactForm);
        log.info("Received contact form submission from {} ({})", contactForm.getName(), contactForm.getEmail());
    }

    public void savePreBooking(PreBookingForm preBookingForm) {
        preBookingSubmissions.add(preBookingForm);
        log.info("Received pre-booking request for {} from {}", preBookingForm.getProductCode(), preBookingForm.getEmail());
    }
}
