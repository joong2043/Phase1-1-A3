package com.grit.a3.application.port.out;

import com.grit.a3.domain.Team;

public interface TeamRepository {

	Team findById(long teamId);
}
