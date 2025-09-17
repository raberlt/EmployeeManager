package fsa.training.controller;

import fsa.training.entity.Tutorial;
import fsa.training.service.TutorialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TutorialController {

    private final TutorialService tutorialService;

    @Autowired
    public TutorialController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    // Trang chủ: hiển thị danh sách tutorial
    @GetMapping("/")
    public String viewHomePage(ModelMap model) {
        List<Tutorial> allTutorials = tutorialService.findAll();
        model.addAttribute("tutorials", allTutorials);
        return "list";
    }

    // Trang chỉnh sửa tutorial theo ID
    @GetMapping("/{id}")
    public String showTutorialForm(@PathVariable("id") Long tutorialId, ModelMap model) {
        Tutorial tutorial = tutorialService.findById(tutorialId).orElse(new Tutorial());
        model.addAttribute("tutorial", tutorial);
        return "edit";
    }

    // Hiển thị form tạo tutorial mới
    @GetMapping("/add-tutorial")
    public String createTutorialForm(ModelMap model) {
        model.addAttribute("tutorial", new Tutorial());
        return "add";
    }

    // Xử lý form tạo tutorial
    @PostMapping("/addTutorial")
    public String processCreate(@ModelAttribute Tutorial tutorial) {
        tutorialService.add(tutorial);
        return "redirect:/";
    }

    // Xử lý form lưu tutorial đã sửa
    @PostMapping("/saveTutorial")
    public String processUpdate(@ModelAttribute Tutorial tutorial) {
        tutorialService.save(tutorial);
        return "redirect:/";
    }

    // Xóa tutorial theo ID
    @PostMapping("/deleteTutorial/{id}")
    public String removeTutorial(@PathVariable("id") Long id) {
        tutorialService.delete(id);
        return "redirect:/";
    }
}