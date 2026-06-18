package com.example.sis.service;

import com.example.sis.entity.Student;
import com.example.sis.entity.StudentScore;
import com.example.sis.entity.Subject;
import com.example.sis.repository.StudentRepository;
import com.example.sis.repository.StudentScoreRepository;
import com.example.sis.repository.SubjectRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SisService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final StudentScoreRepository studentScoreRepository;

    public SisService(
            StudentRepository studentRepository,
            SubjectRepository subjectRepository,
            StudentScoreRepository studentScoreRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.studentScoreRepository = studentScoreRepository;
    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public List<Subject> getSubjects() {
        return subjectRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public void addScore(Integer studentId, Integer subjectId, BigDecimal score1, BigDecimal score2) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new IllegalArgumentException("Subject not found"));

        StudentScore studentScore = new StudentScore();
        studentScore.setStudent(student);
        studentScore.setSubject(subject);
        studentScore.setScore1(score1);
        studentScore.setScore2(score2);
        studentScoreRepository.save(studentScore);
    }

    public List<ScoreRow> getScoreRows() {
        return studentScoreRepository.findAll().stream()
                .map(this::toScoreRow)
                .toList();
    }

    private ScoreRow toScoreRow(StudentScore score) {
        BigDecimal finalScore = score.getScore1()
                .multiply(new BigDecimal("0.3"))
                .add(score.getScore2().multiply(new BigDecimal("0.7")))
                .setScale(2, RoundingMode.HALF_UP);

        return new ScoreRow(
                score.getStudent().getStudentCode(),
                score.getStudent().getFullName(),
                score.getStudent().getAddress(),
                score.getSubject().getSubjectCode(),
                score.getSubject().getSubjectName(),
                score.getSubject().getCredit(),
                score.getScore1(),
                score.getScore2(),
                finalScore,
                convertToGrade(finalScore));
    }

    private String convertToGrade(BigDecimal score) {
        if (score.compareTo(new BigDecimal("8.0")) >= 0) {
            return "A";
        }
        if (score.compareTo(new BigDecimal("6.0")) >= 0) {
            return "B";
        }
        if (score.compareTo(new BigDecimal("4.0")) >= 0) {
            return "D";
        }
        return "F";
    }

    public record ScoreRow(
            String studentCode,
            String fullName,
            String address,
            String subjectCode,
            String subjectName,
            Integer credit,
            BigDecimal score1,
            BigDecimal score2,
            BigDecimal finalScore,
            String grade) {
    }
}
