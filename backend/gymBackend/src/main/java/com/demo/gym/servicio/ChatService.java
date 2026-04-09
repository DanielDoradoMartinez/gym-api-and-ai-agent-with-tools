package com.demo.gym.servicio;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.demo.gym.dto.ChatRequestDTO;
import com.demo.gym.dto.ChatResponseDTO;

@Service
public class ChatService {

   @Value("${chat.api.url:https://epistolic-belkis-epistemic.ngrok-free.dev/run}")
    private String chatApiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String enviarMensaje(String mensaje) {
        ChatRequestDTO request = new ChatRequestDTO(mensaje);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ChatRequestDTO> entity = new HttpEntity<>(request, headers);

        ResponseEntity<ChatResponseDTO> response = restTemplate.exchange(
                chatApiUrl,
                HttpMethod.POST,
                entity,
                ChatResponseDTO.class
        );

        if (response.getBody() == null || response.getBody().getResponse() == null) {
            return "No se recibió respuesta de la API.";
        }

        return response.getBody().getResponse();
    }
}