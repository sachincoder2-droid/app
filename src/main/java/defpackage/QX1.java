package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QX1 {
    public final int a;
    public final List b;
    public final long c;

    public QX1(int i, long j, List list) {
        this.a = i;
        this.b = list;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QX1)) {
            return false;
        }
        QX1 qx1 = (QX1) obj;
        return this.a == qx1.a && AbstractC2894ag3.b(this.b, qx1.b) && this.c == qx1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.e(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSnakes(players=");
        sb.append(this.a);
        sb.append(", rolls=");
        sb.append(this.b);
        sb.append(", startedAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
