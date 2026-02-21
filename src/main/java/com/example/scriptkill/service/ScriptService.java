package com.example.scriptkill.service;

import com.example.scriptkill.entity.Script;
import com.example.scriptkill.repository.ScriptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScriptService {

    @Autowired
    private ScriptRepository scriptRepository;

    public List<Script> getAllScripts() {
        return scriptRepository.findByStatus(1);
    }

    public Script getScriptById(Long id) {
        return scriptRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("剧本不存在"));
    }

    public Script createScript(Script script) {
        return scriptRepository.save(script);
    }

    public Script updateScript(Long id, Script script) {
        Script existing = getScriptById(id);
        existing.setTitle(script.getTitle());
        existing.setType(script.getType());
        existing.setPlayerCount(script.getPlayerCount());
        existing.setDuration(script.getDuration());
        existing.setPrice(script.getPrice());
        existing.setDescription(script.getDescription());
        existing.setStatus(script.getStatus());
        return scriptRepository.save(existing);
    }
}