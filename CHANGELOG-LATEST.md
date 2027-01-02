### Added

- `exclusions` now works on `remi:tag` stack groups.

### Fixed

- Fixed creative tabs not following KubeJS's `RecipeViewerEvents.removeEntries`.
- Fixed arrow keys highlighting a different creative tab without changing the displayed items.
- Fixed arrow keys switching creative tabs in EMI's recipe screen.
- Fixed the index showing every item while another creative tab was still selected after a reload.
- Fixed toggling a tag's stack group erasing its custom name, exclusions, and other settings.
- Fixed fluids, effects, and `%` group searches still matching by ID with "Search by Item ID" disabled.