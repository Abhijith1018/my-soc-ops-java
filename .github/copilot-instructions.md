# Copilot Workspace Instructions for my-soc-ops-java

## Mandatory Development Checklist
- [ ] Lint: `cd socops && ./mvnw -q -DskipTests compile`
- [ ] Build: `cd socops && ./mvnw clean package`
- [ ] Test: `cd socops && ./mvnw test`

## Purpose
- Build and evolve Soc Ops (Spring Boot + Thymeleaf social bingo) with small, readable changes.

## Architecture Snapshot
- Runtime: Java 21 + Spring Boot 3.x.
- Entrypoint: `socops/src/main/java/com/socops/SocOpsApplication.java`.
- Web/API: `socops/src/main/java/com/socops/web/`.
- Game logic: `socops/src/main/java/com/socops/service/BoardAssembler.java`.
- Models/data: `socops/src/main/java/com/socops/model/`, `socops/src/main/java/com/socops/data/`.
- UI: `socops/src/main/resources/templates/game.html`, `socops/src/main/resources/static/css/app.css`.

## Working Rules
- Keep controllers thin; gameplay logic belongs in services/helpers.
- Preserve immutable-style patterns (records, pure/static helpers).
- Keep backend logic and `game.html` client logic behaviorally in sync.
- Reuse utility CSS in `app.css`; add utilities there when needed.
- Add/update JUnit 5 tests for gameplay changes.

## Critical Invariants
- Board is always 5x5.
- Center free cell is index 12.
- Prompt catalog contains exactly 24 prompts.

## Reference Docs
- `README.md`, `workshop/GUIDE.md`, `CONTRIBUTING.md`
- `.github/instructions/css-utilities.instructions.md`, `.github/instructions/frontend-design.instructions.md`
