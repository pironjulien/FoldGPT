package app.foldgpt.shizukuexec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;

/** JDK 11 I/O calls that Android only provides after minSdk 30, with the same
 * contract: strict UTF-8 and bounded reads that never return a silent partial. */
public final class PortableIo {
    private PortableIo() {}

    /** Files.readString(Path): malformed UTF-8 is an IOException, never replaced. */
    public static String readString(Path path) throws IOException {
        return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(Files.readAllBytes(path))).toString();
    }

    /** Files.writeString(Path, CharSequence, OpenOption...): text is encoded
     * before the file is opened, so an unpaired surrogate leaves it untouched. */
    public static Path writeString(Path path, CharSequence text, OpenOption... options) throws IOException {
        ByteBuffer encoded = StandardCharsets.UTF_8.newEncoder().encode(CharBuffer.wrap(text));
        byte[] bytes = new byte[encoded.remaining()];
        encoded.get(bytes);
        return Files.write(path, bytes, options);
    }

    /** InputStream.readNBytes(int): blocks until limit bytes or end of stream. */
    public static byte[] readNBytes(InputStream input, int limit) throws IOException {
        if (limit < 0) throw new IllegalArgumentException("limit < 0");
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        byte[] buffer = new byte[Math.min(limit, 8192)];
        int count;
        while (result.size() < limit
                && (count = input.read(buffer, 0, Math.min(buffer.length, limit - result.size()))) != -1) {
            result.write(buffer, 0, count);
        }
        return result.toByteArray();
    }
}
