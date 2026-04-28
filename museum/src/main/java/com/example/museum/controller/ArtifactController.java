package com.example.museum.controller;

import com.example.museum.entity.Artifact;
import com.example.museum.service.ArtifactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/artifacts")
@RequiredArgsConstructor
public class ArtifactController {

    private final ArtifactService artifactService;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        int size = 5;
        Page<Artifact> artifactPage;

        if (keyword.isBlank()) {
            artifactPage = artifactService.findAll(page, size);
        } else {
            artifactPage = artifactService.search(keyword, page, size);
        }

        model.addAttribute("artifacts", artifactPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", artifactPage.getTotalPages());
        model.addAttribute("totalItems", artifactPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        return "artifact/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("artifact", new Artifact());
        return "artifact/form";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("artifact") Artifact artifact,
                      BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Thêm hiện vật");
            return "artifact/form";
        }
        artifactService.save(artifact);
        return "redirect:/artifacts";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Artifact artifact = artifactService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy hiện vật ID: " + id));
        model.addAttribute("artifact", artifact);
        model.addAttribute("formTitle", "Cập nhật hiện vật");
        return "artifact/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @Valid @ModelAttribute("artifact") Artifact artifact,
                       BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Cập nhật hiện vật");
            return "artifact/form";
        }
        artifact.setId(id);
        artifactService.save(artifact);
        return "redirect:/artifacts";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(defaultValue = "") String keyword,
                         @RequestParam(defaultValue = "0") int page) {
        artifactService.deleteById(id);
        return "redirect:/artifacts?keyword=" + keyword + "&page=" + page;
    }
}
