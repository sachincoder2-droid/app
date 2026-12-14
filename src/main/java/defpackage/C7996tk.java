package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7996tk {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final Set d;
    public final Set e;
    public final long f;
    public final int g;
    public final int h;
    public final long i;
    public final boolean j;
    public final boolean k;

    public C7996tk(boolean z, boolean z2, Set set, Set set2, long j, int i, int i2, boolean z3, int i3) {
        boolean z4 = (i3 & 512) != 0;
        z3 = (i3 & 1024) != 0 ? false : z3;
        this.a = z;
        this.b = true;
        this.c = z2;
        this.d = set;
        this.e = set2;
        this.f = j;
        this.g = i;
        this.h = i2;
        this.i = 600000L;
        this.j = z4;
        this.k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7996tk)) {
            return false;
        }
        C7996tk c7996tk = (C7996tk) obj;
        return this.a == c7996tk.a && this.b == c7996tk.b && this.c == c7996tk.c && AbstractC2894ag3.b(this.d, c7996tk.d) && AbstractC2894ag3.b(this.e, c7996tk.e) && this.f == c7996tk.f && this.g == c7996tk.g && this.h == c7996tk.h && this.i == c7996tk.i && this.j == c7996tk.j && this.k == c7996tk.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + AbstractC7055qD2.i(PU1.b(this.i, AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.q(this.g, PU1.b(this.f, (this.e.hashCode() + ((this.d.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31)) * 31, 31), 31), 31), 31), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(enabled=");
        sb.append(this.a);
        sb.append(", licensed=");
        sb.append(this.b);
        sb.append(", onlyWhenAsleep=");
        sb.append(this.c);
        sb.append(", allowList=");
        sb.append(this.d);
        sb.append(", blockList=");
        sb.append(this.e);
        sb.append(", cooldownMs=");
        sb.append(this.f);
        sb.append(", maxPerChatPerDay=");
        sb.append(this.g);
        sb.append(", maxPerDay=");
        sb.append(this.h);
        sb.append(", maxAgeMs=");
        sb.append(this.i);
        sb.append(", weakSensitiveHolds=");
        sb.append(this.j);
        sb.append(", unsavedOnly=");
        return PU1.e(sb, this.k, ")");
    }
}
