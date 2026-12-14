package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Map;

/* JADX INFO: renamed from: vR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8447vR {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final Map i;

    public C8447vR(String str, String str2, String str3, long j, String str4, String str5, long j2, long j3, Map map) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.f = str5;
        this.g = j2;
        this.h = j3;
        this.i = map;
    }

    public static C8447vR a(C8447vR c8447vR, String str, String str2, long j, long j2, Map map, int i) {
        String str3 = c8447vR.a;
        String str4 = (i & 2) != 0 ? c8447vR.b : str;
        String str5 = (i & 4) != 0 ? c8447vR.c : str2;
        long j3 = (i & 8) != 0 ? c8447vR.d : j;
        String str6 = c8447vR.e;
        String str7 = c8447vR.f;
        long j4 = c8447vR.g;
        long j5 = (i & 128) != 0 ? c8447vR.h : j2;
        Map map2 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c8447vR.i : map;
        c8447vR.getClass();
        return new C8447vR(str3, str4, str5, j3, str6, str7, j4, j5, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8447vR)) {
            return false;
        }
        C8447vR c8447vR = (C8447vR) obj;
        return AbstractC2894ag3.b(this.a, c8447vR.a) && AbstractC2894ag3.b(this.b, c8447vR.b) && AbstractC2894ag3.b(this.c, c8447vR.c) && this.d == c8447vR.d && AbstractC2894ag3.b(this.e, c8447vR.e) && AbstractC2894ag3.b(this.f, c8447vR.f) && this.g == c8447vR.g && this.h == c8447vR.h && AbstractC2894ag3.b(this.i, c8447vR.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + PU1.b(this.h, PU1.b(this.g, AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31), 31), 31);
    }

    public final String toString() {
        return "ConnectorRecord(id=" + this.a + ", accessToken=" + this.b + ", refreshToken=" + this.c + ", expiresAtMs=" + this.d + ", accountLabel=" + this.e + ", scopes=" + this.f + ", linkedAtMs=" + this.g + ", lastUsedAtMs=" + this.h + ", extras=" + this.i + ")";
    }
}
