package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: Sf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1894Sf0 {
    public final long a;
    public final Uri b;
    public final long c;
    public final String d;
    public final String e;

    public C1894Sf0(long j, Uri uri, long j2, String str, String str2) {
        this.a = j;
        this.b = uri;
        this.c = j2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1894Sf0)) {
            return false;
        }
        C1894Sf0 c1894Sf0 = (C1894Sf0) obj;
        return this.a == c1894Sf0.a && AbstractC2894ag3.b(this.b, c1894Sf0.b) && this.c == c1894Sf0.c && AbstractC2894ag3.b(this.d, c1894Sf0.d) && AbstractC2894ag3.b(this.e, c1894Sf0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(PU1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", modifiedSec=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", mime=");
        return NK.h(sb, this.e, ")");
    }
}
