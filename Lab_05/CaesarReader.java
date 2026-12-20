import java.io.FilterReader;
import java.io.Reader;
import java.io.IOException;

public class CaesarReader extends FilterReader {

    private final char key;

    public CaesarReader(Reader in, char key) {
        super(in);
        this.key = key;
    }

    @Override
    public int read() throws IOException {

        int c = in.read();

        if (c == -1) {
            return -1;
        }

        return (char) (c - key);
    }

    @Override
    public int read(char[] cbuf, int off, int len)
            throws IOException {

        int count = in.read(cbuf, off, len);

        if (count == -1) {
            return -1;
        }

        for (int i = off; i < off + count; i++) {
            cbuf[i] = (char) (cbuf[i] - key);
        }

        return count;
    }
}