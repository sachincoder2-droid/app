package defpackage;

/* JADX INFO: renamed from: wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8812wn implements InterfaceC9080xn {
    public final String a;
    public final int b;

    public C8812wn(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8812wn)) {
            return false;
        }
        C8812wn c8812wn = (C8812wn) obj;
        return AbstractC2894ag3.b(this.a, c8812wn.a) && this.b == c8812wn.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(this.a);
        sb.append(", installed=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
