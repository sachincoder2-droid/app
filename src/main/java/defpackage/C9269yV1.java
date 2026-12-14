package defpackage;

/* JADX INFO: renamed from: yV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9269yV1 extends AbstractC9537zV1 {
    public final String a;
    public final C7393rV1 b;
    public final boolean c;

    public C9269yV1(String str, C7393rV1 c7393rV1, boolean z) {
        this.a = str;
        this.b = c7393rV1;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9269yV1)) {
            return false;
        }
        C9269yV1 c9269yV1 = (C9269yV1) obj;
        return AbstractC2894ag3.b(this.a, c9269yV1.a) && AbstractC2894ag3.b(this.b, c9269yV1.b) && this.c == c9269yV1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ringing(callId=");
        sb.append(this.a);
        sb.append(", caller=");
        sb.append(this.b);
        sb.append(", local=");
        return PU1.e(sb, this.c, ")");
    }
}
