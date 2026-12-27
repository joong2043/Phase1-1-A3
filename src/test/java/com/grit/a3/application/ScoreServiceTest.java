package com.grit.a3.application;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.grit.a3.application.port.out.ScorePublisher;
import com.grit.a3.application.port.out.TeamRepository;
import com.grit.a3.domain.Team;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ScoreServiceTest {

	private static final long TEAM_ID = 1L;

	@Mock
	private TeamRepository teamRepository;

	@Mock
	private ScorePublisher scorePublisher;

	@InjectMocks
	private ScoreService scoreService;

	@BeforeEach
	void setUpTeamWithThreePoints() {
		// 점수 계산은 검증 대상이라 Team은 진짜 객체를 쓴다
		Team team = new Team();
		team.addScore(3);

		// Stub: 3점인 팀이 조회되는 상황을 만든다
		when(teamRepository.findById(TEAM_ID)).thenReturn(team);
	}

	@Test
	@DisplayName("3점인 팀이 2점을 득점하면 바뀐 점수 5점을 알린다.")
	void publishesChangedScoreWhenTeamScores() {
		// when
		scoreService.score(TEAM_ID, 2);

		// then
		// Mock: 알림은 반환값이 없어서 호출됐는지로 확인한다
		verify(scorePublisher).publish(TEAM_ID, 5);
	}

	@Test
	@DisplayName("0점을 득점하면 예외가 발생하고 알리지 않는다.")
	void doesNotPublishWhenPointsIsZero() {
		// when & then
		assertThatThrownBy(() -> scoreService.score(TEAM_ID, 0))
				.isInstanceOf(IllegalArgumentException.class);
		verify(scorePublisher, never()).publish(anyLong(), anyInt());
	}
}
