# qbit-template-application

Level: Installed by others

## Before editing

Read [README.md](README.md) for setup and conventions on this branch.
Apply the existing project instructions in [CLAUDE-NOTES.md](CLAUDE-NOTES.md).
Edit the notes when project rules change. Keep `CLAUDE.md` as the single `@AGENTS.md` import.

## Where to work

Start in `src/`. Check dependencies and build plugins in `pom.xml`.
Review `docs/` when changing public behavior or configuration.
Test a generated project in a fresh directory and check that the template placeholders survive the build.

## Checks

Run `mvn verify` from the Maven project root.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

Check `.gitea/workflows/` and `.github/workflows/` separately before changing automation.
