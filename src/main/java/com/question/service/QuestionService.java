package com.question.service;

import com.question.entity.Question;

import java.util.List;

public interface QuestionService {

    public Question createQuestion(Question question);

    public List<Question> getAllQuestions();

    public Question getQuestionById(Long questionId);

    public List<Question> getQuestionsOfQuiz(Long quizId);
}

