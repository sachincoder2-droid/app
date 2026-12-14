package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FS0 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final long f;
    public final AbstractC7188qi3 g;
    public final long h;

    public FS0(boolean z, boolean z2, int i, int i2, String str, long j, AbstractC7188qi3 abstractC7188qi3, long j2) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = j;
        this.g = abstractC7188qi3;
        this.h = j2;
    }

    public static FS0 a(FS0 fs0, boolean z, boolean z2, int i, int i2, String str, long j, AbstractC7188qi3 abstractC7188qi3, long j2, int i3) {
        boolean z3 = (i3 & 1) != 0 ? fs0.a : z;
        boolean z4 = (i3 & 2) != 0 ? fs0.b : z2;
        int i4 = (i3 & 4) != 0 ? fs0.c : i;
        int i5 = (i3 & 8) != 0 ? fs0.d : i2;
        String str2 = (i3 & 16) != 0 ? fs0.e : str;
        long j3 = (i3 & 32) != 0 ? fs0.f : j;
        AbstractC7188qi3 abstractC7188qi4 = (i3 & 64) != 0 ? fs0.g : abstractC7188qi3;
        long j4 = (i3 & 128) != 0 ? fs0.h : j2;
        fs0.getClass();
        return new FS0(z3, z4, i4, i5, str2, j3, abstractC7188qi4, j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FS0)) {
            return false;
        }
        FS0 fs0 = (FS0) obj;
        return this.a == fs0.a && this.b == fs0.b && this.c == fs0.c && this.d == fs0.d && AbstractC2894ag3.b(this.e, fs0.e) && this.f == fs0.f && AbstractC2894ag3.b(this.g, fs0.g) && this.h == fs0.h;
    }

    public final int hashCode() {
        int iB = PU1.b(this.f, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31), this.e, 31), 31);
        AbstractC7188qi3 abstractC7188qi3 = this.g;
        return Long.hashCode(this.h) + ((iB + (abstractC7188qi3 == null ? 0 : abstractC7188qi3.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(rolling=");
        sb.append(this.a);
        sb.append(", sending=");
        sb.append(this.b);
        sb.append(", roll=");
        sb.append(this.c);
        sb.append(", rollSeq=");
        sb.append(this.d);
        sb.append(", rollRoom=");
        sb.append(this.e);
        sb.append(", diceId=");
        sb.append(this.f);
        sb.append(", error=");
        sb.append(this.g);
        sb.append(", errorAt=");
        return AbstractC3708dj.i(this.h, ")", sb);
    }
}
