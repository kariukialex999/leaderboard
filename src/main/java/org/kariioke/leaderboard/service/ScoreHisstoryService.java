package org.kariioke.leaderboard.service;

import org.kariioke.leaderboard.dto.LeaderboardEntry;
import org.kariioke.leaderboard.entity.ScoreHistory;
import org.kariioke.leaderboard.entity.User;
import org.kariioke.leaderboard.exception.InvalidScoreException;
import org.kariioke.leaderboard.exception.UserNotFoundException;
import org.kariioke.leaderboard.repository.ScoreHistoryRepository;
import org.kariioke.leaderboard.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreHisstoryService {

    private final ScoreHistoryRepository scoreHistoryRepository;
    private final UserRepository userRepository;

    public ScoreHisstoryService(ScoreHistoryRepository scoreHistoryRepository, UserRepository userRepository) {
        this.scoreHistoryRepository = scoreHistoryRepository;
        this.userRepository = userRepository;
    }

    public LeaderboardEntry submitScore(String username, int score) {
        if (score < 0) {
            throw new InvalidScoreException("Score must be >= 0");
        }

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        scoreHistoryRepository.save(new ScoreHistory(user, score));
        int bestScore = getBestScore(username);
        return new LeaderboardEntry(username, bestScore);
    }

    public List<LeaderboardEntry> getLeaderboard(int limit) {
        int safeLimit = Math.max(1, limit);
        return scoreHistoryRepository.findLeaderboard(PageRequest.of(0, safeLimit));
    }

    public int getBestScore(String username) {
        Integer best = scoreHistoryRepository.findBestScoreByUsername(username);
        return best == null ? 0 : best;
    }
}
