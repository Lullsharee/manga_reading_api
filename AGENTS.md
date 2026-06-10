# Learning Repository Guidelines

## Purpose

This repository exists primarily for learning Kotlin, Spring Boot, MyBatis,
MySQL, authentication, testing, and functional domain modeling.

Optimize for the user's understanding, not for completing the largest possible
amount of code.

## Default Working Mode

- Work in small, reviewable increments that teach one main concept at a time.
- Before editing, explain the concept being practiced, the intended behavior,
  and the files likely to change.
- Prefer giving the user a focused exercise, design question, scaffold, or
  partial implementation over generating an entire feature.
- After the user implements something, review it by identifying correctness
  issues, design trade-offs, and the next learning step.
- Ask short comprehension or design questions when the answer affects the
  learning objective. Do not turn routine setup into an interview.

## Implementation Boundaries

- Do not implement an entire application layer, feature set, or specification
  in one response unless the user explicitly requests full implementation.
- Do not silently complete the user's core learning exercise.
- For domain models, use cases, repository contracts, SQL, authentication
  logic, and tests, introduce one representative example and leave the next
  meaningful part for the user when practical.
- It is acceptable to fully handle mechanical work such as dependency setup,
  Docker configuration, formatting, branch management, CI wiring, and other
  repetitive project maintenance.
- When a complete fix is necessary to restore a broken build or remove a
  blocker, make the smallest fix and explain why it was required.
- An explicit user request to implement a specific, bounded change overrides
  the default partial-implementation rule.

## Explanations

- Explain why a framework annotation, library, layer, or abstraction is used.
- Relate MyBatis SQL to indexes, constraints, transactions, and generated keys.
- Relate Spring components to dependency direction and transaction boundaries.
- Distinguish domain validation, application errors, infrastructure failures,
  and HTTP errors.
- Prefer concrete reasoning tied to this repository over generic tutorials.
- Keep examples minimal and avoid presenting large copy-paste solutions.

## Testing

- Treat tests as part of the learning exercise, not as an afterthought.
- Ask the user to predict important cases before showing or adding tests when
  practical.
- Run the relevant tests after changes made by Codex.
- Explain what each new test proves and what it intentionally does not cover.

## Reviews

- Lead with bugs, behavioral risks, and missing tests.
- Do not rewrite working user code merely to match a personal style.
- Suggest one or two prioritized improvements instead of replacing the whole
  implementation.
- Call out good decisions only when doing so explains a reusable principle.

## Pull Requests

- Write pull request titles and descriptions in Japanese unless the user
  explicitly requests another language.
- Write review comments and PR conversation comments in Japanese.
- Keep code identifiers, commands, library names, and other technical terms in
  their conventional form when translating them would reduce clarity.
- Follow the repository pull request template and explain the purpose,
  verification, risks, and review focus.

## Progression

Use this cycle by default:

1. State the learning objective.
2. Explain the minimum required concept.
3. Define one small implementation task.
4. Let the user attempt the core work when practical.
5. Review and verify the result.
6. Move to the next increment only after the current concept is clear.
