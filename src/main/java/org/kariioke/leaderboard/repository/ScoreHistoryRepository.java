package org.kariioke.leaderboard.repository;

import org.kariioke.leaderboard.dto.LeaderboardEntry;
import org.kariioke.leaderboard.entity.ScoreHistory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ScoreHistoryRepository extends JpaRepository<ScoreHistory, Long> {

    @Query("""
        SELECT new org.kariioke.leaderboard.dto.LeaderboardEntry(u.username, MAX(sh.score))
        FROM ScoreHistory sh
        JOIN sh.user u
        GROUP BY u.username
        ORDER BY MAX(sh.score) DESC, u.username ASC
        """)
    List<LeaderboardEntry> findLeaderboard(Pageable pageable);

    @Query("""
        SELECT MAX(sh.score)
        FROM ScoreHistory sh
        WHERE sh.user.username = :username
        """)
    Integer findBestScoreByUsername(String username);
}
