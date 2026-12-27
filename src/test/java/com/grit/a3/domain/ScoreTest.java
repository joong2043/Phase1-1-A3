package com.grit.a3.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ScoreTest {

	@Test
	@DisplayName("팀이 득점하면 팀의 점수가 올라간다.")
	void scoreIncreaseWhenTeamScores() {
		// given
		Team team = new Team();

		// when
		team.addScore(2);

		// then
		assertThat(team.getScore()).isEqualTo(2);
	}
}
