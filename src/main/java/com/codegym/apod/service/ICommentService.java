package com.codegym.apod.service;

import com.codegym.apod.model.Comment;
import java.util.List;

public interface ICommentService {
    void save(Comment comment);
    List<Comment> findToday();
    void like(int id);
}
