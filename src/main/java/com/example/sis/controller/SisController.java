package com.example.sis.controller;

import com.example.sis.entity.Student;
import com.example.sis.service.SisService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SisController {

    private final SisService sisService;

    public SisController(SisService sisService) {
        this.sisService = sisService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("scoreRows", sisService.getScoreRows());
        return "index";
    }

    @GetMapping("/students/new")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @PostMapping("/students")
    public String addStudent(@ModelAttribute Student student) {
        sisService.addStudent(student);
        return "redirect:/";
    }

    @GetMapping("/scores/new")
    public String showScoreForm(Model model) {
        model.addAttribute("scoreForm", new ScoreForm());
        model.addAttribute("students", sisService.getStudents());
        model.addAttribute("subjects", sisService.getSubjects());
        return "score-form";
    }

    @PostMapping("/scores")
    public String addScore(@ModelAttribute ScoreForm scoreForm) {
        sisService.addScore(
                scoreForm.getStudentId(),
                scoreForm.getSubjectId(),
                scoreForm.getScore1(),
                scoreForm.getScore2());
        return "redirect:/";
    }

    public static class ScoreForm {
        private Integer studentId;
        private Integer subjectId;
        private BigDecimal score1;
        private BigDecimal score2;

        public Integer getStudentId() {
            return studentId;
        }

        public void setStudentId(Integer studentId) {
            this.studentId = studentId;
        }

        public Integer getSubjectId() {
            return subjectId;
        }

        public void setSubjectId(Integer subjectId) {
            this.subjectId = subjectId;
        }

        public BigDecimal getScore1() {
            return score1;
        }

        public void setScore1(BigDecimal score1) {
            this.score1 = score1;
        }

        public BigDecimal getScore2() {
            return score2;
        }

        public void setScore2(BigDecimal score2) {
            this.score2 = score2;
        }
    }
}
