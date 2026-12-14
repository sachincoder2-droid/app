package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4515gk {
    public final List a;
    public final long b;
    public final long c;

    public C4515gk(ArrayList arrayList, long j, long j2) {
        this.a = arrayList;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4515gk)) {
            return false;
        }
        C4515gk c4515gk = (C4515gk) obj;
        return AbstractC2894ag3.b(this.a, c4515gk.a) && this.b == c4515gk.b && this.c == c4515gk.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(texts=");
        sb.append(this.a);
        sb.append(", firstAt=");
        sb.append(this.b);
        sb.append(", lastAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
