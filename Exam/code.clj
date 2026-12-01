(ns myprogram
  (:import [java.util ArrayList HashMap]))

(println "Absolute Value:" (Math/abs -42))
(println "Power:" (Math/pow 2 10))

(def myList (ArrayList.))

(.add myList "Go")
(.add myList "Clojure")
(.add myList "Kotlin")

(println "List Size:" (.size myList))
(println "First Element:" (.get myList 0))

(def myMap (HashMap.))

(.put myMap "id" 101)

(println "ID:" (.get myMap "id"))

(def myVector (vec myList))

(println "Vector:")
(prn myVector)
