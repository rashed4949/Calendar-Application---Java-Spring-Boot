package com.rashed.content_calendar.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.rashed.content_calendar.model.Content;

import jakarta.annotation.PostConstruct;

@Repository
public class ContentCollectionRepository {
    private final List<Content> contentList = new ArrayList<>();

    public ContentCollectionRepository() {
    }

    public List<Content> findAll() {
        return contentList;
    }

    public Optional<Content> findById(Integer id) {
        return contentList.stream().filter(c -> c.id().equals(id)).findFirst();
    }

    public void save(Content content) {
        contentList.removeIf(c -> c.id().equals(content.id()));
        contentList.add(content);
    }

    public boolean existsById(Integer id) {
        return contentList.stream().anyMatch(c -> c.id().equals(id));
    }

    public boolean deleteById(Integer id) {
        return contentList.removeIf(c -> c.id().equals(id));
    }

    // Dummy data
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostConstruct
    private void initData() {
        contentList.add(
                new Content(1, "First Post", "This is the first post", null, null, null, null, "http://example.com/1"));
        contentList.add(new Content(2, "Second Post", "This is the second post", null, null, null, null,
                "http://example.com/2"));
    }

}
