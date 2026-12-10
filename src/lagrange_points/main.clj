^{:kindly/hide-code true
  :kindly/options {:html/deps [:scittle]}
  :clay             {:title  "Simulation of Motion near Lagrange Points"
                     :external-requirements []
                     :quarto {:author   [:janwedekind]
                              :draft    true
                              :description "Simulation of how space objects move near the Lagrange points of a two body system"
                              :image    "lagrange.png"
                              :type     :post
                              :date     "2026-12-10"
                              :category :ml
                              :tags     [:physics :gravitation :lagrange-points :simulation]}}}


(ns lagrange-points.main
    (:require [scicloj.kindly.v4.kind :as kind]))

;; # Simulation of Motion near Lagrange Points
;;
;; Test: [Lagrange](https://en.wikipedia.org/wiki/Lagrange_point)

^:kindly/hide-code
(kind/hiccup
 [:div
  [:textarea#code.form-control.font-monospace
   {:rows 20
    :style {:width "100%"}}
   "(defn primes [i p]
  (if (some #(zero? (mod i %)) p)
    (recur (inc i) p)
    (cons i (lazy-seq (primes (inc i) (conj p i))))))

(take 100 (primes 2 []))"]
  [:button#run-button.btn.btn-primary.mt-2
   {:onClick "run()"}
   "Run"]
  [:pre#output.mt-2]])

^:kindly/hide-code
(kind/scittle
 '(do
    (defn run []
      (let [code (.-value (js/document.getElementById "code"))
            output-elem (js/document.getElementById "output")]
        (try
          (let [result (js/scittle.core.eval_string code)]
            (set! (.-textContent output-elem) (str result)))
          (catch :default e
            (set! (.-textContent output-elem)
                  (str "Error: " (.-message e)))))))
    (set! (.-run js/window) run)))
