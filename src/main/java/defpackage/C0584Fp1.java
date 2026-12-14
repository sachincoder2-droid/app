package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Fp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584Fp1 {
    public final String a;
    public final int b;
    public final long c;
    public final Set d;

    public C0584Fp1(String str, int i, long j, Set set) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0584Fp1)) {
            return false;
        }
        C0584Fp1 c0584Fp1 = (C0584Fp1) obj;
        return AbstractC2894ag3.b(this.a, c0584Fp1.a) && this.b == c0584Fp1.b && this.c == c0584Fp1.c && AbstractC2894ag3.b(this.d, c0584Fp1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Offer(senderName=" + this.a + ", fileCount=" + this.b + ", totalBytes=" + this.c + ", kinds=" + this.d + ")";
    }
}
