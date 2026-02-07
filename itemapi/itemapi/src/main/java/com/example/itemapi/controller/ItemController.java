package com.example.itemapi.controller;

import com.example.itemapi.model.Item;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();

    // ✅ Test endpoint
    @GetMapping
    public String test() {
        return "Item API is working";
    }

    // ✅ Add new item
    @PostMapping
    public String addItem(@Valid @RequestBody Item item) {
        items.add(item);
        return "Item added";
    }

    // ✅ Get item by ID
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
