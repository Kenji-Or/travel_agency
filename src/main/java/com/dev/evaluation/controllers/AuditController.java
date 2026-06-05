package com.dev.evaluation.controllers;

import com.dev.evaluation.services.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditLogService auditLogService;

    @GetMapping
    public String viewAudit(Model model) {
        model.addAttribute("logs", auditLogService.getAllLogs());
        return "audit/list";
    }
}
