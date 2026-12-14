package defpackage;

import android.net.Uri;

/* JADX INFO: renamed from: bj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3174bj0 {
    public final long a;
    public final Uri b;
    public final long c;
    public final long d;

    public C3174bj0(long j, Uri uri, long j2, long j3) {
        this.a = j;
        this.b = uri;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3174bj0)) {
            return false;
        }
        C3174bj0 c3174bj0 = (C3174bj0) obj;
        return this.a == c3174bj0.a && AbstractC2894ag3.b(this.b, c3174bj0.b) && this.c == c3174bj0.c && this.d == c3174bj0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + PU1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Photo(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", addedSec=");
        sb.append(this.c);
        sb.append(", modifiedSec=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
