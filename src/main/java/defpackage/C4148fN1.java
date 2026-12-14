package defpackage;

/* JADX INFO: renamed from: fN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4148fN1 {
    public final C6986pz0 a;
    public final int b;
    public final String c;

    public C4148fN1(int i, C6986pz0 c6986pz0, String str) {
        this.a = c6986pz0;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4148fN1)) {
            return false;
        }
        C4148fN1 c4148fN1 = (C4148fN1) obj;
        return AbstractC2894ag3.b(this.a, c4148fN1.a) && this.b == c4148fN1.b && AbstractC2894ag3.b(this.c, c4148fN1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickAction(icon=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", command=");
        return NK.h(sb, this.c, ")");
    }
}
