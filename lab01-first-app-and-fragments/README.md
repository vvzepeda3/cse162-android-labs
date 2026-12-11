# Lab 1 – First App & Fragments

Lab 1 has two parts. Each is its own Android Studio project.

## Part A – First App (`part-a-first-app/`)

A two-screen app: type a message, tap **Send**, and a second activity shows it in large text.

**Key concepts**
- Activities and the activity lifecycle (`onCreate`)
- Explicit `Intent`s to start a second activity
- Passing data between screens with `putExtra` / `getStringExtra`
- XML `onClick` handlers and building a view in code (`TextView` added to a layout)

## Part B – Fragments (`part-b-fragments/`)

A headlines/article reader that adapts to the screen orientation:
- **Portrait:** a list of headlines; tapping one replaces it with the article (with back-stack support).
- **Landscape:** headlines and the article side by side (`layout-land/`).

**Key concepts**
- `ListFragment` and `Fragment`, managed with `FragmentManager` transactions (`add`, `replace`, `remove`, `addToBackStack`)
- Fragment → activity communication through a callback interface (`OnHeadlineSelectedListener`)
- Alternative resources for orientation (`layout/` vs `layout-land/`)
- Saving and restoring state with `onSaveInstanceState`

## Libraries
AndroidX AppCompat (which includes AndroidX Fragment), ConstraintLayout, Material Components

## How to run
1. In Android Studio, choose **File → Open** and select `part-a-first-app/` or `part-b-fragments/` (each one is a separate project).
2. Let Gradle sync, then run on an emulator or a device.
3. For Part B, rotate the device to see the two-pane layout.

![screenshot](screenshot.png)
