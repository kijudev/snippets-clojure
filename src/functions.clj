(ns functions
  "Defining, combining and destructuring."
  (:require [clojure.string :as str]))

;; Arities.
(comment
  (defn area
    ([a] (area a a))
    ([a b] (* a b)))
  (area 3)
  (area 3 4)

  (defn sum-all [& xs]
    (apply + xs))
  (sum-all 1 2 3 4)

  (defn greet
    "Docstrings go before the args."
    [name & {:keys [greeting] :or {greeting "Hi"}}]
    (str greeting ", " name))
  (greet "Ola")
  (greet "Ola" :greeting "Cześć"))

;; Functions are values.
(comment
  (def twice (fn [f x] (f (f x))))
  (twice inc 5)

  (def add5 (partial + 5))
  (add5 10)

  (def shout (comp str/upper-case #(str % "!")))
  (shout "hej")

  ((complement even?) 3)
  ((constantly 42) :whatever)
  (identity :x)
  (apply str ["a" "b" "c"])

  ;; Closures capture their surroundings.
  (defn make-counter-fn [start]
    (fn [n] (+ start n)))
  ((make-counter-fn 100) 1))

;; Destructuring: pull values out of data in the binding itself.
(comment
  ;; sequential
  (let [[a b & more] [1 2 3 4 5]]
    {:a a :b b :more more})

  (let [[_ [x y]] [:point [3 4]]]  ; nested
    (+ x y))

  ;; maps
  (let [{:keys [name age] :or {age 0} :as whole} {:name "Ala"}]
    [name age whole])

  (let [{{:keys [city]} :address} {:address {:city "Gdańsk"}}]
    city)

  ;; works in function args too
  (defn describe [{:keys [name langs]}]
    (str name " writes " (str/join ", " (map clojure.core/name langs))))
  (describe {:name "Karol" :langs [:clj :rust]})

  ;; map entries
  (for [[k v] {:a 1 :b 2}] (str k "=" v)))

;; Recursion.
(comment
  (defn fact [n]
    (if (<= n 1) 1 (*' n (fact (dec n)))))  ; *' auto-promotes to BigInt
  (fact 25)

  ;; Recur reuses the stack frame, so it never overflows.
  (defn fact-tail [n]
    (loop [n n acc 1]
      (if (<= n 1) acc (recur (dec n) (*' acc n)))))
  (fact-tail 1000)

  ;; Memoize caches results by argument.
  (def slow-fib
    (fn [n] (if (< n 2) n (+ (slow-fib (- n 1)) (slow-fib (- n 2))))))
  (time (slow-fib 30))
  (def fast-fib
    (memoize (fn [n] (if (< n 2) n (+ (fast-fib (- n 1)) (fast-fib (- n 2)))))))
  (time (fast-fib 90)))
