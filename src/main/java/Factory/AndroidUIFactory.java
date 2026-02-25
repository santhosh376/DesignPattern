package Factory;

public class AndroidUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public DropDown createDropdown() {
        return new AndroidDropDown();
    }
}
