package com.example.amigocode.repository;

import com.example.amigocode.model.DocumentLink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DocumentLinkRepository extends JpaRepository<DocumentLink, Long> {


    Optional<DocumentLink> findFirstBySemesterAndSubjectAndUnit(String semester, String subject, String unit);
}
