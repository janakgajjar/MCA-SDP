public class RealInternet implements InternetAccess 
{
    @Override
    public void connectTo(String serverHost) 
    {
        System.out.println("Connecting to: " + serverHost);
    }
}