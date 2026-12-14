package defpackage;

/* JADX INFO: renamed from: De, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330De implements InterfaceC0850Ie {
    public final String a;
    public final boolean b;

    public C0330De(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0330De)) {
            return false;
        }
        C0330De c0330De = (C0330De) obj;
        return AbstractC2894ag3.b(this.a, c0330De.a) && this.b == c0330De.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadKey(detail=");
        sb.append(this.a);
        sb.append(", local=");
        return PU1.e(sb, this.b, ")");
    }
}
