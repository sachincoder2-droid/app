package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1086Kl {
    public final String a;
    public final Integer b;
    public final C2737a60 c;
    public final long d;
    public final long e;
    public final Map f;

    public C1086Kl(String str, Integer num, C2737a60 c2737a60, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = c2737a60;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final C4561gv1 c() {
        C4561gv1 c4561gv1 = new C4561gv1();
        String str = this.a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c4561gv1.a = str;
        c4561gv1.b = this.b;
        C2737a60 c2737a60 = this.c;
        if (c2737a60 == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c4561gv1.c = c2737a60;
        c4561gv1.d = Long.valueOf(this.d);
        c4561gv1.e = Long.valueOf(this.e);
        c4561gv1.f = new HashMap(this.f);
        return c4561gv1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1086Kl)) {
            return false;
        }
        C1086Kl c1086Kl = (C1086Kl) obj;
        if (this.a.equals(c1086Kl.a)) {
            Integer num = c1086Kl.b;
            Integer num2 = this.b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.c.equals(c1086Kl.c) && this.d == c1086Kl.d && this.e == c1086Kl.e && this.f.equals(c1086Kl.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
