{
  description = "Clojure playground";

  inputs.nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";

  outputs =
    { self, nixpkgs }:
    let
      systems = [
        "x86_64-linux"
        "aarch64-linux"
        "x86_64-darwin"
        "aarch64-darwin"
      ];
      forAllSystems = f: nixpkgs.lib.genAttrs systems (system: f nixpkgs.legacyPackages.${system});
    in
    {
      devShells = forAllSystems (
        pkgs:
        let
          jdk = pkgs.jdk21;
        in
        {
          default = pkgs.mkShell {
            packages = [
              jdk
              (pkgs.clojure.override { inherit jdk; })
              pkgs.babashka
              pkgs.clojure-lsp
              pkgs.clj-kondo
              pkgs.cljfmt
              pkgs.rlwrap
              pkgs.just
            ];

            shellHook = ''
              export PATH="$PWD/bin:$PATH" 
              echo "Clojure playground - run 'just' to see commands"
            '';
          };
        }
      );
    };
}
