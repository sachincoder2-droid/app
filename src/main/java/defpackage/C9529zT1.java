package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: zT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9529zT1 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final Map f;
    public final long g;
    public final String h;

    public C9529zT1(String str, String str2, String str3, boolean z, String str4, Map map, long j, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = map;
        this.g = j;
        this.h = str5;
    }

    public static C9529zT1 a(C9529zT1 c9529zT1, String str, String str2, String str3, String str4, Map map, long j, String str5, int i) {
        String str6 = (i & 1) != 0 ? c9529zT1.a : str;
        String str7 = (i & 2) != 0 ? c9529zT1.b : str2;
        String str8 = (i & 4) != 0 ? c9529zT1.c : str3;
        boolean z = c9529zT1.d;
        String str9 = (i & 16) != 0 ? c9529zT1.e : str4;
        Map map2 = (i & 32) != 0 ? c9529zT1.f : map;
        long j2 = (i & 64) != 0 ? c9529zT1.g : j;
        String str10 = (i & 128) != 0 ? c9529zT1.h : str5;
        c9529zT1.getClass();
        return new C9529zT1(str6, str7, str8, z, str9, map2, j2, str10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9529zT1)) {
            return false;
        }
        C9529zT1 c9529zT1 = (C9529zT1) obj;
        return AbstractC2894ag3.b(this.a, c9529zT1.a) && AbstractC2894ag3.b(this.b, c9529zT1.b) && AbstractC2894ag3.b(this.c, c9529zT1.c) && this.d == c9529zT1.d && AbstractC2894ag3.b(this.e, c9529zT1.e) && AbstractC2894ag3.b(this.f, c9529zT1.f) && this.g == c9529zT1.g && AbstractC2894ag3.b(this.h, c9529zT1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + PU1.b(this.g, (this.f.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d), this.e, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportTemplate(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", target=");
        sb.append(this.c);
        sb.append(", isGroup=");
        sb.append(this.d);
        sb.append(", format=");
        sb.append(this.e);
        sb.append(", lastValues=");
        sb.append(this.f);
        sb.append(", lastSentAtMs=");
        sb.append(this.g);
        sb.append(", lastSentText=");
        return NK.h(sb, this.h, ")");
    }

    public /* synthetic */ C9529zT1(String str, String str2, String str3, String str4, boolean z) {
        this(str, str2, str3, z, str4, R50.O, 0L, "");
    }
}
