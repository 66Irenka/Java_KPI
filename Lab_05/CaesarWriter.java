import java.io.FilterWriter;
import java.io.Writer;
import java.io.IOException;

public class CaesarWriter extends FilterWriter {

    private final char key;

    public CaesarWriter(Writer out, char key) {
        super(out);
        this.key = key;
    }

    @Override
    public void write(int c) throws IOException {
        out.write((char) (c + key));
    }

    @Override
    public void write(char[] cbuf, int off, int len)
            throws IOException {

        for (int i = off; i < off + len; i++) {
            write(cbuf[i]);
        }
    }

    @Override
    public void write(String str, int off, int len)
            throws IOException {

        for (int i = off; i < off + len; i++) {
            write(str.charAt(i));
        }
    }
}