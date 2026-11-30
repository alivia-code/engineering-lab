# Automated Daily Workflow Rules

This file defines the rules for the automated `engineering-lab` agent.

## 1. Duplicate Run Prevention & Daily Commit Cap
Before making any changes:
1. Check the current local date in `Asia/Kolkata` (`YYYY-MM-DD`) and day of week.
2. Check git history for today's commits:
   `git log --since="<YYYY-MM-DD> 00:00:00+05:30" --oneline`
3. Check `.automation/state.json` (`last_successful_date`, `today_commit_count`).
4. **If `last_successful_date == today` OR today already has >= 1 pushed contribution commit on `origin/main`**:
   - Do **not** create any new commits. Exit cleanly and report that today's contribution is already complete.
5. **Commit Limit**:
   - Create between **1 and 5 meaningful commits** total for the day. Never exceed 5 commits in a single day.

## 2. Weekly Topic Selection
- **Monday:** `01-java/` (Java)
- **Tuesday:** `02-dsa/` (DSA)
- **Wednesday:** `03-ai-ml/` (AI/ML)
- **Thursday:** `04-sql-databases/` (SQL & Databases)
- **Friday:** `05-backend-system-design/` (Backend & System Design)
- **Saturday:** `06-mini-projects/` (Mini Projects)
- **Sunday:** `07-swe-testing/` (Software Engineering & Testing)

## 3. Content & Quality Standards
- Pick the next uncompleted topic from `ROADMAP.md` (check `completed_topics` in `.automation/state.json` and existing folders to avoid duplicates).
- Progress gradually: `01-beginner` -> `02-intermediate` -> `03-advanced`.
- Include:
  - Working, clean code
  - Concise `README.md` explanation & usage example
  - Relevant automated tests (run them and verify they pass when the runtime is available)
  - Clear AI-generated content disclosure in commit messages or module notes
- Never create empty commits or artificial filler.
- Never expose credentials, tokens, or modify any repository other than `engineering-lab`.
