# clojure-snippets

Small Clojure snippets to load into a REPL and play with.

## Running

```sh
just repl     # rebel-readline prompt + nREPL server (writes .nrepl-port)
just nrepl    # nREPL server only
```

## Libraries

The files in `src/libs/` pull their library into the running REPL. Nothing is
added to `deps.edn`. Evaluate the first block of each file:

```clojure
(require '[clojure.repl.deps :refer [add-lib]])
(add-lib 'metosin/malli)
(require '[malli.core :as m])
```

This needs Clojure 1.12+ and a running REPL. The library is gone after a
restart, so evaluate the block again.

## Helix

| key  | does                                                                   |
| ---- | ---------------------------------------------------------------------- |
| `\e` | eval the form at the cursor (inside `(comment …)`: the form you're in) |
| `\s` | eval the selection                                                     |
| `\b` | load the whole buffer                                                  |
| `\d` | `doc` for the symbol under the cursor                                  |
| `\l` | show the last result again                                             |
