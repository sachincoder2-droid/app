package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LT1 {
    public final C5354jt0 a;
    public final String b;
    public final C2558Yp0 c;
    public final AbstractC5952m63 d;
    public final Map e;
    public C2057Tu f;

    public LT1(C5354jt0 c5354jt0, String str, C2558Yp0 c2558Yp0, AbstractC5952m63 abstractC5952m63, Map map) {
        this.a = c5354jt0;
        this.b = str;
        this.c = c2558Yp0;
        this.d = abstractC5952m63;
        this.e = map;
    }

    public final KT1 a() {
        KT1 kt1 = new KT1();
        kt1.e = new LinkedHashMap();
        kt1.a = this.a;
        kt1.b = this.b;
        kt1.d = this.d;
        Map map = this.e;
        kt1.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        kt1.c = this.c.f();
        return kt1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        C2558Yp0 c2558Yp0 = this.c;
        if (c2558Yp0.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : c2558Yp0) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                String str = (String) c5911ly1.O;
                String str2 = (String) c5911ly1.P;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
