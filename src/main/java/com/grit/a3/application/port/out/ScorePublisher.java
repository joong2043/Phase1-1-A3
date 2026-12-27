package com.grit.a3.application.port.out;

public interface ScorePublisher {

	void publish(long teamId, int score);
}
