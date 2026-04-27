package com.mytests.spring.security5test;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
class PathsViewController {

    @RequestMapping("/path4")
    public String path4(ModelMap model) {
        model.addAttribute("path4_attr1", "path4_attr1");
        return "path4";
    }
}
