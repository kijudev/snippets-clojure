(ns sequences
  "map / filter / reduce, laziness, transducers.")

(def nums [4 2 0 2 1 3 7])

(def people
  [{:name "Ala"   :age 31 :team :core}
   {:name "Bartek" :age 25 :team :web}
   {:name "Celina" :age 42 :team :core}
   {:name "Darek" :age 19 :team :web}])

;; The big three.
(comment
  (map inc nums)
  (map #(* % 2) nums)
  (map + [1 2 3] [10 20 30])
  (filter even? nums)
  (remove even? nums)
  (reduce + nums)
  (reduce + 100 nums)
  (reduce (fn [acc x] (assoc acc x (* x x))) {} [1 2 3]))

;; Everyday helpers.
(comment
  (take 3 nums)
  (drop 3 nums)
  (take-while #(< % 4) nums)
  (distinct nums)
  (sort nums)
  (sort > nums)
  (sort-by :age people)
  (sort-by :age > people)
  (group-by :team people)
  (partition 2 nums)
  (partition-all 3 nums)
  (partition-by even? nums)
  (interleave [:a :b :c] [1 2 3])
  (interpose ", " ["a" "b" "c"])
  (mapcat (fn [x] [x x]) [1 2 3])
  (keep #(when (odd? %) (* % 10)) nums)
  (some #(when (> % 5) %) nums)
  (every? number? nums)
  (map-indexed vector [:a :b :c])
  ((juxt first last count) nums)
  (max-key :age (first people) (second people))
  (apply max-key :age people))

;; A small data pipeline.
(comment
  (->> people
       (filter #(> (:age %) 20))
       (group-by :team)
       (map (fn [[team ps]] [team (map :name ps)]))
       (into {})))

;; Laziness: values are computed only when needed.
(comment
  (take 5 (range))
  (take 5 (iterate #(* 2 %) 1))
  (take 5 (repeat :x))
  (take 7 (cycle [:a :b]))
  (def fibs (map first (iterate (fn [[a b]] [b (+ a b)]) [0 1])))
  (take 15 fibs)

  ;; Side effects inside lazy seqs run later, or never.
  (def lazy (map #(do (println "computing" %) %) [1 2 3]))
  (first lazy)
  (doall lazy)

  ;; Use mapv / filterv / into [] when you want a concrete vector now.
  (mapv inc nums))

;; Transducers: a transformation without a specific input/output.
(comment
  (def xf (comp (filter even?) (map inc) (take 10)))

  (into [] xf (range 100))
  (transduce xf + 0 (range 100))
  (sequence xf (range 100))
  (into #{} (map :team) people)

  ;; Note that comp of transducers runs left to right.
  (into [] (comp (map inc) (filter even?)) (range 10)))
