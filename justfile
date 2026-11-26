
projects := justfile_directory() / "projects"

# list recipes
default:
    @just --list --unsorted

# list projects
ls:
    @ls -1 {{projects}}

# scaffold a new project from templates/basic (e.g. `just new http-fun`)
new name:
    #!/usr/bin/env bash
    set -euo pipefail
    dest="{{projects}}/{{name}}"
    [ -e "$dest" ] && { echo "$dest already exists"; exit 1; }
    ns_path="$(echo '{{name}}' | tr '-' '_')"
    cp -r templates/basic "$dest"
    mv "$dest/src/NAME"  "$dest/src/$ns_path"
    mv "$dest/test/NAME" "$dest/test/$ns_path"
    grep -rl NAME "$dest" | xargs sed -i 's/NAME/{{name}}/g'
    echo "created $dest  →  just repl {{name}}"

# terminal REPL + nREPL server (editors can connect via .nrepl-port)
repl project="scratch":
    cd {{projects}}/{{project}} && clojure -M:repl

# headless nREPL server only (when your editor is the REPL)
nrepl project="scratch":
    cd {{projects}}/{{project}} && clojure -M:nrepl

# run the project's -main with args
run project="scratch" *args:
    cd {{projects}}/{{project}} && clojure -M -m {{replace(project, "_", "-")}}.core {{args}}

# run tests (optionally one ns: `just test scratch scratch.core-test`)
test project="scratch" ns="":
    cd {{projects}}/{{project}} && clojure -M:test {{ if ns != "" { "-n " + ns } else { "" } }}

# add a dependency, e.g. `just add scratch metosin/malli` (uses neil)
add project lib:
    cd {{projects}}/{{project}} && neil add dep {{lib}} --latest-version

# lint a project (or all of them)
lint project="":
    clj-kondo --lint {{ if project != "" { projects / project / "src" } else { projects } }}

# format in place (or `just fmt-check`)
fmt:
    cljfmt fix {{projects}}

fmt-check:
    cljfmt check {{projects}}

# show outdated deps for a project
outdated project="scratch":
    cd {{projects}}/{{project}} && clojure -M:outdated

# print the resolved dependency tree
tree project="scratch":
    cd {{projects}}/{{project}} && clojure -X:deps tree

# throwaway script with babashka: `just bb '(+ 1 2)'`
bb expr:
    bb -e '{{expr}}'

# remove caches (.cpcache, .nrepl-port, lsp/kondo caches)
clean:
    find {{projects}} \( -name .cpcache -o -name .nrepl-port -o -name ".nrepl-*" -o -name .nrepl.log -o -name .portal \) -prune -exec rm -rf {} +
    rm -rf .lsp/.cache .clj-kondo/.cache

# follow every result evaluated from Helix (nice in a side pane)
log project="scratch":
    touch {{projects}}/{{project}}/.nrepl.log && tail -F {{projects}}/{{project}}/.nrepl.log
