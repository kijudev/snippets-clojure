(ns collections
  "Vectors, lists, maps, sets. All immutable: every 'change' returns a new value."
  (:require [clojure.set :as set]))

;; Vectors: indexed, add at the end.
(comment
  (def v [10 20 30])
  (v 0)              ; a vector is a function of its index
  (get v 5 :missing) ; safe lookup with default
  (conj v 40)        ; append
  (assoc v 1 :x)     ; replace by index
  (pop v)
  (subvec v 1)
  v                  ; unchanged
  (count v)
  (peek v))

;; Lists: linked, add at the front. Mostly used for code, not data.
(comment
  (def l '(1 2 3))
  (conj l 0)
  (first l)
  (rest l)
  (cons 0 l))

;; Maps.
(comment
  (def m {:name "jakub" :age 20})
  (:name m)            ; keywords look themselves up
  (m :age)             ; maps are functions too
  (get m :email "n/a")
  (assoc m :email "a@b.c")
  (dissoc m :age)
  (update m :age inc)
  (merge m {:age 21 :city "Kraków"})
  (keys m)
  (vals m)
  (contains? m :name)
  (select-keys m [:name])
  (update-vals m str)
  (into {} (filter (fn [[_k v]] (string? v)) m))

  ;; A map is a seq of [key value] entries.
  (seq m)
  (map key m))

;; Sets.
(comment
  (def s #{:a :b :c})
  (s :a)          ; returns the element or nil, handy as a predicate
  (s :z)
  (conj s :d)
  (disj s :a)
  (set/union s #{:x})
  (set/intersection s #{:a :x})
  (set/difference s #{:a})
  (filter #{:a :c} [:a :b :c :a]))

;; Nested data.
(comment
  (def db {:users [{:name "Karol" :langs #{:clj}}
                   {:name "Stanisław" :langs #{:java}}]})

  (get-in db [:users 0 :name])
  (assoc-in db [:users 1 :name] "Staś")
  (update-in db [:users 0 :langs] conj :rust)
  (mapv :name (:users db)))

;; One interface for everything: conj, into, count, seq, empty.
(comment
  (conj [1 2] 3)        ; end of a vector
  (conj '(1 2) 3)       ; front of a list
  (conj #{1 2} 3)
  (conj {:a 1} [:b 2])

  (into [] '(1 2 3))
  (into #{} [1 1 2 2])
  (into {} [[:a 1] [:b 2]])
  (into (sorted-map) {:c 3 :a 1 :b 2})
  (sorted-set 5 1 3)

  (zipmap [:a :b :c] [1 2 3])
  (frequencies "mississippi"))

;; Structural sharing: "copies" are cheap, the old value is never touched.
(comment
  (def big (vec (range 1000000)))
  (def big2 (assoc big 0 :changed))
  [(first big) (first big2)]
  (identical? (peek big) (peek big2))) ; the same object is shared
