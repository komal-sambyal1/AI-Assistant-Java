package com.example.ai_agent.controller;

import com.example.ai_agent.model.CommandRequest;//receiving json request data
import com.example.ai_agent.service.CommandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController//HTTP request-response 
@CrossOrigin//communication between frontend and backend
public class AgentController {

    @Autowired
    private CommandService commandService;

    @PostMapping("/execute")
    public String executeCommand(@RequestBody CommandRequest request) {

        return commandService.executeCommand(
                request.getCommand()
        );
    }
}