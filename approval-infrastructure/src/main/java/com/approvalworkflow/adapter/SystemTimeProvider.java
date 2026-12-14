package com.approvalworkflow.adapter;

import com.approvalworkflow.port.TimeProvider;
import java.time.Instant;

public class SystemTimeProvider implements TimeProvider {

    @Override
    public Instant currentTime() {
        return Instant.now();
    }
}