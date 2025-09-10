package com.example.amigocode.service;

import com.example.amigocode.model.DocumentLink;
import com.example.amigocode.repository.DocumentLinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentLinkService {

    @Autowired
    private DocumentLinkRepository repository;

    // Save or update link
    public DocumentLink saveLink(DocumentLink link) {
        return repository.save(link);
    }

    // Get links by semester, subject, and unit
    public Optional<DocumentLink> getLinks(String semester, String subject, String unit) {
        return repository.findFirstBySemesterAndSubjectAndUnit(semester, subject, unit);
    }
    public boolean deleteLink(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
    // Delete a specific link by ID (manager only)


    // Get all links (optional, for admin)
    public List<DocumentLink> getAllLinks() {
        return repository.findAll();
    }
}
