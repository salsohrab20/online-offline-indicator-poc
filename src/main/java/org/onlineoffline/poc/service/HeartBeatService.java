package org.onlineoffline.poc.service;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HeartBeatService {

    private final StringRedisTemplate stringRedisTemplate;

    @Value("${app.heartbeat.ttl-seconds:30}")
    private long ttlSeconds;

    public void heartBeat(String userId) {
        stringRedisTemplate.opsForValue().set(keyFor(userId), "1", Duration.ofSeconds(ttlSeconds));
    }

    private String keyFor(String userId) {
        return "online : "+userId;
    }

    public Map<String,Boolean> batchStatus(Collection<String> userIds){
        if(userIds ==  null || userIds.isEmpty()) return Map.of();

        List<String> keys = userIds.stream().map(this::keyFor).toList();
        List<String> values = stringRedisTemplate.opsForValue().multiGet(keys);

        Map<String,Boolean> outMap = new LinkedHashMap<>();
        int i=0;
        for(String uId : userIds){
            String v = (values!=null && i < values.size()) ? values.get(i) : uId;
            outMap.put(uId, v!=null);
            i++;
        }

        return outMap;
    }

    public boolean isOnline(String userId) {
        return stringRedisTemplate.hasKey(keyFor(userId));
    }
}
