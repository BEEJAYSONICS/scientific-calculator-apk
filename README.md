# Scientific Calculator — Android App (SEN 104 & 214)

## How to open and run
1. Open Android Studio → **Open** → select the `SciCalc` folder.
2. Let Gradle sync (it will download dependencies automatically — needs internet).
3. Run on an emulator or physical device (Run ▶ button).

## What it does
A tabbed app (TabLayout + ViewPager2) with four screens:

1. **Basic** — addition, subtraction, multiplication, division (classic calculator UI).
2. **Scientific** — sin, cos, tan, sinh, cosh, tanh, √, x², log, ln, 1/x, factorial.
3. **Matrix** — 2×2, 3×3, 4×4 matrices: addition, subtraction, multiplication,
   determinant (recursive cofactor expansion), transpose.
4. **Statistics** — mean, median, mode, standard deviation, variance, range,
   plus permutations (nPr) and combinations (nCr).

## Where the lifecycle methods are (this is what your slides cover)
`MainActivity.kt` implements **every** Activity lifecycle method with a
`Log.d()` call tagged `"LifecycleDemo"`:

- `onCreate()` — inflates the layout, sets up the ViewPager/Tabs.
- `onStart()` — Activity becoming visible.
- `onResume()` — Activity now interactive (foreground).
- `onPause()` — Activity losing focus.
- `onStop()` — Activity no longer visible.
- `onRestart()` — Activity coming back after being stopped.
- `onDestroy()` — final cleanup.

Each Fragment (`BasicCalculatorFragment`, `ScientificCalculatorFragment`,
`MatrixFragment`, `StatisticsFragment`) also logs its own lifecycle
(`onCreateView`, `onViewCreated`, `onStart`, `onResume`, `onPause`,
`onStop`, `onDestroyView`) tagged with its own name, e.g.
`"LifecycleDemo-Basic"`.

**To see this in action:** run the app, open Logcat in Android Studio,
filter by `LifecycleDemo`, then rotate the screen / press Home / switch
tabs / reopen the app. You'll see exactly which method fires when —
this is the core thing the assignment wants you to demonstrate.

## Project structure
```
SciCalc/
  app/src/main/
    AndroidManifest.xml
    java/com/example/scicalc/
      MainActivity.kt              <- full Activity lifecycle
      CalculatorPagerAdapter.kt
      BasicCalculatorFragment.kt
      ScientificCalculatorFragment.kt
      MatrixFragment.kt
      StatisticsFragment.kt
    res/layout/                    <- XML UI for each screen
    res/values/                    <- colors, styles, theme, strings
```

## Submitting
Zip the `SciCalc` folder (or your Android Studio export / APK, depending
on what the form asks for) and upload it via the Google Form link from
your lecturer before the June 30, 2026 deadline.

## Tip for your write-up / viva
Since this assignment is partly about demonstrating you understand the
lifecycle, be ready to explain: why `onPause()`/`onStop()` matter for
saving state, why fragments have their own lifecycle nested inside the
Activity's, and what `onCreateView()` vs `onViewCreated()` are each for.
