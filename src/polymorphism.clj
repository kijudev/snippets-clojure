(ns polymorphism
  "Multimethods, protocols, records.")

;; Records: maps with a name and fast fields.
(comment
  (defrecord Point [x y])
  (def p (->Point 1 2))
  (map->Point {:x 5 :y 6})
  (:x p)
  (assoc p :z 3)        ; still a Point, with an extra key
  (dissoc p :x)         ; removing a field turns it into a plain map
  (instance? Point p)
  (= p {:x 1 :y 2}))    ; false: a record is not equal to a plain map

;; Protocols: dispatch on the type of the first argument.
(comment
  (defprotocol Shape
    (area [s])
    (perimeter [s]))

  (defrecord Circle [r]
    Shape
    (area [_] (* Math/PI r r))
    (perimeter [_] (* 2 Math/PI r)))

  (defrecord Rect [w h]
    Shape
    (area [_] (* w h))
    (perimeter [_] (* 2 (+ w h))))

  (map area [(->Circle 1) (->Rect 2 3)])

  ;; Extend existing types, even Java ones, without touching them.
  (extend-protocol Shape
    Number
    (area [n] (* n n))
    (perimeter [n] (* 4 n)))
  (area 5)

  ;; Reify: an anonymous one-off implementation.
  (def unit (reify Shape (area [_] 1) (perimeter [_] 4)))
  (area unit)
  (satisfies? Shape unit))

;; Multimethods: dispatch on any function of the arguments.
(comment
  (defmulti speak :kind)
  (defmethod speak :dog [_] "Woof")
  (defmethod speak :cat [a] (str (:name a) " ignores you"))
  (defmethod speak :default [_] "...")
  (map speak [{:kind :dog} {:kind :cat :name "Filemon"} {:kind :fish}])

  (defmulti fib identity)
  (defmethod fib 0 [_] 0)
  (defmethod fib 1 [_] 1)
  (defmethod fib :default [n] (+ (fib (- n 1)) (fib (- n 2))))
  (fib 12)

  ;; Dispatch on several things at once.
  (defmulti collide (fn [a b] [(:type a) (:type b)]))
  (defmethod collide [:asteroid :ship] [_ _] "ship destroyed")
  (defmethod collide [:ship :ship] [_ _] "bounce")
  (defmethod collide :default [_ _] "nothing")
  (collide {:type :asteroid} {:type :ship})

  ;; Ad-hoc hierarchies.
  (derive ::square ::rectangle)
  (defmulti sides :shape)
  (defmethod sides ::rectangle [_] 4)
  (sides {:shape ::square})
  (isa? ::square ::rectangle))
