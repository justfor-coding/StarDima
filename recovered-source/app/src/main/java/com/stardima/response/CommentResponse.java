package com.stardima.response;

import com.stardima.models.Comment;

/* JADX INFO: loaded from: classes3.dex */
public class CommentResponse {
    private Comment comment;
    private boolean success;

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Comment getComment() {
        return this.comment;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }
}
