package org.kariioke.leaderboard.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.kariioke.leaderboard.dto.LeaderboardEntry;
import org.kariioke.leaderboard.dto.ScoreRequest;
import org.kariioke.leaderboard.service.ScoreHisstoryService;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Validated
public class UserController {

    private final ScoreHisstoryService scoreHisstoryService;

    public UserController(ScoreHisstoryService scoreHisstoryService) {
        this.scoreHisstoryService = scoreHisstoryService;
    }

    @PostMapping(value = "/user/score", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public LeaderboardEntry submitScore(@Valid @RequestBody ScoreRequest scoreRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return scoreHisstoryService.submitScore(username, scoreRequest.getScore());
    }

    @GetMapping(value = "/leaderboard", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<LeaderboardEntry> leaderboard(@RequestParam(defaultValue = "10") @Min(1) int limit) {
        return scoreHisstoryService.getLeaderboard(limit);
    }
}
