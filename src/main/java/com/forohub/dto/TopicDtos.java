package com.forohub.dto;

import com.forohub.model.Topic;
import com.forohub.model.enums.TopicStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public class TopicDtos {

    public static class Create {
        @NotBlank @Size(max = 150)
        public String title;
        @NotBlank @Size(max = 4000)
        public String message;
    }

    public static class Update {
        public String title;
        public String message;
        public TopicStatus status;
    }

    public static class Response {
        public Long id;
        public String title;
        public String message;
        public String author;
        public TopicStatus status;
        public Instant createdAt;
        public Instant updatedAt;

        public static Response from(Topic t) {
            Response r = new Response();
            r.id = t.getId();
            r.title = t.getTitle();
            r.message = t.getMessage();
            r.author = t.getAuthor().getUsername();
            r.status = t.getStatus();
            r.createdAt = t.getCreatedAt();
            r.updatedAt = t.getUpdatedAt();
            return r;
        }
    }
}
