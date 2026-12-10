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
      context (.getContext canvas \"2d\")
      cx (/ (.-width canvas) 2)
      cy (/ (.-height canvas) 2)
      radius 150
      segments 120
      started (js/performance.now)
      last (atom 0)
      point (fn [i]
              (let [angle (* (/ i segments) (* 2 js/Math.PI))]
                [(+ cx (* radius (js/Math.cos angle)))
                 (+ cy (* radius (js/Math.sin angle)))]))
      draw! (fn draw! [now]
              (let [upto (js/Math.floor
                          (* segments (js/Math.min 1 (/ (- now started) 4000))))
                    from (deref last)]
                (when (pos? (- upto from))
                  (.beginPath context)
                  (.moveTo context (first (point from)) (second (point from)))
                  (doseq [i (range (inc from) (inc upto))]
                    (let [[x y] (point i)]
                      (.lineTo context x y)))
                  (.stroke context)
                  (reset! last upto))
                (if (not= upto segments)
                  (set! (.-lagrangeAnimationFrame js/window)
                        (js/requestAnimationFrame draw!))
                  (set! (.-lagrangeAnimationFrame js/window) nil))))]
  (set! (.-strokeStyle context) \"#2563eb\")
  (set! (.-lineWidth context) 4)
  (set! (.-lineCap context) \"round\")
  (set! (.-lineJoin context) \"round\")
  (set! (.-lagrangeAnimationFrame js/window)
        (js/requestAnimationFrame draw!))
  \"Drawing a circle over four seconds...\")"]
  [:div.mt-2
   [:button#play-button.btn.btn-primary.me-2
    {:onClick "playCircle()"}
    "Play"]
   [:button#reset-button.btn.btn-secondary
    {:onClick "resetCanvas()"}
    "Reset"]]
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
    (defn cancel-animation! []
      (when-let [frame (.-lagrangeAnimationFrame js/window)]
        (js/cancelAnimationFrame frame))
      (set! (.-lagrangeAnimationFrame js/window) nil))
    (defn clear-canvas! []
      (let [canvas (js/document.getElementById "canvas")
            context (.getContext canvas "2d")]
        (.clearRect context 0 0 (.-width canvas) (.-height canvas))))
    (defn reset-canvas! []
      (cancel-animation!)
      (clear-canvas!)
      (set! (.-textContent (js/document.getElementById "output")) ""))
    (defn play-circle! []
      (reset-canvas!)
      (let [code (.-value (js/document.getElementById "code"))
            output-elem (js/document.getElementById "output")]
        (try
          (let [result (js/scittle.core.eval_string code)]
            (set! (.-textContent output-elem) (str result)))
          (catch :default e
            (set! (.-textContent output-elem)
                  (str "Error: " (.-message e)))))))
    (set! (.-playCircle js/window) play-circle!)
    (set! (.-resetCanvas js/window) reset-canvas!)))
