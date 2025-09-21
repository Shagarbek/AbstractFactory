package factory;

public class BauyrsaqFactory implements DishFactory {
    public Ingredient createIngredient() {
        return new BauyrsaqIngredient();
    }
    public Dish createDish() {
        return new BauyrsaqDish();
    }
}
