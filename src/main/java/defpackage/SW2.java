package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SW2 extends Og3 {
    public final String b;
    public final List c;
    public final String d;
    public final long e;

    public SW2(String str, List list, String str2, long j) {
        this.b = str;
        this.c = list;
        this.d = str2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SW2)) {
            return false;
        }
        SW2 sw2 = (SW2) obj;
        return AbstractC2894ag3.b(this.b, sw2.b) && AbstractC2894ag3.b(this.c, sw2.c) && AbstractC2894ag3.b(this.d, sw2.d) && this.e == sw2.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC9355yo2.d(AbstractC9355yo2.e(this.c, this.b.hashCode() * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Add(text=");
        sb.append(this.b);
        sb.append(", supersedes=");
        sb.append(this.c);
        sb.append(", attr=");
        sb.append(this.d);
        sb.append(", eventAt=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
