package defpackage;

/* JADX INFO: renamed from: fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4271fq implements InterfaceC4539gq {
    public final A01 a;
    public final C9403z01 b;
    public final String c;

    public C4271fq(A01 a01, C9403z01 c9403z01, String str) {
        this.a = a01;
        this.b = c9403z01;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4271fq)) {
            return false;
        }
        C4271fq c4271fq = (C4271fq) obj;
        return AbstractC2894ag3.b(this.a, c4271fq.a) && AbstractC2894ag3.b(this.b, c4271fq.b) && AbstractC2894ag3.b(this.c, c4271fq.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C9403z01 c9403z01 = this.b;
        return this.c.hashCode() + ((iHashCode + (c9403z01 == null ? 0 : c9403z01.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(state=");
        sb.append(this.a);
        sb.append(", info=");
        sb.append(this.b);
        sb.append(", accessKey=");
        return NK.h(sb, this.c, ")");
    }
}
