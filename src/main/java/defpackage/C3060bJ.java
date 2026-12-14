package defpackage;

import java.util.List;

/* JADX INFO: renamed from: bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3060bJ {
    public final long a;
    public final boolean b;
    public final String c;
    public final List d;

    public C3060bJ(long j, boolean z, String str, List list) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3060bJ)) {
            return false;
        }
        C3060bJ c3060bJ = (C3060bJ) obj;
        return this.a == c3060bJ.a && this.b == c3060bJ.b && AbstractC2894ag3.b(this.c, c3060bJ.c) && AbstractC2894ag3.b(this.d, c3060bJ.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        return "Msg(at=" + this.a + ", fromUser=" + this.b + ", text=" + this.c + ", attached=" + this.d + ")";
    }
}
