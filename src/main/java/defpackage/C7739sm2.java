package defpackage;

import java.util.List;

/* JADX INFO: renamed from: sm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7739sm2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final C4499gg2 j;

    public C7739sm2(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, C4499gg2 c4499gg2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = z;
        this.i = z2;
        this.j = c4499gg2;
    }

    public final List a() {
        return this.g != 1 ? Q50.O : AbstractC6552oM.q0(new ZB0(this.c + 1, this.d, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7739sm2)) {
            return false;
        }
        C7739sm2 c7739sm2 = (C7739sm2) obj;
        return this.a == c7739sm2.a && this.b == c7739sm2.b && this.c == c7739sm2.c && this.d == c7739sm2.d && this.e == c7739sm2.e && this.f == c7739sm2.f && this.g == c7739sm2.g && this.h == c7739sm2.h && this.i == c7739sm2.i && AbstractC2894ag3.b(this.j, c7739sm2.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.j(this.g, AbstractC0707Gu0.j(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Step(seat=");
        sb.append(this.a);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", landed=");
        sb.append(this.d);
        sb.append(", to=");
        sb.append(this.e);
        sb.append(", jump=");
        int i = this.f;
        if (i == 1) {
            str = "NONE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "SNAKE";
        } else {
            str = "LADDER";
        }
        sb.append(str);
        sb.append(", pass=");
        int i2 = this.g;
        if (i2 == 1) {
            str2 = "NONE";
        } else if (i2 != 2) {
            str2 = i2 != 3 ? "null" : "THIRD_SIX";
        } else {
            str2 = "OVERSHOOT";
        }
        sb.append(str2);
        sb.append(", again=");
        sb.append(this.h);
        sb.append(", won=");
        sb.append(this.i);
        sb.append(", after=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
