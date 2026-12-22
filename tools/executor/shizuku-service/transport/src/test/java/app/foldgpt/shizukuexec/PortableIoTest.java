package app.foldgpt.shizukuexec;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import org.junit.Test;

/** Compares each replacement with the JDK method it stands for. */
public final class PortableIoTest {
    /** Returns at most three bytes per call, like a pipe. */
    private static InputStream slow(byte[] data) {
        return new ByteArrayInputStream(data) {
            @Override public synchronized int read(byte[] target, int offset, int length) {
                return super.read(target, offset, Math.min(length, 3));
            }
        };
    }

    @Test public void boundedReadMatchesJdkAndLeavesTheRestUnread() throws Exception {
        byte[] data = new byte[20000];
        for (int i = 0; i < data.length; i++) data[i] = (byte) i;
        for (int limit : new int[] {0, 1, 8191, 8192, 8193, 19999, 20000, 20001, Integer.MAX_VALUE}) {
            InputStream expected = slow(data), actual = slow(data);
            assertArrayEquals(expected.readNBytes(limit), PortableIo.readNBytes(actual, limit));
            assertEquals(expected.available(), actual.available());
        }
        assertEquals(0, PortableIo.readNBytes(slow(new byte[0]), 10).length);
        assertThrows(IllegalArgumentException.class, () -> PortableIo.readNBytes(slow(data), -1));
    }

    @Test public void textMatchesJdkAndMalformedInputIsRefused() throws Exception {
        Path file = Files.createTempFile("foldgpt-portable-io", null);
        try {
            for (String text : new String[] {"", "one\n", "\ufeffcl\u00e9 \ud83d\ude80\r\n\0"}) {
                assertEquals(file, PortableIo.writeString(file, text));
                assertArrayEquals(text.getBytes(StandardCharsets.UTF_8), Files.readAllBytes(file));
                assertEquals(Files.readString(file), PortableIo.readString(file));
                assertEquals(text, PortableIo.readString(file));
            }
            PortableIo.writeString(file, "kept");
            assertThrows(CharacterCodingException.class, () -> Files.writeString(file, "\ud83d"));
            assertThrows(CharacterCodingException.class, () -> PortableIo.writeString(file, "\ud83d"));
            assertThrows(FileAlreadyExistsException.class,
                () -> PortableIo.writeString(file, "x", StandardOpenOption.CREATE_NEW));
            assertEquals("kept", PortableIo.readString(file));
            Files.write(file, new byte[] {'(', (byte) 0xc3, ')'});
            assertThrows(CharacterCodingException.class, () -> Files.readString(file));
            assertThrows(CharacterCodingException.class, () -> PortableIo.readString(file));
        } finally {
            Files.delete(file);
        }
    }
}
