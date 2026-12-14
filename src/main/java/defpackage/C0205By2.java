package defpackage;

import java.util.List;

/* JADX INFO: renamed from: By2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0205By2 extends AbstractC0517Ey2 {
    public final int a;
    public final List b;

    public C0205By2(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0205By2)) {
            return false;
        }
        C0205By2 c0205By2 = (C0205By2) obj;
        return this.a == c0205By2.a && AbstractC2894ag3.b(this.b, c0205By2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "StillRunning(seconds=" + this.a + ", pids=" + this.b + ")";
    }
}
