package com.mytests.spring.security5test;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * *
 * <p>Created by Irina on 4/24/2026.</p>
 * *
 */
@RestController
@RequestMapping("/")
public class PathsRestController {

    @GetMapping
    public String root() {
        return "root";
    }

    @GetMapping("/path1/aaa")
    public String path1() {
        return "path1";
    }

    @GetMapping("/path2/bbb")
    public String path2() {
        return "path2";
    }

    @GetMapping("/path3")
    public String path3() {
        return "path3";
    }
}
