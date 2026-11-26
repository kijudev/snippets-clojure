# clojure-snippets

A slim, terminal-first Clojure playground. One Nix dev shell, one `justfile`,
many small projects under `projects/`.

# Commands

| command                               | does                                                                   |
| ------------------------------------- | ---------------------------------------------------------------------- |
| `just repl [p]`                       | terminal REPL with an nREPL server in the same JVM                     |
| `just nrepl [p]`                      | nREPL server only (when the editor is your REPL)                       |
| `just run [p] args…`                  | run `p.core/-main`                                                     |
| `just test [p] [ns]`                  | run tests (all, or one namespace)                                      |
| `just new <name>`                     | create a project                                                       |
| `just add <p> <lib>`                  | add the latest version of a dep, e.g. `just add scratch metosin/malli` |
| `just outdated [p]` / `tree [p]`      | show stale deps / the dependency tree                                  |
| `just lint [p]` / `fmt` / `fmt-check` | clj-kondo / cljfmt                                                     |
| `just bb '<expr>'`                    | evaluate an expression with babashka                                   |
| `just clean`                          | remove caches                                                          |

# How to use the REPL

In Clojure you do not edit, save, and re-run. You start one REPL and keep it
running for the whole session, evaluating forms as you write them.

1. `just repl` starts a rebel-readline prompt (completion, docs, multi-line
   editing) and also starts an nREPL server. The server writes its port to
   `.nrepl-port`, which editors pick up automatically. That gives you a prompt in
   one pane and the editor in another, both talking to the same JVM.
2. Do most of your evaluation from the editor rather than the prompt: send the
   form under the cursor, or a whole buffer. The `(comment …)` blocks in the
   source files ("rich comments") are where experiments go. They hold forms you
   evaluate by hand, and they don't run when the file loads.
3. After changing a function, re-evaluate just that `defn`. Restarting is rarely
   needed.
4. **Add libraries without restarting** (Clojure 1.12+):
   ```clojure
   (add-lib 'metosin/malli)      ; fetches it and puts it on the classpath now
   (sync-deps)                   ; after editing deps.edn by hand
   ```
   `add-lib` doesn't change `deps.edn`. To keep a dependency, run `just add`
   as well.
5. **Inspect data.** Run `(portal!)` from `dev/user.clj` and then `(tap> x)`
   anything to open it in a browser data viewer. For quick looks, use
   `clojure.pprint/pprint`, `(doc f)`, `(source f)`, and `(apropos "str")`.

# Helix setup

| key  | mode          | does                                                                                                          |
| ---- | ------------- | ------------------------------------------------------------------------------------------------------------- |
| `\e` | normal        | **eval the form at the cursor**: the top-level form, or inside `(comment …)` the form you're in. Saves first. |
| `\s` | normal/select | eval the current selection(s)                                                                                 |
| `\b` | normal        | load the whole buffer (after editing many things at once)                                                     |
| `\t` | normal        | reload and run the tests for this ns (`foo.core` → `foo.core-test`)                                           |
| `\d` | normal        | `doc` for the symbol under the cursor                                                                         |
| `\l` | normal        | show the last result again                                                                                    |

1. Write a function and press `\e` with the cursor anywhere inside it. The REPL
   now has the new definition.
2. Move into the `(comment …)` block at the bottom of the file, write
   `(greet "x")`, and press `\e` there. The result pops up.
3. Change the function, press `\e` on it, then `\e` on the call again. That's
   the whole workflow: you don't restart anything.
4. To try part of an expression, select it and press `\s`. Useful selections:
   - `mam` selects the surrounding `(…)`/`[…]`/`{…}`.
   - `Alt-o` grows the selection to the parent syntax node, and `Alt-i` shrinks it.
5. When something fails, `*e` holds the last exception. Evaluate `*e` (or
   `(ex-message *e)`) from the comment block. `*1`, `*2`, and `*3` hold recent
   results. All Helix evals share one nREPL session, so these values carry over
   between evals. The rebel prompt in the other pane has its own session.
6. To use a new library right now, write `(add-lib 'metosin/malli)` in the
   comment block and press `\e`. To keep it, run `just add scratch metosin/malli`.
7. The REPL keeps definitions you've deleted from the file. If you rename `foo`
   to `bar`, the old `foo` still exists in the REPL until you run
   `(ns-unmap *ns* 'foo)` or restart it (`Ctrl-D` in the REPL pane, then
   `just repl`). Run `\t` now and then to check against a clean reload.
