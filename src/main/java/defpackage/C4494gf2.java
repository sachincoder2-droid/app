package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: gf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4494gf2 {
    public final boolean a;
    public final boolean b;
    public final C4499gg2 c;
    public final List d;
    public final Set e;
    public final long f;
    public final boolean g;
    public final C4767hg2 h;
    public final long i;

    public C4494gf2(boolean z, boolean z2, C4499gg2 c4499gg2, List list, Set set, long j, boolean z3, C4767hg2 c4767hg2, long j2) {
        this.a = z;
        this.b = z2;
        this.c = c4499gg2;
        this.d = list;
        this.e = set;
        this.f = j;
        this.g = z3;
        this.h = c4767hg2;
        this.i = j2;
    }

    public final boolean a() {
        C4499gg2 c4499gg2;
        return this.b && (c4499gg2 = this.c) != null && !c4499gg2.b() && c4499gg2.c == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4494gf2)) {
            return false;
        }
        C4494gf2 c4494gf2 = (C4494gf2) obj;
        return this.a == c4494gf2.a && this.b == c4494gf2.b && AbstractC2894ag3.b(this.c, c4494gf2.c) && AbstractC2894ag3.b(this.d, c4494gf2.d) && AbstractC2894ag3.b(this.e, c4494gf2.e) && this.f == c4494gf2.f && this.g == c4494gf2.g && AbstractC2894ag3.b(this.h, c4494gf2.h) && this.i == c4494gf2.i;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b);
        C4499gg2 c4499gg2 = this.c;
        return Long.hashCode(this.i) + ((this.h.hashCode() + AbstractC7055qD2.i(PU1.b(this.f, (this.e.hashCode() + AbstractC9355yo2.e(this.d, (i + (c4499gg2 == null ? 0 : c4499gg2.hashCode())) * 31, 31)) * 31, 31), 31, this.g)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", hasGame=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", forHim=");
        sb.append(this.e);
        sb.append(", gameId=");
        sb.append(this.f);
        sb.append(", herTurnPending=");
        sb.append(this.g);
        sb.append(", stats=");
        sb.append(this.h);
        sb.append(", version=");
        return AbstractC3708dj.i(this.i, ")", sb);
    }
}
