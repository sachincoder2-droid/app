package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: jS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5239jS2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;

    public C5239jS2(int i, String str, String str2, String str3, ArrayList arrayList) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5239jS2)) {
            return false;
        }
        C5239jS2 c5239jS2 = (C5239jS2) obj;
        return this.a == c5239jS2.a && AbstractC2894ag3.b(this.b, c5239jS2.b) && AbstractC2894ag3.b(this.c, c5239jS2.c) && AbstractC2894ag3.b(this.d, c5239jS2.d) && AbstractC2894ag3.b(this.e, c5239jS2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebForm(index=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", method=");
        sb.append(this.c);
        sb.append(", role=");
        sb.append(this.d);
        sb.append(", inputs=");
        return AbstractC3708dj.m(sb, this.e, ")");
    }
}
