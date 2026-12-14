package defpackage;

/* JADX INFO: renamed from: tV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7929tV1 extends AbstractC9537zV1 {
    public final String a;
    public final C7393rV1 b;
    public final boolean c;

    public C7929tV1(String str, C7393rV1 c7393rV1, boolean z) {
        this.a = str;
        this.b = c7393rV1;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7929tV1)) {
            return false;
        }
        C7929tV1 c7929tV1 = (C7929tV1) obj;
        return AbstractC2894ag3.b(this.a, c7929tV1.a) && AbstractC2894ag3.b(this.b, c7929tV1.b) && this.c == c7929tV1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connecting(callId=");
        sb.append(this.a);
        sb.append(", caller=");
        sb.append(this.b);
        sb.append(", local=");
        return PU1.e(sb, this.c, ")");
    }
}
