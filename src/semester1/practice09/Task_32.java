package semester1.practice09;

public class Task_32 {

    public static abstract class AbstractCompressor {
        private final String algorithmName;

        public AbstractCompressor(String algorithmName) {
            this.algorithmName = algorithmName;
        }

        public abstract int estimateCompressedSize(
                int originalSizeBytes
        );

        public double getCompressionRatio(int originalSizeBytes) {
            if (originalSizeBytes <= 0) {
                return 0;
            }

            int compressedSize =
                    estimateCompressedSize(originalSizeBytes);

            return (1.0 - (double) compressedSize /
                    originalSizeBytes) * 100.0;
        }

        @Override
        public String toString() {
            return "Algorithm: " + algorithmName;
        }
    }

    public static class ZipCompressor extends AbstractCompressor {

        public ZipCompressor() {
            super("ZIP");
        }

        @Override
        public int estimateCompressedSize(int originalSizeBytes) {
            if (originalSizeBytes < 0) {
                throw new IllegalArgumentException(
                        "Size cannot be negative"
                );
            }

            return (int) Math.round(originalSizeBytes * 0.55);
        }
    }

    public static class UltraLzmaCompressor
            extends AbstractCompressor {

        public UltraLzmaCompressor() {
            super("Ultra LZMA");
        }

        @Override
        public int estimateCompressedSize(int originalSizeBytes) {
            if (originalSizeBytes < 0) {
                throw new IllegalArgumentException(
                        "Size cannot be negative"
                );
            }

            return (int) Math.round(originalSizeBytes * 0.30) + 128;
        }
    }

    public static void main(String[] args) {

        int originalSize = 10000;

        ZipCompressor zip = new ZipCompressor();
        UltraLzmaCompressor lzma = new UltraLzmaCompressor();

        System.out.println("===== COMPRESSION REPORT =====");

        System.out.println(zip);
        System.out.println("Original size: " + originalSize + " bytes");
        System.out.println("Compressed size: " +
                zip.estimateCompressedSize(originalSize) + " bytes");
        System.out.println("Compression: " +
                zip.getCompressionRatio(originalSize) + "%");

        System.out.println();

        System.out.println(lzma);
        System.out.println("Original size: " + originalSize + " bytes");
        System.out.println("Compressed size: " +
                lzma.estimateCompressedSize(originalSize) + " bytes");
        System.out.println("Compression: " +
                lzma.getCompressionRatio(originalSize) + "%");
    }
}
