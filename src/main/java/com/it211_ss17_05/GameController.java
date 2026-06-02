package com.it211_ss17_05;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
public class GameController {

    @GetMapping
    public String getAllGames() {
        return "Game List";
    }

    @PostMapping("/{id}/play")
    public String playGame(
            @PathVariable Long id) {

        return "Playing game " + id;
    }

    @PreAuthorize("hasRole('ADMIN') or " + "hasRole('MODERATOR')")
    @DeleteMapping("/{id}")
    public String deleteGame(
            @PathVariable Long id) {
        return "Game deleted";
    }

    @PreAuthorize("#playerId == authentication.principal.id " + "or hasRole('ADMIN')")
    @PostMapping("/{gameId}/purchase")
    public String purchaseItem(
            @PathVariable Long gameId,
            @RequestParam Long playerId) {

        return "Item purchased";
    }

    @Secured({"ROLE_ADMIN", "ROLE_MODERATOR"})
    @PutMapping("/{id}")
    public String updateGame(
            @PathVariable Long id) {
        return "Game updated";
    }
}