(ns scratch.core)

(def nums [4 2 0 2 1 3 7])
(def pairs {:a 6 :b 7})

(nums 1)

(:a pairs)
(pairs :a)

(def nested {:name "jakub"
             :friends [{:name "Karol"}
                       {:name "Stanislaw"}]})

(get-in nested [:friends 0 :name])
(get-in nested [:friends 1 :name])

(defrecord Point [x y])

(def p (->Point 1 2))
(assoc p :z 3)

(reduce conj [] (range 12))

(defn area-rect
  ([a] (area-rect a a))
  ([a b] (* a b)))

(area-rect 2)
(area-rect 3 4)

(map inc nums)
(map #(* % 2) nums)
(filter even? (range 10))
(reduce + 0 nums)

(into {} (map (fn [n] [(* 2 n) n]) nums))

(frequencies "aaabbbc")

(into {} (map vector [1 2] [10 20]))
(zipmap [1 2 3] [10, 20, 30])

(def user {:name "jakub" :age 20 :country "poland"})

(-> user (assoc :active true) (update :age inc))

(def cool-transformation (comp (filter even?) (map inc) (take 10)))

(into [] cool-transformation (range 100))
(transduce cool-transformation + 0 (range 100))

(defmulti fib identity)
(defmethod fib 1 [_] 1)
(defmethod fib 2 [_] 1)
(defmethod fib :default [n] (+ (fib (- n 1)) (fib (- n 2))))

(fib 12)

