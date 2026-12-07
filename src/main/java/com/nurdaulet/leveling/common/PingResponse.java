package com.nurdaulet.leveling.common;

import java.time.LocalDateTime;

public record PingResponse(
    String status,
    LocalDateTime time
) {}