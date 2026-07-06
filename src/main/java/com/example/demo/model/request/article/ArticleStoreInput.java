package com.example.demo.model.request.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ArticleStoreInput {

    @NotBlank(message = "タイトルを入力してください。")
    @Size(max = 255, message = "タイトルは255文字以内で入力してください。")
    private String title;

    @Size(max = 500, message = "概要は500文字以内で入力してください。")
    private String summary;

    @NotBlank(message = "本文を入力してください。")
    private String content;

    @NotBlank(message = "インタビュイーを選択してください。")
    private String intervieweeId;

    // getter / setter

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getIntervieweeId() {
        return intervieweeId;
    }

    public void setIntervieweeId(String intervieweeId) {
        this.intervieweeId = intervieweeId;
    }
}