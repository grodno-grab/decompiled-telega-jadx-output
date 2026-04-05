package tech.kwik.agent15.env;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PlatformMapping {
    private static Platform currentPlatform;

    public enum Platform {
        JDK,
        Android
    }

    public static void usePlatformMapping(Platform platform) {
        Platform platform2 = currentPlatform;
        if (platform2 == null) {
            currentPlatform = platform;
        } else if (platform != platform2) {
            throw new IllegalArgumentException("Once set, platform cannot be changed");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AlgorithmMapping algorithmMapping() {
        Object[] objArr = 0;
        if (currentPlatform == Platform.Android) {
            return new AndroidMapping();
        }
        return new IdentityMapping();
    }

    private static class IdentityMapping implements AlgorithmMapping {
        @Override // tech.kwik.agent15.env.AlgorithmMapping
        public String get(String str, int i) {
            return str;
        }

        private IdentityMapping() {
        }
    }

    private static class AndroidMapping implements AlgorithmMapping {
        private AndroidMapping() {
        }

        @Override // tech.kwik.agent15.env.AlgorithmMapping
        public String get(String str, int i) {
            if (str == null) {
                return null;
            }
            if (!str.equals("RSASSA-PSS")) {
                return str;
            }
            if (i == 256) {
                return "SHA256withRSA/PSS";
            }
            if (i == 384) {
                return "SHA384withRSA/PSS";
            }
            if (i == 512) {
                return "SHA512withRSA/PSS";
            }
            throw new IllegalArgumentException("Unsupported hash length: " + i);
        }
    }
}
