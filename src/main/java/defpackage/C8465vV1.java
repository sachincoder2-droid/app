package defpackage;

/* JADX INFO: renamed from: vV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8465vV1 extends AbstractC9537zV1 {
    public final String a;
    public final C7393rV1 b;
    public final String c;
    public final boolean d;

    public C8465vV1(String str, C7393rV1 c7393rV1, String str2, boolean z) {
        this.a = str;
        this.b = c7393rV1;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8465vV1)) {
            return false;
        }
        C8465vV1 c8465vV1 = (C8465vV1) obj;
        return AbstractC2894ag3.b(this.a, c8465vV1.a) && AbstractC2894ag3.b(this.b, c8465vV1.b) && AbstractC2894ag3.b(this.c, c8465vV1.c) && this.d == c8465vV1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31);
    }

    public final String toString() {
        return "Failed(callId=" + this.a + ", caller=" + this.b + ", why=" + this.c + ", local=" + this.d + ")";
    }
}
