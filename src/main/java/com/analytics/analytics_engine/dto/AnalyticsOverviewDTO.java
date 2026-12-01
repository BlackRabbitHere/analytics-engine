package com.analytics.analytics_engine.dto;

import com.analytics.analytics_engine.model.UserActivity;

import java.time.LocalDate;
import java.util.Map;

public record AnalyticsOverviewDTO(
        LocalDate from,
        LocalDate to,
        Map<UserActivity.EventType, Long> counts
) {}