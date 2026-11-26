(ns scratch.core-test
  (:require [clojure.test :refer [deftest is]]
            [scratch.core :as core]))

(deftest greet-test
  (is (= "Hello, you!" (core/greet "you"))))
