# POM - Web Automation Project

Este proyecto contiene pruebas automatizadas para el sitio [SauceDemo](https://www.saucedemo.com/) utilizando **Selenium WebDriver**, **Java**, y **TestNG**, bajo el patrón de diseño **Page Object Model (POM)**.

## 🚀 Tecnologías usadas
- **Java**
- **Selenium WebDriver**
- **TestNG**
- **WebDriverManager**
- **SLF4J**
- **Maven**

## 📂 Estructura del proyecto
pom/

├── pages/ # Clases de Page Object (LoginPage, InventoryPage, CartPage, etc.)

└── tests/ # Clases de pruebas (PurchaseTest)


### 📃 Pages
- **BasePage** → Clase base que centraliza acciones repetitivas como `click()`, `type()`, y el manejo de `WebDriver`.
- **LoginPage** → Maneja el inicio de sesión.
- **InventoryPage** → Página principal con productos, carrito, y opción de logout.
- **CartPage** → Maneja los productos en el carrito de compras.
- **CheckoutInfoPage / CheckoutOverviewPage / CheckoutCompletePage** → Flujo del checkout.
- **PurchaseTest** → Clase principal de pruebas con los tres `@Test` a ejecutar.

## 🧪 Pruebas implemetadas
1. **purchaseRandomProduct**  
   - Inicia sesión con usuario válido.  
   - Añade un producto aleatorio al carrito.  
   - Completa el checkout con datos de usuario.  
   - Verifica que se muestre el mensaje de confirmación de compra.  

2. **removeThreeItemsFromCart**  
   - Inicia sesión con usuario válido.   
   - Añade tres productos al carrito.  
   - Verifica que el carrito tenga exactamente 3 items.  
   - Elimina todos los items.  
   - Verifica que el carrito quede vacío.  

3. **logOutFromPage**  
   - Inicia sesión con usuario válido.   
   - Abre el menú hamburguesa y hace logout.  
   - Verifica que se regresa correctamente a la pantalla de login.  


### 📑 Notas importanets
   - Se agregó manejo para cerrar el popup de cambio de contraseña de Chrome, que a veces interrumpe las pruebas y nio permite que terminen.
   - Las credenciales (username, password) y datos de checkout (firstName, lastName, zipCode) se inyectan como parámetros de TestNG (configurables en testng.xml).

### 🔬 Pruebas ejecutadas

<img width="930" height="471" alt="image" src="https://github.com/user-attachments/assets/a0c64421-cc5c-4baa-916b-ff3043a510a2" />

