(ns NAME.core)

(defn greet [who]
  (str "Hello, " who "!"))

(defn -main [& args]
  (println (greet (or (first args) "world"))))

(comment
  ;; Rich comment block: put cursor in a form and eval it from your editor.
  (greet "REPL")
  (-main "there"))
