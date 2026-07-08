---
name: presentation
description: >-
  Create, redesign, or iterate on presentation decks. Defaults to image-generated
  full-slide visuals; falls back to HTML module decks when the user explicitly
  asks not to use image generation.
---

# Presentation Skill

## Routing

This is the single root skill entry for the vendored [presentation_skill](https://github.com/grapeot/presentation_skill) package.

1. Read the public workflow contract at `vendor/presentation_skill/skills/skill_presentation.md` and follow it fully.
2. Apply workspace overrides from `skills/overlays/presentation.local.md` (output paths, image tool aliases, credential refs).
3. Use the offline starter helper when useful: `vendor/presentation_skill/scripts/presentation-skill`.

Do not duplicate the public contract here. Do not store credentials or private vault refs in `vendor/`.

## When to use

Use when the user asks to create, redesign, or iterate on a presentation deck, slide narrative, speaker notes, or deck scaffold.

Default to image-generated decks (one cohesive visual per slide). Use HTML module mode only when the user explicitly asks to avoid image generation, needs interactive elements, or requires editable HTML/CSS/JavaScript slides.

## Quick reference

- Deck plan and acceptance criteria: see the vendored skill file.
- Local output root: `decks/` (per overlay).
- Image rendering: Cursor `GenerateImage`, or workspace-configured image APIs via `.env`.
