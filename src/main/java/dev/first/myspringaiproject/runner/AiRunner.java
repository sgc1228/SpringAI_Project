package dev.first.myspringaiproject.runner;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AiRunner implements CommandLineRunner {
    private final ChatClient chatClient;

    public AiRunner(ChatClient.Builder builder) {  // Builder는 자동구성으로 주입
        this.chatClient = builder.build();
    }

    @Override
    public void run(String... args) {
        String answer = chatClient.prompt()
                .user("Spring AI를 한 문장으로 소개해줘")
                .call()
                .content();
        System.out.println(answer);
    }
}
