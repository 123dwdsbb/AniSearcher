package org.example.anisearcher.anisearcher.controller;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import org.example.anisearcher.anisearcher.agent.AnimeAgent;
import org.example.anisearcher.anisearcher.tools.AnimeSearchTools;
import org.example.anisearcher.anisearcher.tools.TraceMoeTool;
import org.example.anisearcher.anisearcher.tools.TraceMoeToolByBase64;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class AnimeController {
    private final AnimeAgent animeAgent;
    private final TraceMoeToolByBase64 traceMoeTool;
    //注入
    public AnimeController (AnimeAgent animeAgent, TraceMoeToolByBase64 traceMoeTool) {
        this.animeAgent = animeAgent;
        this.traceMoeTool = traceMoeTool;
    }
    @GetMapping("/ask")
    public String as(@RequestParam String message){
        return animeAgent.chat(message);
    }
    @PostMapping(value = "/ask/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String askWithImageByte(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "message", defaultValue = "请帮我识别这张截图，并查询它的详细信息与评分") String message) {

        if(file.isEmpty()){
            return "上传的文件为空";
        }
        try{
            String result = traceMoeTool.searchAnimeFromImage(file.getBytes(), file.getContentType());
            String combined = String.format("""
                    [用户上传了截图，视觉系统已尽前置识别，数据如下]：
                    %s
                    用户的要求是
                    %s
                    """, result, message);
            return animeAgent.chat(combined);
        } catch (IOException e) {
            e.printStackTrace();
            return "读取上传文件失败: " + e.getMessage();
        }
    }


}
