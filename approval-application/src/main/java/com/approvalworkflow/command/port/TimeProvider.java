package com.approvalworkflow.port;

import java.time.Instant;

public interface TimeProvider {

    Instant currentTime();
}