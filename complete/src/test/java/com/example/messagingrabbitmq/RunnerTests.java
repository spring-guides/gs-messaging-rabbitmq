package com.example.messagingrabbitmq;

import java.util.concurrent.CountDownLatch;

import org.junit.jupiter.api.Test;

import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.assertj.core.api.Assertions.assertThatIllegalStateException;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RunnerTests {

	private final RabbitTemplate template = mock(RabbitTemplate.class);

	@Test
	void returnsWhenTheMessageIsReceived() throws Exception {
		Receiver receiver = new Receiver();
		receiver.receiveMessage("Hello from RabbitMQ!");
		new Runner(receiver, template).run();
	}

	@Test
	void reportsTimeoutWhenNoMessageIsReceived() {
		Receiver receiver = mock(Receiver.class);
		// A mocked timed await returns false without waiting ten seconds.
		when(receiver.getLatch()).thenReturn(mock(CountDownLatch.class));
		assertThatIllegalStateException().isThrownBy(() -> new Runner(receiver, template).run())
				.withMessageContaining("10 seconds");
	}

}
