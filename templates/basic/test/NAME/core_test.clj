(ns NAME.core-test
  (:require [clojure.test :refer [deftest is]]
            [NAME.core :as core]))

(deftest greet-test
  (is (= "Hello, you!" (core/greet "you"))))
