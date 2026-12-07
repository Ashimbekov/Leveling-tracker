package com.nurdaulet.leveling.Controller;

import java.time.LocalDateTime;

public record PingResponse(
    String status,
    LocalDateTime time
) {}