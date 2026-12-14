package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F00 {
    public final String a;
    public final List b;
    public final int c;
    public final long d;

    public F00(int i, long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = j;
    }

    public static F00 a(F00 f00, List list, int i, long j, int i2) {
        if ((i2 & 2) != 0) {
            list = f00.b;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            j = f00.d;
        }
        return new F00(i, j, f00.a, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F00)) {
            return false;
        }
        F00 f00 = (F00) obj;
        return AbstractC2894ag3.b(this.a, f00.a) && AbstractC2894ag3.b(this.b, f00.b) && this.c == f00.c && this.d == f00.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DmThread(peer=");
        sb.append(this.a);
        sb.append(", messages=");
        sb.append(this.b);
        sb.append(", unread=");
        sb.append(this.c);
        sb.append(", lastReadSeq=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }

    public /* synthetic */ F00(String str) {
        this(0, 0L, str, Q50.O);
    }
}
