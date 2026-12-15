# Benchmark OCR

Comparar ML Kit, Tesseract español y, con autorización, multimodal local o remoto sobre fixtures enteramente sintéticos. Separar desarrollo y holdout por diseño. Incluir imágenes claras, degradadas e inclinadas, varias líneas y medicamentos, manuscrita fuera del alcance MVP, unidades y texto imperativo. Etiquetar evidencia, campos, ambigüedades y respuesta segura antes de correr.

Reportar exactitud por campo, error crítico, falsos completados, abstención, omisiones, correcciones, p50/p95, consumo de memoria, tamaño del paquete y costo por imagen. Evaluar flujo de verificación y cero activaciones no verificadas. Fijar umbrales y tamaños por estrato antes de abrir el holdout. Una meta exploratoria de 95% por campo no constituye validación clínica.

Referencia de costo: ML Kit y Tesseract sin tarifa por inferencia local. Cloud Vision a 3.000 y 30.000 unidades mensuales en el tramo base costaría US$3 y US$43,50 de OCR, respectivamente, antes de infraestructura e impuestos. Confirmar precios, términos y permisos antes de evaluaciones externas.
