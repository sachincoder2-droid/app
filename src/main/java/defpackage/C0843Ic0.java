package defpackage;

/* JADX INFO: renamed from: Ic0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0843Ic0 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;

    public C0843Ic0(long j, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final EnumC0323Dc0 a(C0739Hc0 c0739Hc0) {
        boolean zU = C6536oI.U(32, this.a);
        EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.b0;
        if (!zU || !C6536oI.U(64, this.d)) {
            return enumC0323Dc0;
        }
        long j = this.c;
        if (j <= 0) {
            return enumC0323Dc0;
        }
        if (c0739Hc0 == null || j <= c0739Hc0.a) {
            return null;
        }
        return EnumC0323Dc0.V;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0843Ic0)) {
            return false;
        }
        C0843Ic0 c0843Ic0 = (C0843Ic0) obj;
        return AbstractC2894ag3.b(this.a, c0843Ic0.a) && AbstractC2894ag3.b(this.b, c0843Ic0.b) && this.c == c0843Ic0.c && AbstractC2894ag3.b(this.d, c0843Ic0.d) && AbstractC2894ag3.b(this.e, c0843Ic0.e) && AbstractC2894ag3.b(this.f, c0843Ic0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileOffer(fileId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", mime=");
        sb.append(this.e);
        sb.append(", note=");
        return NK.h(sb, this.f, ")");
    }
}
