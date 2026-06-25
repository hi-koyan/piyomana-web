package com.piyomana.piyomana_web.controller;

import com.piyomana.piyomana_web.model.ActionLog;
import com.piyomana.piyomana_web.repository.ActionLogRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/logs")
public class ActionLogController {

    private final ActionLogRepository repository;

    public ActionLogController(ActionLogRepository repository) {
        this.repository = repository;
    }

    // 一覧画面表示（既存のまま）
    @GetMapping
    public String index(Model model) {
        List<ActionLog> logs = repository.findAllByOrderByStartTimeDesc();
        model.addAttribute("logs", logs);
        model.addAttribute("newLog", new ActionLog());
        return "index";
    }

    // フォーム保存（既存のまま）
    @PostMapping("/add")
    public String addLog(@ModelAttribute ActionLog actionLog) {
        if (actionLog.getStartTime() == null) {
            actionLog.setStartTime(LocalDateTime.now());
        }
        repository.save(actionLog);
        return "redirect:/logs";
    }

    // クイック保存（既存のまま）
    @PostMapping("/quick-add")
    @ResponseBody
    public Map<String, String> quickAddLog(@RequestParam("type") String type) {
        ActionLog log = new ActionLog();
        log.setStartTime(LocalDateTime.now());
        log.setActionType(type);                 
        log.setMemo("クイック登録");
        repository.save(log);
        return Map.of("status", "success", "message", type + "を登録しました");
    }

    // 💡【新規追加】1件修正の更新処理（非同期）
    @PostMapping("/edit")
    @ResponseBody
    public Map<String, String> editLog(
            @RequestParam("id") Long id,
            @RequestParam("startTime") String startTimeStr,
            @RequestParam("actionType") String actionType,
            @RequestParam("memo") String memo) {
        
        Optional<ActionLog> optLog = repository.findById(id);
        if (optLog.isPresent()) {
            ActionLog log = optLog.get();
            log.setStartTime(LocalDateTime.parse(startTimeStr)); // HTMLのdatetime-local形式を変換
            log.setActionType(actionType);
            log.setMemo(memo);
            repository.save(log);
            return Map.of("status", "success");
        }
        return Map.of("status", "error", "message", "データが見つかりませんでした");
    }

    // 💡【新規追加】全削除処理（非同期）
    @PostMapping("/delete-all")
    @ResponseBody
    public Map<String, String> deleteAllLogs() {
        repository.truncateTable(); // すべて削除
        return Map.of("status", "success");
    }
}