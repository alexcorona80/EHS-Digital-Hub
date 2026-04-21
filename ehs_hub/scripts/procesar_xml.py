import sys
import xml.etree.ElementTree as ET
import json
import os


def extraer_datos_ehs(ruta_xml):
    try:
        # Verificamos que el archivo exista antes de procesar
        if not os.path.exists(ruta_xml):
            return json.dumps({"error": f"Archivo no encontrado en: {ruta_xml}"})

        tree = ET.parse(ruta_xml)
        root = tree.getroot()

        # Definición de namespaces del SAT encontrados en tu archivo
        ns = {
            'cfdi': 'http://www.sat.gob.mx/cfd/4',
            'tfd': 'http://www.sat.gob.mx/TimbreFiscalDigital'
        }

        # 1. Extraer Emisor (Atributo Nombre en el nodo cfdi:Emisor)
        emisor_nodo = root.find('cfdi:Emisor', ns)
        emisor = emisor_nodo.get('Nombre') if emisor_nodo is not None else "No detectado"

        # 2. Extraer Fecha y Total (Atributos del nodo raíz)
        fecha = root.get('Fecha') if root.get('Fecha') else "Sin fecha"
        total_str = root.get('Total') if root.get('Total') else "0.0"

        try:
            total = float(total_str)
        except ValueError:
            total = 0.0

        # 3. Extraer Manifiesto (Ubicado en Addenda -> AdditionalInformation)
        manifiesto = "No encontrado"
        # Buscamos de forma recursiva el nodo AdditionalInformation
        info_adicional = root.find('.//AdditionalInformation')
        if info_adicional is not None:
            # Buscamos la referencia tipo LEY01 que contiene el texto del manifiesto
            ref = info_adicional.find('.//referenceIdentification[@type="LEY01"]')
            if ref is not None and ref.text:
                # Limpiamos el texto para obtener solo el folio
                manifiesto = ref.text.replace("MANIFIESTOS: ", "").strip(",")

        # Diccionario final con llaves que coinciden con los campos de Java
        datos = {
            "emisor": emisor,
            "fechaXml": fecha,
            "total": total,
            "manifiesto": manifiesto,
            "status": "Procesado exitosamente"
        }

        return json.dumps(datos, indent=4)

    except Exception as e:
        return json.dumps({"error": str(e)})


if __name__ == "__main__":
    # Verificamos que se reciba la ruta como argumento desde Java
    if len(sys.argv) > 1:
        resultado = extraer_datos_ehs(sys.argv[1])
        print(resultado)
    else:
        print(json.dumps({"error": "No se proporcionó la ruta del archivo XML"}))