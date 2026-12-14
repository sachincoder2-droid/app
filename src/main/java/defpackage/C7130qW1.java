package defpackage;

/* JADX INFO: renamed from: qW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7130qW1 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final long e;

    public C7130qW1(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7130qW1)) {
            return false;
        }
        C7130qW1 c7130qW1 = (C7130qW1) obj;
        return AbstractC2894ag3.b(this.a, c7130qW1.a) && this.b == c7130qW1.b && AbstractC2894ag3.b(this.c, c7130qW1.c) && AbstractC2894ag3.b(this.d, c7130qW1.d) && this.e == c7130qW1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoomLine(room=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        if (i == 1) {
            str = "REACT";
        } else if (i != 2) {
            str = i != 3 ? "null" : "TEXT";
        } else {
            str = "QUICK";
        }
        sb.append(str);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", ts=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
