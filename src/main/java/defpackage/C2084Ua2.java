package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ua2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2084Ua2 implements InterfaceC2604Za2 {
    public final List a;
    public final long b;
    public final long c;

    public C2084Ua2(List list, long j, long j2) {
        this.a = list;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2084Ua2)) {
            return false;
        }
        C2084Ua2 c2084Ua2 = (C2084Ua2) obj;
        return AbstractC2894ag3.b(this.a, c2084Ua2.a) && this.b == c2084Ua2.b && this.c == c2084Ua2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Collections(items=");
        sb.append(this.a);
        sb.append(", usedBytes=");
        sb.append(this.b);
        sb.append(", quotaBytes=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
