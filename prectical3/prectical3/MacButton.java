
    public class MacButton implements Button {

        private String color = "Red";
        @Override
        public String paint() {
            return "Mac button color is "+ color;
        }

        @Override
        public String click() {
            return "Mac Button Clicked";
        }
    }

