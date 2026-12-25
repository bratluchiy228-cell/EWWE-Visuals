package com.ewwe.visuals;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class VersionManager {

    private static final String MANIFEST =
        "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    public static String getManifest() throws Exception {
        HttpURLConnection connection =
            (HttpURLConnection) new URL(MANIFEST).openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(30000);

        try (InputStream input = connection.getInputStream()) {
            return new String(
                input.readAllBytes(),
                StandardCharsets.UTF_8
            );
        } finally {
            connection.disconnect();
        }
    }

    public static boolean isVersionListed(
        String manifest, String version
    ) {
        return manifest.contains("\"id\":\"" + version + "\"");
    }
}
