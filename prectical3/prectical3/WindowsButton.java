
    public class WindowsButton implements Button{
        private String color = "Green";
        @Override
        public String paint() {
            return "window button color is "+ color;
        }

        @Override
        public String click() {
            return "Window Button Clicked";
        }
    }

