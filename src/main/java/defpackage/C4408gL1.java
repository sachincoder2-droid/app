package defpackage;

import java.util.List;

/* JADX INFO: renamed from: gL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4408gL1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public C4408gL1(String str, String str2, String str3, List list, int i, int i2, int i3, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = j;
    }

    public final int a() {
        if (this.g >= 2) {
            return 3;
        }
        return this.e >= 3 ? 2 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4408gL1)) {
            return false;
        }
        C4408gL1 c4408gL1 = (C4408gL1) obj;
        return AbstractC2894ag3.b(this.a, c4408gL1.a) && AbstractC2894ag3.b(this.b, c4408gL1.b) && AbstractC2894ag3.b(this.c, c4408gL1.c) && AbstractC2894ag3.b(this.d, c4408gL1.d) && this.e == c4408gL1.e && this.f == c4408gL1.f && this.g == c4408gL1.g && this.h == c4408gL1.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + AbstractC0707Gu0.q(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Procedure(id=");
        sb.append(this.a);
        sb.append(", goalPattern=");
        sb.append(this.b);
        sb.append(", shapeKey=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", successCount=");
        sb.append(this.e);
        sb.append(", failCount=");
        sb.append(this.f);
        sb.append(", consecutiveFails=");
        sb.append(this.g);
        sb.append(", lastUsedAt=");
        return AbstractC3708dj.i(this.h, ")", sb);
    }
}
