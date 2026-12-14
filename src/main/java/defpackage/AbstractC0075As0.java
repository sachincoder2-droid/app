package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: As0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0075As0 {
    public static final C2454Xp0[] a;
    public static final Map b;

    static {
        C2454Xp0 c2454Xp0 = new C2454Xp0(C2454Xp0.i, "");
        C1849Ru c1849Ru = C2454Xp0.f;
        C2454Xp0 c2454Xp1 = new C2454Xp0(c1849Ru, "GET");
        C2454Xp0 c2454Xp2 = new C2454Xp0(c1849Ru, "POST");
        C1849Ru c1849Ru2 = C2454Xp0.g;
        C2454Xp0 c2454Xp3 = new C2454Xp0(c1849Ru2, "/");
        C2454Xp0 c2454Xp4 = new C2454Xp0(c1849Ru2, "/index.html");
        C1849Ru c1849Ru3 = C2454Xp0.h;
        C2454Xp0 c2454Xp5 = new C2454Xp0(c1849Ru3, "http");
        C2454Xp0 c2454Xp6 = new C2454Xp0(c1849Ru3, "https");
        C1849Ru c1849Ru4 = C2454Xp0.e;
        C2454Xp0[] c2454Xp0Arr = {c2454Xp0, c2454Xp1, c2454Xp2, c2454Xp3, c2454Xp4, c2454Xp5, c2454Xp6, new C2454Xp0(c1849Ru4, "200"), new C2454Xp0(c1849Ru4, "204"), new C2454Xp0(c1849Ru4, "206"), new C2454Xp0(c1849Ru4, "304"), new C2454Xp0(c1849Ru4, "400"), new C2454Xp0(c1849Ru4, "404"), new C2454Xp0(c1849Ru4, "500"), new C2454Xp0("accept-charset", ""), new C2454Xp0("accept-encoding", "gzip, deflate"), new C2454Xp0("accept-language", ""), new C2454Xp0("accept-ranges", ""), new C2454Xp0("accept", ""), new C2454Xp0("access-control-allow-origin", ""), new C2454Xp0("age", ""), new C2454Xp0("allow", ""), new C2454Xp0("authorization", ""), new C2454Xp0("cache-control", ""), new C2454Xp0("content-disposition", ""), new C2454Xp0("content-encoding", ""), new C2454Xp0("content-language", ""), new C2454Xp0("content-length", ""), new C2454Xp0("content-location", ""), new C2454Xp0("content-range", ""), new C2454Xp0("content-type", ""), new C2454Xp0("cookie", ""), new C2454Xp0("date", ""), new C2454Xp0("etag", ""), new C2454Xp0("expect", ""), new C2454Xp0("expires", ""), new C2454Xp0("from", ""), new C2454Xp0("host", ""), new C2454Xp0("if-match", ""), new C2454Xp0("if-modified-since", ""), new C2454Xp0("if-none-match", ""), new C2454Xp0("if-range", ""), new C2454Xp0("if-unmodified-since", ""), new C2454Xp0("last-modified", ""), new C2454Xp0("link", ""), new C2454Xp0("location", ""), new C2454Xp0("max-forwards", ""), new C2454Xp0("proxy-authenticate", ""), new C2454Xp0("proxy-authorization", ""), new C2454Xp0("range", ""), new C2454Xp0("referer", ""), new C2454Xp0("refresh", ""), new C2454Xp0("retry-after", ""), new C2454Xp0("server", ""), new C2454Xp0("set-cookie", ""), new C2454Xp0("strict-transport-security", ""), new C2454Xp0("transfer-encoding", ""), new C2454Xp0("user-agent", ""), new C2454Xp0("vary", ""), new C2454Xp0("via", ""), new C2454Xp0("www-authenticate", "")};
        a = c2454Xp0Arr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(c2454Xp0Arr[i].a)) {
                linkedHashMap.put(c2454Xp0Arr[i].a, Integer.valueOf(i));
            }
        }
        b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(C1849Ru c1849Ru) throws IOException {
        int iD = c1849Ru.d();
        for (int i = 0; i < iD; i++) {
            byte bI = c1849Ru.i(i);
            if (65 <= bI && bI < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c1849Ru.p()));
            }
        }
    }
}
