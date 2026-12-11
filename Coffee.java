public class Coffee extends MenuItem {
    private String category;
    private String recipeInfo;
    private String defaultMilk;
    private String allergenInfo;

    private String size;
    private String selectedMilk;
    private boolean hasCaramel;
    private boolean hasVanilla;
    private boolean hasExtraShot;

    public Coffee(String name, double basePrice, String category, String recipeInfo, String defaultMilk, String allergenInfo) {
        super(name, basePrice);
        this.category = category;
        this.recipeInfo = recipeInfo;
        this.defaultMilk = defaultMilk;
        this.allergenInfo = allergenInfo;
        this.size = "Tall";
        this.selectedMilk = defaultMilk;
    }

    public String getCategory() {
        return category;
    }
    public String getRecipeInfo() {
        return recipeInfo;
    }

    public String getDefaultMilk() {
        return defaultMilk;
    }

    public String getAllergenInfo() {
        return allergenInfo;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSelectedMilk() {
        return selectedMilk;
    }

    public void setSelectedMilk(String selectedMilk) {
        this.selectedMilk = selectedMilk;
    }

    public boolean isHasCaramel() {
        return hasCaramel;
    }

    public void setHasCaramel(boolean hasCaramel) {
        this.hasCaramel = hasCaramel;
    }

    public boolean isHasVanilla() {
        return hasVanilla;
    }

    public void setHasVanilla(boolean hasVanilla) {
        this.hasVanilla = hasVanilla;
    }

    public boolean isHasExtraShot() {
        return hasExtraShot;
    }

    public void setHasExtraShot(boolean hasExtraShot) {
        this.hasExtraShot = hasExtraShot;
    }

    @Override
    public double calculatePrice() {
        double total = getBasePrice();

        if ("Grande".equals(size)) {
            total += 50.0;
        } else if ("Venti".equals(size)) {
            total += 60.0;
        }
        if ("Badem Sütü".equals(selectedMilk) || "Yulaf Sütü".equals(selectedMilk)) {

                total += 40.0;
            }
            if (hasCaramel) total += 20.0;
            if (hasVanilla) total += 20.0;
            if (hasExtraShot) total += 25.0;
            return total;
        }
        @Override
        public String toString () {
            String extras = "";
            if (hasCaramel) extras += "Karamel";
            if (hasVanilla) extras += "Vanilya";
            if (hasExtraShot) extras += " Extra Shot";
            return getName() + " (" + size + ", " + selectedMilk + extras + ") - " + calculatePrice() + " TL";
        }


    }

