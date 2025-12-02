(ns tp2_gm.core
    (:gen-class)
    (:require [clojure.string :as str]))

;; Configuración
(def ^:const tamanio-default 100)
(def ^:const margen-svg 20.0)
(def ^:const stroke-width-svg 10)
(def ^:const stroke-color-svg "black")
(def ^:const angulo-inicial (/ Math/PI 2)) ; 90 grados en radianes

; recibe un ángulo en grados y lo convierte a radianes
(defn grados-a-rad [grados]
      (* grados (/ Math/PI 180)))

; recibe un archivo .sl y devuelve un map con claves (ángulo axioma y reglas-map)
; con valores (ángulo en radianes, axioma y map de todas las reglas pasadas)
(defn leer-archivo-sl [archivo-sl]
  (let [[angulo axioma & reglas] (str/split-lines (slurp archivo-sl))]
    (if (and angulo axioma)
      (let [reglas-map (into {}
                             (map (fn [linea]
                                    (let [[key value] (str/split linea #" ")]
                                      [(first key) value]))
                                  reglas))]
        {:angulo (grados-a-rad (Double/parseDouble angulo))
         :axioma axioma
         :reglas-map reglas-map})
      (throw (ex-info "El archivo debe tener al menos un ángulo y un axioma" {})))))

; recibe la cadena actual y las reglas, y aplica a la cadena actual
; las reglas y después convierte la cadena en str
(defn aplicar-reglas [cadena-actual reglas]
      (apply str (map #(get reglas % (str %)) cadena-actual)))

; recibe el axioma, las reglas y la cantidad de iteraciones,
; aplican veces y devuelve el resultado de las en aplicaciones
(defn aplicar-reglas-n-veces [axioma reglas n]
      (nth (iterate #(aplicar-reglas % reglas) axioma) n))

; recibe el estado actual y el ángulo que se leyó del archivo
; y actualiza el ángulo sumando/restando el ángulo por default
(defn actualizar-angulo [estado angulo-default]
      (assoc estado :angulo (- (:angulo estado) angulo-default)))

; recibe el estado y actualiza la posición en una unidad
; en el ángulo dado
(defn actualizar-estado [estado]
      (let [dx (Math/cos (:angulo estado))
            dy (Math/sin (:angulo estado))
            nueva-x (+ (:x estado) dx)
            nueva-y (- (:y estado) dy)]
           (-> estado
               (assoc :x nueva-x)
               (assoc :y nueva-y))))

; recibe angulo, estado, pila, movimientos e instrucción y devuelve
; una nueva pila con el estado actual apilado
(defn push-estado [estado pila movimientos inst-pendiente]
  [estado (conj pila estado) movimientos inst-pendiente])

; recibe angulo, estado, pila, movimientos e instrucción y devuelve
; el estado anterior y desapila el primer estado de la pila
(defn pop-estado [estado pila movimientos inst-pendiente]
  [(peek pila) (pop pila) movimientos inst-pendiente])

; recibe angulo, estado, pila, movimientos e instrucción y devuelve estado con ángulo rotado
(defn rotar [ang-def estado pila movimientos inst-pendiente]
  [(actualizar-angulo estado ang-def) pila movimientos inst-pendiente])

; recibe estado, pila, movimientos e instrucción pendiente y devuelve el estado y movimientos actualizados
(defn avanzar-pincel-abajo [estado pila movimientos inst-pendiente]
  (let [estado-nuevo (actualizar-estado estado)]
  [estado-nuevo pila (conj movimientos [estado estado-nuevo]) inst-pendiente]))

; recibe estado, pila, movimientos e instrucción pendiente y devuelve el estado actualizado
(defn avanzar-pincel-arriba [estado pila movimientos inst-pendiente]
  (let [estado-nuevo (actualizar-estado estado)]
    [estado-nuevo pila movimientos inst-pendiente]))

; recibe el angulo default del archivo .sl y genera un map
; que tiene como clave las instrucciones y el valor la función correspodiente
; para las funciones que necesitan ángulo asocian el ángulo como primer parámetro
(defn map-ins [angulo-default]
  {\[ push-estado
   \] pop-estado
   \+ (partial rotar angulo-default)
   \- (partial rotar (- angulo-default))
   \| (partial rotar Math/PI)
   \F avanzar-pincel-abajo
   \G avanzar-pincel-abajo
   \f avanzar-pincel-arriba
   \g avanzar-pincel-arriba})

; recibe la regla resultante y el ángulo por default, decodifica
; la regla regla resultado en forma de
; x y inicio  x y fin
; [[{:x :y} {:x :y}]
;  [{:x :y} {:x :y}]
;  [{:x :y} {:x :y}]
;   ... ]
(defn decodificar-rutas [regla-resultante angulo-default]
  (let [map-instrucciones (map-ins angulo-default)]
      (loop [estado {:x 0 :y 0 :angulo angulo-inicial}
             pila-estados '()
             movimientos []
             instrucciones-pendientes (seq regla-resultante)]
            (if (empty? instrucciones-pendientes)
              movimientos
              (let [instruccion (first instrucciones-pendientes)
                    instruccion-pendiente (rest instrucciones-pendientes)
                    funcion-a-aplicar (get map-instrucciones instruccion
                                            (fn [estado pila movs ins-pen] [estado pila movs ins-pen]))
                    [estado-nuevo pila-nuevo movs-nuevo ins-nuevo] (funcion-a-aplicar estado pila-estados movimientos instruccion-pendiente)]
                (recur estado-nuevo pila-nuevo movs-nuevo ins-nuevo))))))

; recibe una línea representada como vector(inicio y fin) donde cada punto es un map con claves:x:y.
; devuelve un string con la línea en SVG.
(defn linea-a-svg [[inicio fin]]
      (format "<line x1=\"%f\" y1=\"%f\" x2=\"%f\" y2=\"%f\" stroke=\"%s\" stroke-width=\"%d\" stroke-linecap=\"square\" />"
              (double (:x inicio))
              (double (:y inicio))
              (double (:x fin))
              (double (:y fin))
              stroke-color-svg
              stroke-width-svg))


; recibe un punto con coordenadas {:x x, :y y} y un factor de tamanio.
; devuelve un nuevo punto multiplicando x e y por el valor dado
(defn tamanio-punto [{:keys [x y]} tamanio]
  {:x (* x tamanio) :y (* y tamanio)})

; recibe una línea representada como vector de dos puntos y un factor de tamanio.
; devuelve una nueva línea con ambos puntos con su respectivo tamanio.
(defn tamanio-linea [[inicio fin] tamanio]
  [(tamanio-punto inicio tamanio) (tamanio-punto fin tamanio)])

;recibe un conjunto de líneas cada una con puntos de inicio y fin.
;calcula y devuelve un map con las coordenadas mínimas y máximas en x e y.
(defn calcular-limites [lineas]
  (let [todas-las-x (mapcat (fn [[inicio fin]] [(:x inicio) (:x fin)]) lineas)
        todas-las-y (mapcat (fn [[inicio fin]] [(:y inicio) (:y fin)]) lineas)]
    {:min-x (apply min todas-las-x)
     :max-x (apply max todas-las-x)
     :min-y (apply min todas-las-y)
     :max-y (apply max todas-las-y)}))

;genera un archivo SVG con el nombre dado, a partir de un conjunto de líneas.
;aplica el tamanio a las líneas, calcula los límites para el tamaño del SVG
;y escribe el SVG en el archivo dado.
(defn generar-svg [nombre-archivo lineas tamanio]
(let [lineas-tamanio (map #(tamanio-linea % tamanio) lineas)
      {:keys [min-x max-x min-y max-y]} (calcular-limites lineas-tamanio)
      margen margen-svg
      width (+ (- max-x min-x) (* 2 margen))
      height (+ (- max-y min-y) (* 2 margen))
      viewbox-str (format "%f %f %f %f" (double (- min-x margen))  (double (- min-y margen)) (double width) (double height))
      contenido-svg (str "<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n"
                         "<svg xmlns=\"http://www.w3.org/2000/svg\" version=\"1.1\" "
                         "viewBox=\"" viewbox-str "\">\n"
                         (clojure.string/join "\n" (map linea-a-svg lineas-tamanio))
                         "\n</svg>")]

  (spit nombre-archivo contenido-svg)))

(defn -main [& args]
  (try
    (if (< (count args) 3)
      (throw (ex-info "Uso: archivo.sl iteraciones archivo.svg" {})))
    (let [[archivo-sl iteraciones-str archivo-svg] args
          archivo-sl-path (let [f (java.io.File. archivo-sl)]
                            (if (.exists f)
                              archivo-sl
                              (str "resources/" archivo-sl)))
          iteraciones (let [n (try
                                (Integer/parseInt iteraciones-str)
                                (catch Exception _
                                  (throw (ex-info "La cantidad de iteraciones debe ser un número entero" {}))))]
                        (if (<= n 0)
                          (throw (ex-info "La cantidad de iteraciones debe ser un entero positivo" {}))
                          n))
          descripcion-sl (leer-archivo-sl archivo-sl-path)
          regla-resultante (aplicar-reglas-n-veces
                             (:axioma descripcion-sl)
                             (:reglas-map descripcion-sl)
                             iteraciones)
          cola-de-rutas (decodificar-rutas regla-resultante
                                           (:angulo descripcion-sl))]
      (generar-svg archivo-svg cola-de-rutas tamanio-default)
      (println (str "Archivo SVG generado: " archivo-svg)))
    (catch clojure.lang.ExceptionInfo e
      (println "Error:" (.getMessage e)))))