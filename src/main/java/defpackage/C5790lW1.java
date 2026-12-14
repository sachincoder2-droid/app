package defpackage;

import java.util.List;

/* JADX INFO: renamed from: lW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5790lW1 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final List d;

    public C5790lW1(boolean z, boolean z2, boolean z3, List list) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5790lW1)) {
            return false;
        }
        C5790lW1 c5790lW1 = (C5790lW1) obj;
        return this.a == c5790lW1.a && this.b == c5790lW1.b && this.c == c5790lW1.c && AbstractC2894ag3.b(this.d, c5790lW1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RobotsFacts(reachable=");
        sb.append(this.a);
        sb.append(", blocksAll=");
        sb.append(this.b);
        sb.append(", blocksPage=");
        sb.append(this.c);
        sb.append(", sitemaps=");
        return AbstractC3708dj.m(sb, this.d, ")");
    }
}
