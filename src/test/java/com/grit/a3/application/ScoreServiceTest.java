package com.grit.a3.application;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.grit.a3.application.port.out.ScorePublisher;
import com.grit.a3.application.port.out.TeamRepository;
import com.grit.a3.domain.Team;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ScoreServiceTest {

	@Test
	@DisplayName("3점인 팀이 2점을 득점하면 바뀐 점수 5점을 알린다.")
	void publishesChangedScoreWhenTeamScores() {
		// given
		// 점수 계산은 검증 대상이라 Team은 진짜 객체를 쓴다
		Team team = new Team();
		team.addScore(3);

		// Stub: 3점인 팀이 조회되는 상황을 만든다
		TeamRepository teamRepository = mock(TeamRepository.class);
		when(teamRepository.findById(1L)).thenReturn(team);

		ScorePublisher scorePublisher = mock(ScorePublisher.class);
		ScoreService scoreService = new ScoreService(teamRepository, scorePublisher);

		// when
		scoreService.score(1L, 2);

		// then
		// Mock: 알림은 반환값이 없어서 호출됐는지로 확인한다
		verify(scorePublisher).publish(1L, 5);
	}
}
