package Factory;

public class Flutter {
    public void setTheme(String themeName){
        System.out.printf("Set theme as %s",themeName);
    }

    public void setRefreshRate(int freq){
        System.out.printf("Set refresh rate as %d",freq);
    }

    public UIFactory createUIFactory(String platform){
        if(platform.equals("Android")){
            return new AndroidUIFactory();
        }else if(platform.equals("iOS")){
            return new iOSUIFactory();
        }
        return null;
    }
}
