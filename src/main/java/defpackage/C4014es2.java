package defpackage;

/* JADX INFO: renamed from: es2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4014es2 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public C4014es2(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4014es2)) {
            return false;
        }
        C4014es2 c4014es2 = (C4014es2) obj;
        return this.a == c4014es2.a && this.b == c4014es2.b && this.c == c4014es2.c && this.d == c4014es2.d && this.e == c4014es2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Caps(nfc=");
        sb.append(this.a);
        sb.append(", nfcOn=");
        sb.append(this.b);
        sb.append(", hce=");
        sb.append(this.c);
        sb.append(", p2p=");
        sb.append(this.d);
        sb.append(", api=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
