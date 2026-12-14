package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: gP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4423gP0 {
    public final int a;
    public final int b;
    public final long c;
    public final XO0 d;
    public final XO0 e;
    public final Map f;
    public final boolean g;
    public final boolean h;

    public C4423gP0(int i, int i2, long j, XO0 xo0, XO0 xo1, Map map, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = xo0;
        this.e = xo1;
        this.f = map;
        this.g = z;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4423gP0)) {
            return false;
        }
        C4423gP0 c4423gP0 = (C4423gP0) obj;
        return this.a == c4423gP0.a && this.b == c4423gP0.b && this.c == c4423gP0.c && this.d == c4423gP0.d && this.e == c4423gP0.e && AbstractC2894ag3.b(this.f, c4423gP0.f) && this.g == c4423gP0.g && this.h == c4423gP0.h;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + PU1.b(this.c, AbstractC0707Gu0.q(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31)) * 31;
        XO0 xo0 = this.e;
        return Boolean.hashCode(this.h) + AbstractC7055qD2.i((this.f.hashCode() + ((iHashCode + (xo0 == null ? 0 : xo0.hashCode())) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(fallback=");
        sb.append(AbstractC7896tN0.p(this.a));
        sb.append(", after=");
        sb.append(this.b);
        sb.append(", holdMs=");
        sb.append(this.c);
        sb.append(", backup=");
        sb.append(this.d);
        sb.append(", primary=");
        sb.append(this.e);
        sb.append(", models=");
        sb.append(this.f);
        sb.append(", quotaSwitch=");
        sb.append(this.g);
        sb.append(", blocking=");
        return PU1.e(sb, this.h, ")");
    }
}
