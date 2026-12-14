package defpackage;

/* JADX INFO: renamed from: t11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7800t11 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public C7800t11(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7800t11)) {
            return false;
        }
        C7800t11 c7800t11 = (C7800t11) obj;
        return AbstractC2894ag3.b(this.a, c7800t11.a) && this.b == c7800t11.b && this.c == c7800t11.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DelegatedChat(name=");
        sb.append(this.a);
        sb.append(", business=");
        sb.append(this.b);
        sb.append(", isGroup=");
        return PU1.e(sb, this.c, ")");
    }
}
