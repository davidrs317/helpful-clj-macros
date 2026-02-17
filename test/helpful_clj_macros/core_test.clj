(ns helpful-clj-macros.core-test
  (:require [clojure.test :refer :all]
            [helpful-clj-macros.core :as core]))

(deftest test-sum
  (is (= 3 (core/sum 1 2))))
