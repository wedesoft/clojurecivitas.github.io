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
   "(let [canvas (js/document.getElementById \"canvas\")
      context (.getContext canvas \"2d\")]
  (set! (.-strokeStyle context) \"#2563eb\")
  (set! (.-lineWidth context) 4)
  (.beginPath context)
  (.moveTo context 40 40)
  (.lineTo context 560 260)
  (.stroke context))"]
  [:button#run-button.btn.btn-primary.mt-2
   {:onClick "run()"}
   "Run"]
  [:canvas#canvas.mt-2
   {:width 640
    :height 400
    :style {:width "100%"
            :height "50%"
            :border "1px solid #ccc"}}]
  [:div#output.mt-2 {:role "status"}]])

^:kindly/hide-code
(kind/scittle
 '(do
    (defn run []
      (let [code (.-value (js/document.getElementById "code"))
            output-elem (js/document.getElementById "output")
            canvas (js/document.getElementById "canvas")
            context (.getContext canvas "2d")]
        (try
          (.clearRect context 0 0 (.-width canvas) (.-height canvas))
          (let [result (js/scittle.core.eval_string code)]
            (set! (.-textContent output-elem) (str result)))
          (catch :default e
            (set! (.-textContent output-elem)
                  (str "Error: " (.-message e)))))))
    (set! (.-run js/window) run)))
