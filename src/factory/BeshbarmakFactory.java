package factory;

public class BeshbarmakFactory implements DishFactory {
    public Ingredient createIngredient() {
        return new BeshbarmakIngredient();
    }
    public Dish createDish() {
        return new BeshbarmakDish();
    }
}
