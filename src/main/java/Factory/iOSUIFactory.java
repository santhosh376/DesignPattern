package Factory;

public class iOSUIFactory implements  UIFactory{
    @Override
    public Button createButton() {
        return new iOSButton();
    }

    @Override
    public DropDown createDropdown() {
        return new iOSDropDown();
    }
}
