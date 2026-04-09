package com.demo.gym.controlador;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.demo.gym.dto.ChatRequestDTO;
import com.demo.gym.dto.ChatResponseDTO;
import com.demo.gym.servicio.ChatService;

@Controller
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat";
    }

    @PostMapping("/api/chat")
    @ResponseBody
    public ResponseEntity<ChatResponseDTO> enviarMensaje(@RequestBody ChatRequestDTO request) {
        try {
            String respuesta = chatService.enviarMensaje(request.getMessage());
            return ResponseEntity.ok(new ChatResponseDTO(respuesta));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(new ChatResponseDTO("ERROR_BACKEND: " + e.getMessage()));
        }
    }
}