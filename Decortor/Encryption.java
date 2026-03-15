public class Encryption extends DatasourceDec 
{
    public Encryption(DataSource wrapper) {
        super(wrapper);
    }

    private int key = 5;

    private String encrypt(String data)
    {
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < data.length(); i++)
        {
           
            int value = (int) data.charAt(i) + (i * key);
            
            result.append(value); 
            
            if(i < data.length() - 1) 
                result.append("-");
        }
        return result.toString();
    }

    private String decrypt(String data) {
        if (data == null || data.isEmpty()) return data;
        
        String[] tokens = data.split("-");
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < tokens.length; i++) {
            try {
                int ascii = Integer.parseInt(tokens[i]) - (i * key);
                result.append((char) ascii);
            } catch (NumberFormatException e) {
                continue; 
            }
        }
        return result.toString();
    }

    @Override
    public void writeData(String data) {
        String encrypted = encrypt(data);
        System.out.println("[Encrypt] Original  : " + data);
        System.out.println("[Encrypt] Encrypted : " + encrypted);
        wrapper.writeData(encrypted);
    }

    @Override
    public String readData() {
        String raw = wrapper.readData();
        String decrypted = decrypt(raw);
        System.out.println("[Decrypt] Cipher    : " + raw);
        System.out.println("[Decrypt] Decrypted : " + decrypted);
        return decrypted;
    }
}