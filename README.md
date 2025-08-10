# 💱 Conversor de Monedas - Práctica Java

Proyecto de consola que convierte divisas usando ExchangeRate-API realizado para ONE.

## 🌟 Funcionalidades Principales

✔ **Conversión en tiempo real** entre +160 monedas (USD, EUR, COP, MXN, etc.)  
✔ **Interfaz de consola** interactiva con mensajes claros  
✔ **Historial automático** de las últimas conversiones realizadas  
✔ **Validación** de códigos de moneda y cantidades  
✔ **Formateo profesional** de resultados (separadores de miles)  
✔ **Configuración fácil** con archivo centralizado  

## 🔄 Flujo del Programa
1. Ingresa moneda origen (ej: `USD`)
2. Ingresa moneda destino (ej: `COP`)
3. Introduce la cantidad a convertir
4. Espera al resultado
5. Elige continuar o salir

## 📋 Requisitos

- Java 11+
- Gson (para parsear JSON)

## ⚙️ Configuración

1. Obtén tu API Key gratis en:  

   🔗 [https://www.exchangerate-api.com/](https://www.exchangerate-api.com/)

2. Crea/actualiza `ApiConfig.java`:
   
```java
public class ApiConfig {
    // ¡Reemplaza con tu API Key real!
    public static final String API_KEY = "tu_api_key_aqui"; 
    public static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
}
```
