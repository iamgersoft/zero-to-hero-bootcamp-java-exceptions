# Presentation — local overlay

Workspace-specific settings for the vendored presentation skill.

## Output paths

- Default deck work directory: `decks/` at the workspace root
- Generated slide images: `decks/<deck-name>/generated_slides/`
- HTML fallback decks: `decks/<deck-name>/html/`

## Image generation

- Primary tool: Cursor `GenerateImage` (when the user asks for image-generated slides)
- Fallback: ask the user to configure an image-generation skill or API keys in `.env`
- Copy `vendor/presentation_skill/.env.example` to the workspace `.env` if using external image APIs

## CLI helper

```bash
vendor/presentation_skill/scripts/presentation-skill --help
```

Run from the workspace root. The helper creates starter artifacts only; rendering stays with the agent.

## Private aliases (edit as needed)

- `OPENAI_API_KEY_1PASSWORD_REF`: unset
- `GEMINI_API_KEY_1PASSWORD_REF`: unset
