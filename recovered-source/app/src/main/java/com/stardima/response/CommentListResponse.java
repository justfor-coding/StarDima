package com.stardima.response;

import com.stardima.models.Comment;
import com.stardima.models.Pagination;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CommentListResponse {
    private List<Comment> comments;
    private Pagination pagination;
    private boolean success;

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<Comment> getComments() {
        return this.comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public Pagination getPagination() {
        return this.pagination;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }
}
