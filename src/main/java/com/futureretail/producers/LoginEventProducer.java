package com.futureretail.producers;

import com.futureretail.dto.event.LoginEvent;

public interface LoginEventProducer {

    public void send(LoginEvent event);
}
