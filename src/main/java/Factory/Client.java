package Factory;
    public class Client {
        public static void main(String[] args) {
            Flutter flutter = new Flutter();

            UIFactory uiFactory = flutter.createUIFactory("Android");
            Button b = uiFactory.createButton();
            b.changeSize(21);
            b.setText();
        }

}
