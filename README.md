# Multi-Language Support App — LingoWorld

Android app demonstrating **multi-language support**: choose
**English, Telugu or Hindi** and the whole app text changes to that
language using Android string resources (`values`, `values-te`,
`values-hi`) and per-app locales.

![Output](docs/output.svg)

## Features

- Language selection — English / Telugu / Hindi
- All UI text from string resources, translated per language
- Exact-fit page format: the layout fills the whole screen with no
  scrolling and no wasted space; text auto-sizes to fit the page
- Attractive globe speech-bubble app icon (A / 文)
- Gradient background, language card and Get Started button

## Tech

- Kotlin, Android Studio, XML layout
- `AppCompatDelegate.setApplicationLocales` for per-app language
- String resources in `res/values`, `res/values-te`, `res/values-hi`

## How to run

1. Open this folder in **Android Studio**.
2. Wait for Gradle sync to finish.
3. Connect an Android phone or start an emulator.
4. Press **Run**, then tap English / Telugu / Hindi to see the
   whole page change language.

## Output

![LingoWorld output](docs/output.svg)
