(ns top.kzre.helloclojure.core
  (:require [top.kzre.helloclojure.util :as u]
            [clojure.data.json :as json]))

(defn -main [& _]
  (println (json/write-str {:msg (u/greet "clojure")})))