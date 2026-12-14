package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BJ1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final List i;
    public final long j;
    public final long k;

    public BJ1(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BJ1)) {
            return false;
        }
        BJ1 bj1 = (BJ1) obj;
        return C9221yJ1.a(this.a, bj1.a) && this.b == bj1.b && C1935Sp1.c(this.c, bj1.c) && C1935Sp1.c(this.d, bj1.d) && this.e == bj1.e && Float.compare(this.f, bj1.f) == 0 && AbstractC9301yc3.f(this.g, bj1.g) && this.h == bj1.h && AbstractC2894ag3.b(this.i, bj1.i) && C1935Sp1.c(this.j, bj1.j) && C1935Sp1.c(this.k, bj1.k);
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + PU1.b(this.j, AbstractC9355yo2.e(this.i, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.g, AbstractC1258Mc0.g(this.f, AbstractC7055qD2.i(PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) C9221yJ1.b(this.a));
        sb.append(", uptime=");
        sb.append(this.b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C1935Sp1.k(this.c));
        sb.append(", position=");
        sb.append((Object) C1935Sp1.k(this.d));
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        int i = this.g;
        if (i == 1) {
            str = "Touch";
        } else if (i == 2) {
            str = "Mouse";
        } else if (i != 3) {
            str = i != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append((Object) C1935Sp1.k(this.j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C1935Sp1.k(this.k));
        sb.append(')');
        return sb.toString();
    }
}
