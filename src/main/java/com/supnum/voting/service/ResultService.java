package com.supnum.voting.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.supnum.voting.dto.CandidateResultResponse;
import com.supnum.voting.dto.ElectionResultsResponse;
import com.supnum.voting.dto.WinnerResponse;
import com.supnum.voting.entity.Candidate;
import com.supnum.voting.entity.Election;
import com.supnum.voting.exception.ElectionNotFoundException;
import com.supnum.voting.repository.CandidateRepository;
import com.supnum.voting.repository.ElectionRepository;
import com.supnum.voting.repository.VoteRepository;

@Service
public class ResultService {

    private final ElectionRepository electionRepository;
    private final CandidateRepository candidateRepository;
    private final VoteRepository voteRepository;

    public ResultService(
            ElectionRepository electionRepository,
            CandidateRepository candidateRepository,
            VoteRepository voteRepository) {
        this.electionRepository = electionRepository;
        this.candidateRepository = candidateRepository;
        this.voteRepository = voteRepository;
    }

    public ElectionResultsResponse getElectionResults(Long electionId) {
        Election election = getElection(electionId);
        long totalVotes = voteRepository.countByElectionId(electionId);

        List<CandidateResultResponse> results = candidateRepository.findByElectionId(electionId)
                .stream()
                .map(candidate -> toCandidateResult(candidate, electionId, totalVotes))
                .toList();

        return new ElectionResultsResponse(
                election.getId(),
                election.getTitle(),
                totalVotes,
                results);
    }

    public WinnerResponse getElectionWinner(Long electionId) {
        getElection(electionId);
        long totalVotes = voteRepository.countByElectionId(electionId);

        if (totalVotes == 0) {
            return new WinnerResponse(electionId, null, null, 0, "No votes yet");
        }

        List<CandidateResultResponse> results = getElectionResults(electionId).getResults();
        long maxVotes = results.stream()
                .mapToLong(CandidateResultResponse::getVotes)
                .max()
                .orElse(0);

        List<CandidateResultResponse> winners = results.stream()
                .filter(result -> result.getVotes() == maxVotes)
                .toList();

        if (winners.size() > 1) {
            return new WinnerResponse(electionId, null, null, maxVotes, "There is a tie");
        }

        CandidateResultResponse winner = winners.get(0);
        return new WinnerResponse(
                electionId,
                winner.getCandidateId(),
                winner.getCandidateName(),
                winner.getVotes(),
                "Winner found");
    }

    private Election getElection(Long electionId) {
        return electionRepository.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException(electionId));
    }

    private CandidateResultResponse toCandidateResult(Candidate candidate, Long electionId, long totalVotes) {
        long candidateVotes = voteRepository.countByCandidateIdAndElectionId(candidate.getId(), electionId);
        double percentage = totalVotes == 0 ? 0.0 : candidateVotes * 100.0 / totalVotes;

        return new CandidateResultResponse(
                candidate.getId(),
                candidate.getFullName(),
                candidateVotes,
                percentage);
    }
}
