package com.futureretail.dto.event;

public record LoginEvent(Long userId, String username, String ip, String userAgent) {

}
