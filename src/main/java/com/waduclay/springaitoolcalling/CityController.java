package com.waduclay.springaitoolcalling;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author <a href="mailto:developer.wadu@gmail.com">Willdom Kahari</a>
 */
@RestController
public class CityController {
    private final ChatClient chatClient;
    private final WeatherService weatherService;

    public CityController(ChatClient.Builder chatClient, WeatherService weatherService) {
        this.chatClient = chatClient.build();
        this.weatherService = weatherService;
    }

    @GetMapping("/cities")
    public String cities(@RequestParam(value = "message") String message){
        SystemMessage systemMessage = new SystemMessage("You are a helpful AI assistant answering questions about cities.");
        UserMessage userMessage = new UserMessage(message);
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return chatClient.prompt(prompt)
                .tools(weatherService)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();

    }
}
