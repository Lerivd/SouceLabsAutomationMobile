Feature: Proceso de Carga de Productos - Sauce Labs

  @Cart
  Scenario Outline: Productos cargados con éxito
    Given estoy en la aplicacion de Sauce Labs
    And valido que carguen correctamente los productos en la galeria
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente
    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt - T-Shirt | 1        |
      | Sauce Labs Bike Light     | 2        |