# ph-oton-bootstrap5-uictrls

Bootstrap 5 bindings for the richer ph-oton UI controls (DataTables, DateTimePicker, TreeView, Select2, Typeahead, Prism) plus the `ext` helpers. Builds on `ph-oton-bootstrap5`; see the root `CLAUDE.md` for the repo-wide rules.

## Per-request resource registration

Unlike the core module, components here pull in JS/CSS via `onRegisterExternalResources (...)`, e.g.

```java
EFontAwesome6Icon.registerResourcesForThisRequest ();
PhotonCSS.registerCSSIncludeForThisRequest (EBootstrapUICtrlsCSSPathProvider.BOOTSTRAP_EXT);
```

The module uses **FontAwesome 6** (`ph-oton-icon-fontawesome6`) throughout — `BootstrapDateTimePicker`, `BootstrapCardCollapsible` and `BootstrapSimpleTooltip`. Do not reintroduce FontAwesome 5 for a single component: both versions define `.fa` and use different glyphs for renamed icons, so a page registering both gets broken icons. FontAwesome 6 also needs the style class next to the icon class (`fa-solid fa-calendar`), which is why `bootstrap-ext.css` matches `.fa-solid` in addition to `.fa`.

Those calls need a request scope, so **rendering tests in this module must install `@Rule public final PhotonAppWebTestRule m_aRule = new PhotonAppWebTestRule ();`** (from ph-oton-app). Without it the render fails with a missing-scope error. `BootstrapCardCollapsibleTest` is the pattern to copy.

## DateTimePicker (Tempus Dominus)

`BootstrapDateTimePicker` wraps Tempus Dominus 6.10.4 (`external/tempusdominus/6.10.4/`), which needs Popper 2 (`external/popperjs/2.11.8/`) for popup positioning — both are registered through `EBootstrapUICtrlsJSPathProvider`.

**Read `src/main/resources/external/tempusdominus/README.md` before touching the picker or upgrading Tempus Dominus.** The vendored files are unmodified upstream copies; every ph-oton customization (D1–D11) lives in the Java wrapper and is listed there together with the upgrade checklist. `BootstrapDateTimePickerTest` pins that contract.

Version 6 is a full rewrite of the version 4 widget used by ph-oton-bootstrap4; do not port code from there. Specifics that are easy to get wrong:

* Initialization is `new tempusDominus.TempusDominus (element, options)` — not a jQuery plugin call.
* Java `DateTimeFormatter` patterns are translated to Tempus Dominus tokens by `Bootstrap5DateTimePickerFormatBuilder` / `ETempusDominusFormatToken` (e.g. Java `EEEE` → `dddd`, Java `a` → `T`). Add new tokens to the enum, and `ETempusDominusFormatTokenTest` verifies each one still round-trips through the builder.
* `Bootstrap5DateTimePickerSpecialNodeListModifier` merges the init code of all pickers on a page that share the same options, so that initialization JS is emitted once instead of per control.
* Tempus Dominus rejects unknown option keys with a `TdError` at runtime, so the option object built in `getJSOptions ()` must match the shipped version's schema exactly.

## Markdown editor

`BootstrapMarkdownEditor` (package `markdown`) wraps a text area in "Write"/"Preview" tabs. The JS is our own `ph-oton/bootstrap-markdown-editor.js` (`EBootstrapUICtrlsJSPathProvider.MARKDOWN_EDITOR`); all wiring is passed via `data-ph-md-*` attributes on the root `div`. On `shown.bs.tab` it POSTs all string values of the enclosing form (urlencoded) to the preview URL and puts the returned HTML fragment into the preview pane — the server side is usually an AJAX function answering with `PhotonUnifiedResponse.htmlSimple (...)` (see `BasePageSettingsSystemMessage.AJAX_PREVIEW`). The tab structure, including the text area, is built in the constructor, not in `onFinalizeNodeState`, because `BootstrapFormGroup` looks up the contained controls (for `form-control` and the label's `for`) before the editor is finalised.

## Third-party registration

Every vendored library here (Tempus Dominus, Popper, Quercus TreeView) must appear in `ThirdPartyModuleProvider_ph_oton_bootstrap5_uictrls` with its license and version, and needs a committed `.min` file — see the root `CLAUDE.md` resource chain.
