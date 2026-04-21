package com.socops.data;

import java.util.List;

/**
 * Central catalogue of every icebreaker prompt that can appear on a board.
 * Exactly 24 entries — one fewer than the 25-cell grid, because the
 * centre cell is always the free space.
 */
public final class IcebreakerPrompts {

    public static final String FREE_CELL_LABEL = "FREE SPACE";

    public static final List<String> ALL_PROMPTS = List.of(
            "uses vim motions in any editor",
            "has more than 20 browser tabs open",
            "debugs with print statements first",
            "renamed final_final_v3 for real",
            "uses dark theme in the ide",
            "customized ide keybindings",
            "writes commit messages in imperative mood",
            "accidentally pushed to main once",
            "fixed a merge conflict today",
            "used git stash and forgot about it",
            "said it works on my machine",
            "uses ai for boilerplate generation",
            "uses ai to explain unfamiliar code",
            "reviews ai output before committing",
            "names tests to describe behavior",
            "has a favorite linter rule",
            "keeps a personal snippets file",
            "uses keyboard shortcuts more than mouse",
            "has a standing desk setup",
            "joins standup with coffee or tea",
            "pair programmed this month",
            "learned a trick from a code review",
            "celebrates small deploy wins",
            "has a bug story with a funny ending"
    );

    private IcebreakerPrompts() {
        /* catalogue only — no instances */
    }
}
