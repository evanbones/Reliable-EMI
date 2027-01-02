### Added

- `exclusions` now works on `remi:tag` stack groups.
- Added config to left-align sidebar header text
- Added new "Vanilla Theme Options" for resource packs to use
  - Resource Packs can now include a "vanilla_theme_options.json" file with options like using modern gui sprites for sidebar backgrounds, header text color and offset and more.
  - An optional "Improved Vanilla Theme" resource pack is included as an example using the new options

### Fixed

- Fixed creative tabs not following KubeJS's `RecipeViewerEvents.removeEntries`.
- Fixed arrow keys highlighting a different creative tab without changing the displayed items.
- Fixed arrow keys switching creative tabs in EMI's recipe screen.
- Fixed the index showing every item while another creative tab was still selected after a reload.
- Fixed toggling a tag's stack group erasing its custom name, exclusions, and other settings.
- Fixed fluids, effects, and `%` group searches still matching by ID with "Search by Item ID" disabled.
