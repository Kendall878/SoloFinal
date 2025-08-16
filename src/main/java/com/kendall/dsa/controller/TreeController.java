package com.kendall.dsa.controller;

import com.kendall.dsa.model.TreeNode;
import com.kendall.dsa.model.TreeRecord;
import com.kendall.dsa.repository.TreeRecordRepository;
import com.kendall.dsa.service.BinarySearchTree;
import com.kendall.dsa.service.TreeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class TreeController {

    private final TreeService treeService;
    private final TreeRecordRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public TreeController(TreeService treeService, TreeRecordRepository repo) {
        this.treeService = treeService;
        this.repo = repo;
    }

    @GetMapping("/enter-numbers")
    public String enterNumbersPage() {
        return "enterNumbers";
    }

    @PostMapping(value="/process-numbers", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> processNumbers(@RequestParam("numbers") String numbers,
                                              @RequestParam(value="balanced", required=false, defaultValue="false") boolean balanced) throws Exception {
        int[] values = Arrays.stream(numbers.split("[,\\s]+"))
                .filter(s -> !s.isBlank())
                .mapToInt(Integer::parseInt)
                .toArray();

        TreeNode root = balanced ? treeService.buildBalancedBst(values) : treeService.buildBst(values);
        Map<String, Object> treeMap = BinarySearchTree.toMap(root);
        String treeJson = mapper.writeValueAsString(treeMap);

        TreeRecord rec = repo.save(new TreeRecord(numbers.trim(), treeJson, balanced));

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", rec.getId());
        response.put("balanced", balanced);
        response.put("tree", treeMap);
        response.put("height", com.kendall.dsa.service.BinarySearchTree.height(root));
        response.put("inorder", com.kendall.dsa.service.BinarySearchTree.inorder(root));
        return response;
    }

    @GetMapping("/previous-trees")
    public String previousTrees(Model model) {
        List<TreeRecord> records = repo.findAll().stream()
                .sorted(Comparator.comparing(TreeRecord::getCreatedAt).reversed())
                .collect(Collectors.toList());
        model.addAttribute("records", records);
        return "previousTrees";
    }
}
