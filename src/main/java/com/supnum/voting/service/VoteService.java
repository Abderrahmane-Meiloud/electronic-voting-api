package com.supnum.voting.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.supnum.voting.dto.CreateVoteRequest;
import com.supnum.voting.dto.VoteMessageResponse;
import com.supnum.voting.dto.VoteResponse;
import com.supnum.voting.entity.Candidate;
import com.supnum.voting.entity.Election;
import com.supnum.voting.entity.User;
import com.supnum.voting.entity.Vote;
import com.supnum.voting.enums.Role;
import com.supnum.voting.exception.CandidateNotFoundException;
import com.supnum.voting.exception.ElectionNotFoundException;
import com.supnum.voting.exception.InvalidVoteException;
import com.supnum.voting.exception.UserNotFoundException;
import com.supnum.voting.exception.VoteAlreadyExistsException;
import com.supnum.voting.repository.CandidateRepository;
import com.supnum.voting.repository.ElectionRepository;
import com.supnum.voting.repository.UserRepository;
import com.supnum.voting.repository.VoteRepository;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final UserRepository userRepository;
    private final ElectionRepository electionRepository;
    private final CandidateRepository candidateRepository;

    public VoteService(
            VoteRepository voteRepository,
            UserRepository userRepository,
            ElectionRepository electionRepository,
            CandidateRepository candidateRepository) {
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
        this.electionRepository = electionRepository;
        this.candidateRepository = candidateRepository;
    }

    public VoteMessageResponse submitVote(CreateVoteRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException(request.getUserId()));
        Election election = electionRepository.findById(request.getElectionId())
                .orElseThrow(() -> new ElectionNotFoundException(request.getElectionId()));
        Candidate candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new CandidateNotFoundException(request.getCandidateId()));

        validateVote(user, election, candidate);

        Vote vote = new Vote();
        vote.setUser(user);
        vote.setElection(election);
        vote.setCandidate(candidate);
        voteRepository.save(vote);

        return new VoteMessageResponse(
                "Vote submitted successfully",
                user.getId(),
                election.getId(),
                candidate.getId());
    }

    public List<VoteResponse> getAllVotes() {
        return voteRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<VoteResponse> getVotesByElection(Long electionId) {
        if (!electionRepository.existsById(electionId)) {
            throw new ElectionNotFoundException(electionId);
        }

        return voteRepository.findByElectionId(electionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private void validateVote(User user, Election election, Candidate candidate) {
        if (!candidate.getElection().getId().equals(election.getId())) {
            throw new InvalidVoteException("Candidate does not belong to the selected election");
        }

        if (!election.isActive()) {
            throw new InvalidVoteException("Election is not active");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(election.getStartDate()) || now.isAfter(election.getEndDate())) {
            throw new InvalidVoteException("Voting is not allowed outside the election period");
        }

        if (user.getRole() != Role.VOTER) {
            throw new InvalidVoteException("Only voters can vote");
        }

        if (voteRepository.existsByUserIdAndElectionId(user.getId(), election.getId())) {
            throw new VoteAlreadyExistsException(user.getId(), election.getId());
        }
    }

    private VoteResponse toResponse(Vote vote) {
        User user = vote.getUser();
        Election election = vote.getElection();
        Candidate candidate = vote.getCandidate();

        return new VoteResponse(
                vote.getId(),
                user.getId(),
                user.getFullName(),
                election.getId(),
                election.getTitle(),
                candidate.getId(),
                candidate.getFullName(),
                vote.getVotedAt());
    }
}
