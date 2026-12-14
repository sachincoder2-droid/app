package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7750sp1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final Map g;
    public final String h;

    public C7750sp1(String str, String str2, String str3, String str4, List list, Map map, String str5, int i) {
        str4 = (i & 8) != 0 ? "" : str4;
        map = (i & 64) != 0 ? R50.O : map;
        str5 = (i & 128) != 0 ? "com.getmaya.android.oauth:/callback" : str5;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = " ";
        this.g = map;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7750sp1)) {
            return false;
        }
        C7750sp1 c7750sp1 = (C7750sp1) obj;
        return AbstractC2894ag3.b(this.a, c7750sp1.a) && AbstractC2894ag3.b(this.b, c7750sp1.b) && AbstractC2894ag3.b(this.c, c7750sp1.c) && AbstractC2894ag3.b(this.d, c7750sp1.d) && AbstractC2894ag3.b(this.e, c7750sp1.e) && AbstractC2894ag3.b(this.f, c7750sp1.f) && AbstractC2894ag3.b(this.g, c7750sp1.g) && AbstractC2894ag3.b(this.h, c7750sp1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.e(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), this.f, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OAuthConfig(clientId=");
        sb.append(this.a);
        sb.append(", authorizeUrl=");
        sb.append(this.b);
        sb.append(", tokenUrl=");
        sb.append(this.c);
        sb.append(", deviceCodeUrl=");
        sb.append(this.d);
        sb.append(", scopes=");
        sb.append(this.e);
        sb.append(", scopeSeparator=");
        sb.append(this.f);
        sb.append(", extraAuthParams=");
        sb.append(this.g);
        sb.append(", redirectUri=");
        return NK.h(sb, this.h, ")");
    }
}
