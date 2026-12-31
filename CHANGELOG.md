# Changelog

All notable changes to PekShelf will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [0.1.1] - 2026-12-31
### Added
- **Database:** The phone can now store types, collections and items, with several barcodes for one item and extra fields for each type. The app does not show them yet.

## [0.1.0] - 2026-12-31
### Added
- **First App:** PekShelf can be built and opened. It shows its name and has the duck with a "PekShelf" sign as its icon, but no collections yet.
- **Shared Code:** The build, the design and the test tools come from `pek-platform`, the same as in PekSeries, PekComics and PekBooks.
- **Checks:** Every pull request is checked on GitHub: code format, detekt, lint, all tests with their coverage, the debug and the release build. Dependabot suggests updates once a week.
