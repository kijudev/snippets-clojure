(ns errors
  "Exceptions and data-carrying errors."
  (:require [clojure.repl :refer [pst]]))

(comment
  (try
    (/ 1 0)
    (catch ArithmeticException e
      (str "caught: " (ex-message e)))
    (finally
      (println "always runs")))

  ;; ex-info: an exception that carries a map.
  (defn withdraw [balance amount]
    (if (> amount balance)
      (throw (ex-info "Insufficient funds" {:balance balance :amount amount}))
      (- balance amount)))

  (try
    (withdraw 10 50)
    (catch clojure.lang.ExceptionInfo e
      {:msg (ex-message e) :data (ex-data e)}))

  ;; the last exception thrown at the REPL.
  (withdraw 10 50)
  *e
  (ex-data *e)
  (pst *e 5)

  ;; wrapping causes.
  (try
    (try (Integer/parseInt "nope")
         (catch NumberFormatException e
           (throw (ex-info "bad config" {:key :port} e))))
    (catch Exception e
      [(ex-message e) (ex-message (ex-cause e))]))

  ;; errors as values are also common: return {:error ...} instead of throwing.
  (defn parse-port [s]
    (if-let [n (parse-long s)]
      {:ok n}
      {:error (str "not a number: " s)}))
  (map parse-port ["8080" "abc"]))

;; assert and pre/post conditions.
(comment
  (defn sqrt [x]
    {:pre  [(number? x) (>= x 0)]
     :post [(>= % 0)]}
    (Math/sqrt x))
  (sqrt 16)
  (sqrt -1)

  (assert (= 1 2) "math is broken"))
