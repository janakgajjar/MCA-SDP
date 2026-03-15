import java.util.ArrayList;
import java.util.List;

public class ProxyInternet implements InternetAccess 
{
    private RealInternet realInternet = new RealInternet();
    private static List<String> blockedSites = new ArrayList<>();

    static 
    {
        blockedSites.add("facebook.com");
        blockedSites.add("adult.com");
        blockedSites.add("gaming.com");      
        blockedSites.add("instagram.com");   
    }

    @Override
    public void connectTo(String serverHost) 
    {
        if (blockedSites.contains(serverHost.toLowerCase())) 
        {
            System.out.println("Access DENIED! Site blocked: " + serverHost);
            return; 
        }

        System.out.println("[Proxy] Verifying access...");
        realInternet.connectTo(serverHost);

        System.out.println("[Proxy] Connection logged.");
    }
}