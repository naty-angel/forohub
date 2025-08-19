package com.forohub.service;

import com.forohub.dto.TopicDtos;
import com.forohub.model.Topic;
import com.forohub.model.User;
import com.forohub.model.enums.TopicStatus;
import com.forohub.repository.TopicRepository;
import com.forohub.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;

    public TopicService(TopicRepository topicRepository, UserRepository userRepository) {
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
    }

    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username).orElseThrow();
    }

    @Transactional
    public TopicDtos.Response create(TopicDtos.Create dto) {
        User author = currentUser();
        Topic t = new Topic(dto.title, dto.message, author);
        topicRepository.save(t);
        return TopicDtos.Response.from(t);
    }

    public Page<TopicDtos.Response> list(Pageable pageable) {
        return topicRepository.findAll(pageable).map(TopicDtos.Response::from);
    }

    public TopicDtos.Response get(Long id) {
        Topic t = topicRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
        return TopicDtos.Response.from(t);
    }

    @Transactional
    public TopicDtos.Response update(Long id, TopicDtos.Update dto) {
        Topic t = topicRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
        if (dto.title != null && !dto.title.isBlank()) t.setTitle(dto.title);
        if (dto.message != null && !dto.message.isBlank()) t.setMessage(dto.message);
        if (dto.status != null) t.setStatus(dto.status);
        return TopicDtos.Response.from(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!topicRepository.existsById(id)) throw new IllegalArgumentException("Tópico no encontrado");
        topicRepository.deleteById(id);
    }
}
