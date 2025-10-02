package com.example.cafeteria.web;

import com.example.cafeteria.domain.MenuItem;
import com.example.cafeteria.dto.*;
import com.example.cafeteria.repo.MenuItemRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController @RequestMapping("/menuitems") @RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemRepository repo;

    @GetMapping public List<MenuItem> list() { return repo.findAll(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public MenuItem create(@Valid @RequestBody CreateMenuItemReq req) {
        if (repo.existsByNameIgnoreCase(req.getName()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Menu item exists");
        return repo.save(MenuItem.builder().name(req.getName()).price(req.getPrice()).build());
    }

    @PutMapping("/{id}")
    public MenuItem update(@PathVariable Long id, @Valid @RequestBody UpdateMenuItemReq req) {
        var mi = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        mi.setName(req.getName()); mi.setPrice(req.getPrice());
        return repo.save(mi);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
