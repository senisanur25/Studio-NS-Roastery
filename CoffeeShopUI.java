import javax.swing.*;

public class CoffeeShopUI {
    public JPanel mainPanel;
    private JButton onaylaButton;
    private JRadioButton ventiRadioButton;
    private JTextArea orderSummaryArea;
    private JButton sepeteEkleButton;
    private JRadioButton grandeRadioButton;
    private JRadioButton tallRadioButton;
    private JCheckBox extraShotCheckBox;
    private JComboBox categoryComboBox;
    private JComboBox comboBox3;
    private JLabel recipeLabel;
    private JLabel allergenLabel;
    private JComboBox coffeComboBox;
    private JTextField textField1;

    private Order currentOrder = new Order("Misafir");

    public CoffeeShopUI() {
        ButtonGroup sizeGroup = new ButtonGroup();
        sizeGroup.add(tallRadioButton);
        sizeGroup.add(grandeRadioButton);
        sizeGroup.add(ventiRadioButton);
        tallRadioButton.setSelected(true);

        comboBox3.addItem("Tam Yağlı Süt");
        comboBox3.addItem("Yulaf Sütü");
        comboBox3.addItem("Badem Sütü");

        categoryComboBox.addItem("Sıcak Kahveler");
        categoryComboBox.addItem("Soğuk Kahveler");

        coffeComboBox.addItem(new Coffee("Caffè Latte", 90.0, "Sıcak Kahveler", "Espresso + Süt", "Tam Yağlı Süt", "Süt"));
        coffeComboBox.addItem(new Coffee("Americano", 75.0, "Sıcak Kahveler", "Espresso + Su", "Sütsüz", "Yok"));
        coffeComboBox.addItem(new Coffee("Iced Latte", 95.0, "Soğuk Kahveler", "Buzlu Sütlü Espresso", "Tam Yağlı Süt", "Süt"));
        coffeComboBox.addItem(new Coffee("Cappuccino", 90.0, "Sıcak Kahveler", "Espresso, sıcak süt ve yoğun süt köpüğü", "Tam Yağlı Süt", "Süt ürünü içerir"));
        coffeComboBox.addItem(new Coffee("Caramel Macchiato", 105.0, "Sıcak Kahveler", "Vanilya şurubu, süt, espresso ve karamel sos", "Tam Yağlı Süt", "Süt ve karamel içerir"));
        coffeComboBox.addItem(new Coffee("White Chocolate Mocha", 110.0, "Sıcak Kahveler", "Espresso, beyaz çikolata sosu ve buharlanmış süt", "Tam Yağlı Süt", "Süt ve soya lesitini içerir"));
        coffeComboBox.addItem(new Coffee("Flat White", 95.0, "Sıcak Kahveler", "Ristretto espresso ve ince dokulu mikro süt köpüğü", "Tam Yağlı Süt", "Süt ürünü içerir"));
        coffeComboBox.addItem(new Coffee("Türk Kahvesi", 65.0, "Sıcak Kahveler", "Geleneksel cezvede pişmiş ince çekilmiş Türk kahvesi", "Sütsüz", "Alerjen içermez"));
        coffeComboBox.addItem(new Coffee("Iced Americano", 80.0, "Soğuk Kahveler", "Buz, soğuk su ve double espresso", "Sütsüz", "Alerjen içermez"));
        coffeComboBox.addItem(new Coffee("Cold Brew", 100.0, "Soğuk Kahveler", "16 saat soğuk suda demlenmiş yumuşak içimli kahve", "Sütsüz", "Alerjen içermez"));
        coffeComboBox.addItem(new Coffee("Frappuccino", 115.0, "Soğuk Kahveler", "Buz, kahve, süt ve krema karışımı", "Tam Yağlı Süt", "Süt ürünü içerir"));
        coffeComboBox.addActionListener(e -> {
            Coffee secilen = (Coffee) coffeComboBox.getSelectedItem();
            if (secilen != null) {
                recipeLabel.setText(secilen.getRecipeInfo());
                allergenLabel.setText(secilen.getAllergenInfo());
            }
        });
        coffeComboBox.setSelectedIndex(0);

        sepeteEkleButton.addActionListener(e -> {
            Coffee secilen = (Coffee) coffeComboBox.getSelectedItem();
            Coffee kahve = new Coffee(secilen.getName(), secilen.getBasePrice(), secilen.getCategory(), secilen.getRecipeInfo(), secilen.getDefaultMilk(), secilen.getAllergenInfo());

            if (grandeRadioButton.isSelected()) kahve.setSize("Grande");
            else if (ventiRadioButton.isSelected()) kahve.setSize("Venti");

            kahve.setSelectedMilk((String) comboBox3.getSelectedItem());
            kahve.setHasExtraShot(extraShotCheckBox.isSelected());

            currentOrder.addItem(kahve);
            orderSummaryArea.append(kahve.toString() + "\n");
        });

        onaylaButton.addActionListener(e -> {
            if (!textField1.getText().isEmpty()) {
                currentOrder.setCustomerName(textField1.getText());
            }
            orderSummaryArea.append("Müşteri: " + currentOrder.getCustomerName() + " | Toplam: " + currentOrder.calculateTotal() + " TL\n\n");
            currentOrder = new Order("Misafir");
        });
    }

    private void createUIComponents() {
    }
}