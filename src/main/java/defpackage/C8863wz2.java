package defpackage;

import java.util.List;

/* JADX INFO: renamed from: wz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8863wz2 {
    public final String a;
    public final float b;
    public final float c;
    public final String d;
    public final boolean e;
    public final String f;
    public final List g;

    public C8863wz2(String str, float f, float f2, String str2, boolean z, String str3, List list) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = list;
    }

    public final String a() {
        return this.f;
    }

    public final List b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8863wz2)) {
            return false;
        }
        C8863wz2 c8863wz2 = (C8863wz2) obj;
        return AbstractC2894ag3.b(this.a, c8863wz2.a) && Float.compare(this.b, c8863wz2.b) == 0 && Float.compare(this.c, c8863wz2.c) == 0 && AbstractC2894ag3.b(this.d, c8863wz2.d) && this.e == c8863wz2.e && AbstractC2894ag3.b(this.f, c8863wz2.f) && AbstractC2894ag3.b(this.g, c8863wz2.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iG = AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.d;
        int i = AbstractC7055qD2.i((iG + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        return this.g.hashCode() + ((i + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestLine(who=");
        sb.append(this.a);
        sb.append(", score=");
        sb.append(this.b);
        sb.append(", voicedSec=");
        sb.append(this.c);
        sb.append(", note=");
        sb.append(this.d);
        sb.append(", held=");
        sb.append(this.e);
        sb.append(", models=");
        sb.append(this.f);
        sb.append(", windows=");
        return AbstractC3708dj.m(sb, this.g, ")");
    }

    public /* synthetic */ C8863wz2(String str, float f, float f2, String str2, String str3, int i) {
        this(str, f, f2, str2, false, (i & 32) != 0 ? null : str3, Q50.O);
    }
}
