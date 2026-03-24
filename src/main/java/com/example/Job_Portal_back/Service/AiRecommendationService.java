package com.example.Job_Portal_back.Service;

import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Entity.User;
import com.example.Job_Portal_back.Repo.JobRepository;
import com.example.Job_Portal_back.Repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import java.util.stream.Collectors;

import com.theokanning.openai.OpenAiService;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;

@Service
@RequiredArgsConstructor
public class AiRecommendationService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    @Value("${openai.api.key}")
    private String openaiApiKey;

    public List<Job> getAiRecommendations(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Job> allJobs = jobRepository.findAll();

        OpenAiService service = new OpenAiService(openaiApiKey);

        return allJobs.stream()
                .filter(job -> isJobRecommended(service, user, job))
                .collect(Collectors.toList());
    }

    private boolean isJobRecommended(OpenAiService service, User user, Job job) {
        // Prepare prompt
        String prompt = String.format(
                "User has skills: %s\nJob title: %s\nJob description: %s\nShould this job be recommended to the user? Answer YES or NO.",
                user.getSkills(), job.getTitle(), job.getDescription()
        );

        ChatMessage message = new ChatMessage("user", prompt);

        ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model("gpt-3.5-turbo")
                .messages(List.of(message))
                .temperature(0.0)
                .maxTokens(5)
                .build();

        String response = service.createChatCompletion(request)
                .getChoices().get(0).getMessage().getContent().trim();

        return response.equalsIgnoreCase("YES");
    }
}
