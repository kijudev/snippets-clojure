# list recipes
default:
    @just --list --unsorted

# terminal REPL + nREPL server (editors connect via .nrepl-port)
repl:
    clojure -M:repl

# headless nREPL server only (when your editor is the REPL)
nrepl:
    clojure -M:nrepl

# follow every result evaluated from Helix (nice in a side pane)
log:
    touch .nrepl.log && tail -F .nrepl.log

# lint the snippets
lint:
    clj-kondo --lint src

# format in place
fmt:
    cljfmt fix src

# remove REPL leftovers and caches
clean:
    rm -rf .cpcache .nrepl-port .nrepl-session .nrepl-last .nrepl.log .lsp/.cache .clj-kondo/.cache
