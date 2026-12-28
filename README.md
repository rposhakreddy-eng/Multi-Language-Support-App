# Multi-Language Support App — LingoWorld

Android app demonstrating **multi-language support**: choose
**7 languages — English, Telugu, Hindi, Tamil, Kannada, Malayalam and Marathi** and the whole app text changes to that
language using Android string resources (`values`, `values-te`, `values-hi`, `values-ta`,
`values-kn`, `values-ml`, `values-mr`) and per-app locales.

![Output](docs/output.svg)

## Features

- Language selection — all 7 languages: English, Telugu, Hindi,
  Tamil, Kannada, Malayalam, Marathi
- All UI text from string resources, translated per language
- Exact-fit page format: the layout fills the whole screen with no
  scrolling and no wasted space; text auto-sizes to fit the page
- Attractive globe speech-bubble app icon (A / 文)
- Gradient background, language card and Get Started button

## Tech

- Kotlin, Android Studio, XML layout
- `AppCompatDelegate.setApplicationLocales` for per-app language
- String resources in `res/values`, `res/values-te`, `res/values-hi`, `res/values-ta`,
  `res/values-kn`, `res/values-ml`, `res/values-mr`

## How to run

1. Open this folder in **Android Studio**.
2. Wait for Gradle sync to finish.
3. Connect an Android phone or start an emulator.
4. Press **Run**, then tap any of the 7 languages to see the
   whole page change language.

## Output

![LingoWorld output](docs/output.svg)
