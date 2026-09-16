package com.suvika.studio.controller;

import com.suvika.studio.model.ContactForm;
import com.suvika.studio.model.PreBookingForm;
import com.suvika.studio.service.InquiryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/inquiry")
public class InquiryController {
    private final InquiryService inquiryService;
    public InquiryController(InquiryService inquiryService) { this.inquiryService = inquiryService; }

    @PostMapping("/contact")
    public ResponseEntity<?> submitContact(@Valid @RequestBody ContactForm contactForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) return ResponseEntity.badRequest().body(getValidationErrors(bindingResult));
        inquiryService.saveContact(contactForm);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Contact inquiry submitted successfully!");
        return ResponseEntity.ok(res);
    }

    @PostMapping("/pre-booking")
    public ResponseEntity<?> submitPreBooking(@Valid @RequestBody PreBookingForm preBookingForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) return ResponseEntity.badRequest().body(getValidationErrors(bindingResult));
        inquiryService.savePreBooking(preBookingForm);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Pre-booking request saved successfully!");
        return ResponseEntity.ok(res);
    }

    private Map<String, String> getValidationErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors().stream().collect(Collectors.toMap(FieldError::getField, e -> e.getDefaultMessage() != null ? e.getDefaultMessage() : "Invalid data", (e1, e2) -> e1));
    }
}
