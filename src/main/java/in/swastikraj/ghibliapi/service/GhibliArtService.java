package in.swastikraj.ghibliapi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.swastikraj.ghibliapi.client.StatibilityAIClient;
import in.swastikraj.ghibliapi.dto.TextToImageRequest;

@Service
public class GhibliArtService {

    private final StatibilityAIClient statibilityAIClient;
    private final String apiKey;

    public GhibliArtService(StatibilityAIClient statibilityAIClient, 
                            @Value("${stability.api.key}") String apiKey) {
        this.statibilityAIClient = statibilityAIClient;
        this.apiKey = apiKey;
    }

    public byte[] createGhibliArt(MultipartFile image, String prompt) {
        String finalPrompt = prompt + 
            " in the beautiful, detailed anime style of studio ghibli";
        String engineId = "stable-diffusion-v1-6"; 
        String stylePreset = "anime"; 

        return statibilityAIClient.generateImageFromImage(
            "Bearer " + apiKey,
            engineId,
            image,
            finalPrompt,
            stylePreset
        );
    }

    public byte[] createGhibliArtFromText(String prompt, String style) {
        String finalPrompt = prompt + 
            " in the art style of Studio Ghibli, vibrant colors, detailed background, whimsical, fantasy";
        String engineId = "stable-diffusion-v1-6"; 
        String stylePreset = style.equals("general") ? "anime" : style.replace("_", "-");

        TextToImageRequest request = new TextToImageRequest(finalPrompt, stylePreset);

        return statibilityAIClient.generateImageFromText(
            "Bearer " + apiKey,
            engineId,
            request
        );
    }
}

