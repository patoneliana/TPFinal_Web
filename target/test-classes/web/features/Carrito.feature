@Carrito
Feature: Carrito de compras

  Background:
    Given el usuario ingresa con usuario standard_user y contraseña secret_sauce
    And el usuario hace click en el boton "Login"
    Then se verifica que el usuario este en el home page

   @Smoke @Agregar_producto
  Scenario: Agregar un producto al carrito
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    Then se verifica el carrito

  @Smoke @Eliminar_producto
  Scenario: Eliminar un producto
    Given el usuario agrega el producto "Sauce Labs Backpack" al carrito
    When el usuario hace click en el botón "Remove"
    Then se verifica el carrito

  @Regression @Compra_completada
  Scenario: Compra completada exitosa
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And el usuario inicia el checkout
    And el usuario completa los datos personales nombre Eliana apellido Paton codigo 4139
    #When el usuario hace click en el boton Continue
    Then el usuario visualiza el resumen de la compra
    And el resumen de compra es el correcto
    And el usuario visualiza el mensaje de compra exitosa
#And el usuario completa los datos personales nombre Eliana apellido Paton codigo 4139

  @Smoke @Compra_fallida_codPostal
  Scenario: Compra fallida codigo postal
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And el usuario inicia el checkout
    And el usuario completa los datos personales nombre Betzy apellido Gonzales codigo -1
   # When el usuario hace click en el boton "Continue"
    Then el usuario visualiza el mensaje de error "Error: Postal Code is required"
  Scenario: Compra fallida nombre incompleto

  @Smoke @Compra_fallida_nombre
  Scenario: Compra fallida por nombre incompleto
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And el usuario inicia el checkout
    And el usuario completa los datos personales nombre -1 apellido Saire codigo 753
    #When el usuario hace click en el boton "Continue"
    Then el usuario visualiza el mensaje de error "Error: First Name is required"

