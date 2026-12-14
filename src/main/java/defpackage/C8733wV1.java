package defpackage;

/* JADX INFO: renamed from: wV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8733wV1 extends AbstractC9537zV1 {
    public final String a;
    public final C7393rV1 b;
    public final long c;
    public final boolean d;

    public C8733wV1(String str, C7393rV1 c7393rV1, long j, boolean z) {
        this.a = str;
        this.b = c7393rV1;
        this.c = j;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8733wV1)) {
            return false;
        }
        C8733wV1 c8733wV1 = (C8733wV1) obj;
        return AbstractC2894ag3.b(this.a, c8733wV1.a) && AbstractC2894ag3.b(this.b, c8733wV1.b) && this.c == c8733wV1.c && this.d == c8733wV1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + PU1.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "InCall(callId=" + this.a + ", caller=" + this.b + ", sinceMono=" + this.c + ", local=" + this.d + ")";
    }
}
