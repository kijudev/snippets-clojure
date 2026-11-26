{
  description = "Terminal-centric Clojure playground";

  inputs.nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";

  outputs = { self, nixpkgs }:
    let
      systems = [ "x86_64-linux" "aarch64-linux" "x86_64-darwin" "aarch64-darwin" ];
      forAllSystems = f: nixpkgs.lib.genAttrs systems (system: f nixpkgs.legacyPackages.${system});
    in
    {
      devShells = forAllSystems (pkgs:
        let
          jdk = pkgs.jdk21; # LTS; swap for pkgs.jdk25 if you want the newest
        in
        {
          default = pkgs.mkShell {
            packages = [
              jdk
              (pkgs.clojure.override { inherit jdk; }) # `clojure` / `clj` (Clojure CLI + deps.edn)
              pkgs.babashka   # `bb` — fast-starting Clojure for scripts
              pkgs.clojure-lsp # LSP for any editor (also: `clojure-lsp format/clean-ns`)
              pkgs.clj-kondo  # linter
              pkgs.cljfmt     # formatter
              pkgs.neil       # `neil add dep ...` — edit deps.edn from the CLI
              pkgs.rlwrap     # line editing for bare `clj`
              pkgs.just
            ];

            shellHook = ''
              export PATH="$PWD/bin:$PATH" # hx-repl (Helix ↔ nREPL glue)
              echo "☕ clojure playground — run 'just' to see commands"
            '';
          };
        });
    };
}
