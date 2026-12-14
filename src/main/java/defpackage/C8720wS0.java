package defpackage;

import java.util.List;

/* JADX INFO: renamed from: wS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8720wS0 {
    public final int a;
    public final C8184uS0 b;
    public final int c;
    public final int d;
    public final List e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public C8720wS0(int i, C8184uS0 c8184uS0, int i2, int i3, List list, int i4, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = c8184uS0;
        this.c = i2;
        this.d = i3;
        this.e = list;
        this.f = i4;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8720wS0)) {
            return false;
        }
        C8720wS0 c8720wS0 = (C8720wS0) obj;
        return this.a == c8720wS0.a && AbstractC2894ag3.b(this.b, c8720wS0.b) && this.c == c8720wS0.c && this.d == c8720wS0.d && AbstractC2894ag3.b(this.e, c8720wS0.e) && this.f == c8720wS0.f && this.g == c8720wS0.g && this.h == c8720wS0.h && this.i == c8720wS0.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.f, AbstractC9355yo2.e(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoPlayed(seat=");
        sb.append(this.a);
        sb.append(", move=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", to=");
        sb.append(this.d);
        sb.append(", captured=");
        sb.append(this.e);
        sb.append(", next=");
        sb.append(this.f);
        sb.append(", bonus=");
        sb.append(this.g);
        sb.append(", thirdSix=");
        sb.append(this.h);
        sb.append(", won=");
        return PU1.e(sb, this.i, ")");
    }
}
