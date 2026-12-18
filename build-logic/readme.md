# Universal Kotlin

## Build logic

Convention plugins and the registry of the universal hierarchy. The build logic is an included build, so the modules
of the project only receive the plugins they apply.

- [universal-core](universal-core): the registry of the modules (`UniversalModule`) and of the platforms
  (`UniversalPlatform`), the tasks that report the hierarchy (`universalModules` and `universalArchitecture`) and the
  convention plugins of the root project (`universal.root`) and of the modules configured by a third party plugin
  (`universal.project`)
- [universal-kotlin](universal-kotlin): the convention plugins of the Kotlin modules
  (`universal.kotlin-multiplatform` and `universal.kotlin-jvm`) and the `universal` block they expose

The tests of this build validate that the registry matches the modules of the project.
