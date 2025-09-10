package com.example.amigocode.controller;

import com.example.amigocode.model.DocumentLink;
import com.example.amigocode.service.DocumentLinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/links")
@CrossOrigin(origins = "http://127.0.0.1:5500")  // Update this if frontend is hosted elsewhere
public class DocumentLinkController {

    @Autowired
    private DocumentLinkService service;

    // ✅ 1. Save or Update Link
    @PostMapping("/save")
    public ResponseEntity<?> saveLink(@RequestBody DocumentLink link) {
        Optional<DocumentLink> existing = service.getLinks(link.getSemester(), link.getSubject(), link.getUnit());

        if (existing.isPresent()) {
            DocumentLink existingLink = existing.get();
            existingLink.setDriveLink(link.getDriveLink());
            return ResponseEntity.ok(service.saveLink(existingLink));  // Update
        } else {
            return ResponseEntity.ok(service.saveLink(link));  // New insert
        }
    }

    // ✅ 2. Get specific link (optional)
    @GetMapping("/get")
    public ResponseEntity<?> getLinks(
            @RequestParam String semester,
            @RequestParam String subject,
            @RequestParam String unit) {
        Optional<DocumentLink> result = service.getLinks(semester, subject, unit);
        return result.isPresent()
                ? ResponseEntity.ok(result.get())
                : ResponseEntity.notFound().build();
    }

    // ✅ 3. Delete using semester + subject + unit
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteLink(@RequestBody DocumentLink link) {
        Optional<DocumentLink> existing = service.getLinks(link.getSemester(), link.getSubject(), link.getUnit());
        if (existing.isPresent()) {
            boolean deleted = service.deleteLink(existing.get().getId());
            return deleted
                    ? ResponseEntity.ok("Deleted successfully")
                    : ResponseEntity.status(500).body("Failed to delete");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ 4. Get all links
    @GetMapping("/all")
    public List<DocumentLink> getAllLinks() {
        return service.getAllLinks();
    }
}
