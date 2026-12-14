package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ly2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5912ly2 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;

    public C5912ly2(String str, String str2, String str3, List list, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5912ly2)) {
            return false;
        }
        C5912ly2 c5912ly2 = (C5912ly2) obj;
        return AbstractC2894ag3.b(this.a, c5912ly2.a) && AbstractC2894ag3.b(this.b, c5912ly2.b) && AbstractC2894ag3.b(this.c, c5912ly2.c) && AbstractC2894ag3.b(this.d, c5912ly2.d) && AbstractC2894ag3.b(this.e, c5912ly2.e) && AbstractC2894ag3.b(this.f, c5912ly2.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Recipe(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", afterwards=");
        sb.append(this.e);
        sb.append(", needs=");
        return NK.h(sb, this.f, ")");
    }
}
