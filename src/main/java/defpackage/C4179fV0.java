package defpackage;

import java.util.List;

/* JADX INFO: renamed from: fV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4179fV0 {
    public final C5790lW1 a;
    public final C1876Sa2 b;
    public final List c;
    public final C5320jk2 d;

    public C4179fV0(C5790lW1 c5790lW1, C1876Sa2 c1876Sa2, List list, C5320jk2 c5320jk2) {
        this.a = c5790lW1;
        this.b = c1876Sa2;
        this.c = list;
        this.d = c5320jk2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4179fV0)) {
            return false;
        }
        C4179fV0 c4179fV0 = (C4179fV0) obj;
        return AbstractC2894ag3.b(this.a, c4179fV0.a) && AbstractC2894ag3.b(this.b, c4179fV0.b) && AbstractC2894ag3.b(this.c, c4179fV0.c) && AbstractC2894ag3.b(this.d, c4179fV0.d);
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        C5320jk2 c5320jk2 = this.d;
        return iE + (c5320jk2 == null ? 0 : c5320jk2.hashCode());
    }

    public final String toString() {
        return "Quad(robots=" + this.a + ", sitemap=" + this.b + ", links=" + this.c + ", speed=" + this.d + ")";
    }
}
