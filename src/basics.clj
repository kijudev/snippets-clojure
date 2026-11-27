(ns basics
  "Values, names, control flow."
  (:require [clojure.repl :refer [doc source]]
            [clojure.string :as str]))

;; Literals.
(comment
  42          ; long
  3.14        ; double
  22/7        ; ratio, exact
  1N          ; BigInt
  "text"      ; java.lang.String
  \a          ; character
  :keyword    ; keyword, evaluates to itself
  'symbol     ; quoted symbol
  nil         ; the only "nothing"
  true false

  (type 42)
  (type 22/7)
  (class "x"))

;; Calling functions: (f arg1 arg2 ...).
(comment
  (+ 1 2 3)
  (* 2 (+ 3 4))
  (str "a" 1 :b nil "c")
  (max 3 9 2)
  (= 1 1.0)        ; false, different types
  (== 1 1.0)       ; true, numeric equality
  (= [1 2] '(1 2)) ; true, sequential collections compare by content
  )

;; Naming things.
(comment
  (def answer 42)
  answer

  (let [x 1
        y (+ x 1)]
    (* x y))

  (defn greet [name]
    (str "Hello, " name "!"))
  (greet "Jakub")

  (doc greet)
  (doc map)
  (source when))

;; Control flow (all of these are expressions that return a value).
(comment
  (if (even? 4) "even" "odd")

  (when (pos? 5)
    (println "positive")
    :done)

  (defn classify [n]
    (cond
      (neg? n)  :negative
      (zero? n) :zero
      (< n 10)  :small
      :else     :big))
  (map classify [-1 0 5 100])

  (defn day-kind [day]
    (case day
      (:sat :sun) :weekend
      :weekday))

  (day-kind :sun)
  (day-kind :mon)

  (some-> {:user {:name "a"}} :user :name str/upper-case)
  (some-> {:user nil} :user :name str/upper-case))

;; Threading macros: write a pipeline left-to-right.
(comment
  ;; -> inserts the value as the FIRST argument.
  (-> {:name "jakub" :age 20}
      (assoc :active true)
      (update :age inc))

  ;; ->> inserts it as the LAST argument (good for sequence functions).
  (->> (range 10)
       (filter odd?)
       (map #(* % %))
       (reduce +))

  (macroexpand '(-> x (f 1) (g 2))))

;; Loops: there are no mutable counters, use recursion or sequence functions.
(comment
  (loop [i 0 acc []]
    (if (< i 5)
      (recur (inc i) (conj acc (* i i)))
      acc))

  (dotimes [i 3] (println "i =" i))
  (doseq [x [:a :b] y [1 2]] (println x y))

  (for [x (range 4) y (range 4) :when (< x y)] [x y]))
