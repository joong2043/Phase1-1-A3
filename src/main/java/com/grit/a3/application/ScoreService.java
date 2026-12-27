package com.grit.a3.application;

import com.grit.a3.application.port.out.ScorePublisher;
import com.grit.a3.application.port.out.TeamRepository;

public class ScoreService {

	private final TeamRepository teamRepository;
	private final ScorePublisher scorePublisher;

	public ScoreService(TeamRepository teamRepository, ScorePublisher scorePublisher) {
		this.teamRepository = teamRepository;
		this.scorePublisher = scorePublisher;
	}

	public void score(long teamId, int points) {
	}
}
