package defpackage;

import java.util.List;

/* JADX INFO: renamed from: dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3724dn {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final List j;
    public final int k;
    public final int l;

    public C3724dn(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = list;
        this.k = i;
        this.l = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3724dn)) {
            return false;
        }
        C3724dn c3724dn = (C3724dn) obj;
        return AbstractC2894ag3.b(this.a, c3724dn.a) && AbstractC2894ag3.b(this.b, c3724dn.b) && AbstractC2894ag3.b(this.c, c3724dn.c) && AbstractC2894ag3.b(this.d, c3724dn.d) && AbstractC2894ag3.b(this.e, c3724dn.e) && AbstractC2894ag3.b(this.f, c3724dn.f) && this.g == c3724dn.g && this.h == c3724dn.h && this.i == c3724dn.i && AbstractC2894ag3.b(this.j, c3724dn.j) && this.k == c3724dn.k && this.l == c3724dn.l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + AbstractC0707Gu0.q(this.k, AbstractC9355yo2.e(this.j, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), 31, this.g), 31, this.h), 31, this.i), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AvatarCharacter(key=");
        sb.append(this.a);
        sb.append(", persona=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", appearance=");
        sb.append(this.e);
        sb.append(", minTier=");
        sb.append(this.f);
        sb.append(", adult=");
        sb.append(this.g);
        sb.append(", wallpaperOnly=");
        sb.append(this.h);
        sb.append(", scene=");
        sb.append(this.i);
        sb.append(", variants=");
        sb.append(this.j);
        sb.append(", sizeMb=");
        sb.append(this.k);
        sb.append(", order=");
        return AbstractC3708dj.l(sb, this.l, ")");
    }

    public /* synthetic */ C3724dn(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i, int i2, int i3) {
        this(str, str2, str3, str4, str5, str6, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? false : z2, false, Q50.O, i, i2);
    }
}
