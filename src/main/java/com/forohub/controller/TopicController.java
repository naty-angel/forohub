package com.forohub.controller;

import com.forohub.dto.TopicDtos;
import com.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/topics")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @PostMapping
    public ResponseEntity<TopicDtos.Response> create(@Valid @RequestBody TopicDtos.Create dto) {
        return ResponseEntity.ok(topicService.create(dto));
    }

    @GetMapping
    public ResponseEntity<Page<TopicDtos.Response>> list(Pageable pageable) {
        return ResponseEntity.ok(topicService.list(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicDtos.Response> get(@PathVariable Long id) {
        return ResponseEntity.ok(topicService.get(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicDtos.Response> update(@PathVariable Long id, @RequestBody TopicDtos.Update dto) {
        return ResponseEntity.ok(topicService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        topicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
