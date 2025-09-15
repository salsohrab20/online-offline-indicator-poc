package org.onlineoffline.poc.controller;


import lombok.RequiredArgsConstructor;
import org.onlineoffline.poc.service.HeartBeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class HeartBeatController {
    private final HeartBeatService heartBeatService;


    @PostMapping("/heartbeat")
    public ResponseEntity<?> heartBeat(@RequestParam("userId") String userId){
        if(userId == null || userId.isEmpty()) return ResponseEntity.badRequest().build();
        heartBeatService.heartBeat(userId);
        return ResponseEntity.ok(Map.of("status", "ok", "userId", userId));

    }

    @GetMapping("/status/{userId}")
    public ResponseEntity<?> status(@PathVariable String userId){
        boolean result = heartBeatService.isOnline(userId);
        return ResponseEntity.ok(Map.of("userId", userId, "status", result));
    }

    @GetMapping("/status")
    public ResponseEntity<?> batchStatus(@RequestParam("userIds")String userIds){
        var ids = Arrays.stream(userIds.split(","))
                .map(String::trim)
                .filter(uId -> !uId.isEmpty())
                .toList();

        var map =  heartBeatService.batchStatus(ids);
        return ResponseEntity.ok(map);

    }
}
