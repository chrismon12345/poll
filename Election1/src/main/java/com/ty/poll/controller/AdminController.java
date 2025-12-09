package com.ty.poll.controller;

import com.ty.poll.model.Candidate;
import com.ty.poll.repository.CandidateRepository;
import com.ty.poll.repository.VoteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class AdminController {

    private final CandidateRepository candidateRepository;
    private final VoteRepository voteRepository;

    public AdminController(CandidateRepository candidateRepository, VoteRepository voteRepository) {
        this.candidateRepository = candidateRepository;
        this.voteRepository = voteRepository;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        List<Candidate> candidates = candidateRepository.findAll();
        var results = candidates.stream()
                .map(c -> new Object[]{c, voteRepository.countByCandidate(c)})
                .collect(Collectors.toList());
        model.addAttribute("results", results);
        return "admin-dashboard";
    }
}
