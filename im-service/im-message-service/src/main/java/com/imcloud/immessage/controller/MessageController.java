package com.imcloud.immessage.controller;

import com.imcloud.imcommon.result.Result;
import com.imcloud.immessage.entity.Message;
import com.imcloud.immessage.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping("/send")
    public Result<Message> sendMessage(@RequestBody Message message) {
        return Result.success(messageService.sendMessage(message));
    }

    @GetMapping("/{messageId}")
    public Result<Message> getMessage(@PathVariable Long messageId) {
        return Result.success(messageService.getById(messageId));
    }
}
