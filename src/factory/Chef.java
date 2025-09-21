package factory;

public class Chef {
    private Ingredient ingredient;
    private Dish dish;

    public Chef(DishFactory factory) {
        this.ingredient = factory.createIngredient();
        this.dish = factory.createDish();
    }

    public void makeMeal() {
        ingredient.prepare();
        dish.cook();
    }
}
