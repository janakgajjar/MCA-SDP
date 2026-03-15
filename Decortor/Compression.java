public class Compression extends DatasourceDec {

    private String format = "3a";

    public Compression(DataSource wrapper) {
        super(wrapper);
    }

    private String compress(String data) 
    {
        if (data == null || data.isEmpty())
            return data;
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < data.length()) 
        {
            char current = data.charAt(i);
            int count = 1;
            while (i + count < data.length() && data.charAt(i + count) == current) 
            {
                count++;
            }
            
            result.append(count);
            result.append(current);
            i += count;
        }
        String compressed = result.toString();
        if (compressed.length() >= data.length())
            return "~" + data;
        return compressed;
    }

    private String decompress(String data) 
    {
        if (data == null || data.isEmpty())
            return data;
        if (data.startsWith("~"))
            return data.substring(1);
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < data.length()) 
        {
            StringBuilder numStr = new StringBuilder();
            while (i < data.length() && Character.isDigit(data.charAt(i))) 
            {
                numStr.append(data.charAt(i));
                i++;
            }
            char ch = data.charAt(i);
            i++;
            if (numStr.length() > 0) {
            int count = Integer.parseInt(numStr.toString());
            for (int j = 0; j < count; j++)
                result.append(ch);
        }
        }
        return result.toString();
    }

    public void writeData(String data) {
        String compressed = compress(data);
        System.out.println("[Compress] Original  : " + data);
        System.out.println("[Compress] Compressed : " + compressed);
        System.out.println("[Compress] Format    : " + format);
        wrapper.writeData(compressed);
    }

    public String readData() {
        String raw = wrapper.readData();
        String decompressed = decompress(raw);
        System.out.println("[Decompress] Cipher    : " + raw);
        System.out.println("[Decompress] Decrypted : " + decompressed);
        return decompressed;
    }

}
