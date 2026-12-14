package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HP0 {
    public final String a;
    public final String b;
    public final int c;
    public final List d;
    public final int e;
    public final boolean f;
    public final String g;
    public final List h;
    public final int i;

    public HP0(String str, String str2, int i, ArrayList arrayList, int i2, boolean z, String str3, ArrayList arrayList2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
        this.e = i2;
        this.f = z;
        this.g = str3;
        this.h = arrayList2;
        this.i = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HP0)) {
            return false;
        }
        HP0 hp0 = (HP0) obj;
        return AbstractC2894ag3.b(this.a, hp0.a) && AbstractC2894ag3.b(this.b, hp0.b) && this.c == hp0.c && AbstractC2894ag3.b(this.d, hp0.d) && this.e == hp0.e && this.f == hp0.f && AbstractC2894ag3.b(this.g, hp0.g) && AbstractC2894ag3.b(this.h, hp0.h) && this.i == hp0.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + AbstractC9355yo2.e(this.h, AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.e, AbstractC9355yo2.e(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), 31), 31, this.f), this.g, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("View(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", seats=");
        sb.append(this.d);
        sb.append(", seated=");
        sb.append(this.e);
        sb.append(", iAmHost=");
        sb.append(this.f);
        sb.append(", hostName=");
        sb.append(this.g);
        sb.append(", invites=");
        sb.append(this.h);
        sb.append(", free=");
        return AbstractC3708dj.l(sb, this.i, ")");
    }
}
