package model;
import lombok.*;
@Setter
@Getter
public class QuestionModel {

	private int questionId;
	private int examId;
	private String questionText;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
	private String correctAnswer;

	
}