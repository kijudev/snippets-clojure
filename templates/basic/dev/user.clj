(ns user
  "Loaded automatically when a REPL starts (via the :repl / :nrepl aliases)."
  (:require [clojure.repl :refer [doc source dir apropos]]
            [clojure.repl.deps :refer [add-lib add-libs sync-deps]]))

(defonce ^:private portal (atom nil))

(defn portal!
  "Open Portal (data inspector in the browser) and send every eval result to it."
  []
  (let [p ((requiring-resolve 'portal.api/open))]
    (add-tap (requiring-resolve 'portal.api/submit))
    (reset! portal p)))

(comment
  (portal!)
  (tap> {:hello [1 2 3]})

  ;; Hot-load a library without restarting (Clojure 1.12+):
  (add-lib 'metosin/malli)
  ;; ...or after editing deps.edn:
  (sync-deps)
  ,)
