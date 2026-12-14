package defpackage;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: Cn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0265Cn2 {
    public static final Set h = B52.i("llama-3.3-70b-versatile", "llama-3.1-70b-versatile");
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C0265Cn2(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
    }

    public final boolean a() {
        return AbstractC2894ag3.b(this.f, "anthropic");
    }

    public final boolean b() {
        return AbstractC2894ag3.b(this.f, "gemini");
    }

    public final boolean c() {
        return AbstractC2894ag3.b(this.f, "maya");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0265Cn2)) {
            return false;
        }
        C0265Cn2 c0265Cn2 = (C0265Cn2) obj;
        return AbstractC2894ag3.b(this.a, c0265Cn2.a) && AbstractC2894ag3.b(this.b, c0265Cn2.b) && AbstractC2894ag3.b(this.c, c0265Cn2.c) && AbstractC2894ag3.b(this.d, c0265Cn2.d) && AbstractC2894ag3.b(this.e, c0265Cn2.e) && AbstractC2894ag3.b(this.f, c0265Cn2.f) && this.g == c0265Cn2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubAgentKey(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", baseUrl=");
        sb.append(this.c);
        sb.append(", apiKey=");
        sb.append(this.d);
        sb.append(", model=");
        sb.append(this.e);
        sb.append(", kind=");
        sb.append(this.f);
        sb.append(", enabled=");
        return PU1.e(sb, this.g, ")");
    }

    public /* synthetic */ C0265Cn2(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, str4, str5, (i & 32) != 0 ? "openai" : str6, true);
    }
}
