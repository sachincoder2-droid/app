package defpackage;

/* JADX INFO: renamed from: rD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7322rD2 {
    public final boolean a;
    public final int b;
    public final String c;
    public final boolean d;

    public C7322rD2(int i, String str, boolean z, boolean z2) {
        this.a = z;
        this.b = i;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7322rD2)) {
            return false;
        }
        C7322rD2 c7322rD2 = (C7322rD2) obj;
        return this.a == c7322rD2.a && this.b == c7322rD2.b && AbstractC2894ag3.b(this.c, c7322rD2.c) && this.d == c7322rD2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, Boolean.hashCode(this.a) * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisarmDecision(allowed=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(AbstractC7055qD2.s(this.b));
        sb.append(", spoken=");
        sb.append(this.c);
        sb.append(", intrusion=");
        return PU1.e(sb, this.d, ")");
    }
}
