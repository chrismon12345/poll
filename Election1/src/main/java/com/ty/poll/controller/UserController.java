package com.ty.poll.controller;

import com.ty.poll.model.Candidate;
import com.ty.poll.model.User;
import com.ty.poll.model.Vote;
import com.ty.poll.repository.CandidateRepository;
import com.ty.poll.repository.UserRepository;
import com.ty.poll.repository.VoteRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class UserController {

    private final CandidateRepository candidateRepository;
    private final UserRepository userRepository;
    private final VoteRepository voteRepository;

    public UserController(CandidateRepository candidateRepository, UserRepository userRepository, VoteRepository voteRepository) {
        this.candidateRepository = candidateRepository;
        this.userRepository = userRepository;
        this.voteRepository = voteRepository;
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model, Authentication auth) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        List<Candidate> candidates = candidateRepository.findAll();
        model.addAttribute("user", user);
        model.addAttribute("candidates", candidates);
        return "user-dashboard";
    }

    @PostMapping("/user/vote/{candidateId}")
    public String vote(@PathVariable Long candidateId, Authentication auth, Model model) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        if (user.isVoted()) {
            return "redirect:/user/dashboard?alreadyVoted=true";
        }
        Candidate candidate = candidateRepository.findById(candidateId).orElseThrow();
        Vote vote = new Vote();
        vote.setVoter(user);
        vote.setCandidate(candidate);
        voteRepository.save(vote);
        user.setVoted(true);
        userRepository.save(user);
        return "redirect:/user/dashboard?voted=true";
    }
}
