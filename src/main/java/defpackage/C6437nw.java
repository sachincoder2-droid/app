package defpackage;

/* JADX INFO: renamed from: nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6437nw {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;

    public C6437nw(Object obj, String str, String str2, String str3, int i, int i2, boolean z) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = i2;
        this.g = z;
    }

    public static C6437nw a(C6437nw c6437nw, Object obj, String str, String str2, String str3, int i, int i2, boolean z, int i3) {
        Object obj2 = (i3 & 1) != 0 ? c6437nw.a : obj;
        String str4 = (i3 & 2) != 0 ? c6437nw.b : str;
        String str5 = (i3 & 4) != 0 ? c6437nw.c : str2;
        String str6 = (i3 & 8) != 0 ? c6437nw.d : str3;
        int i4 = (i3 & 16) != 0 ? c6437nw.e : i;
        int i5 = (i3 & 32) != 0 ? c6437nw.f : i2;
        boolean z2 = (i3 & 64) != 0 ? c6437nw.g : z;
        c6437nw.getClass();
        return new C6437nw(obj2, str4, str5, str6, i4, i5, z2);
    }

    public final boolean b() {
        return this.e >= 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6437nw)) {
            return false;
        }
        C6437nw c6437nw = (C6437nw) obj;
        return AbstractC2894ag3.b(this.a, c6437nw.a) && AbstractC2894ag3.b(this.b, c6437nw.b) && AbstractC2894ag3.b(this.c, c6437nw.c) && AbstractC2894ag3.b(this.d, c6437nw.d) && this.e == c6437nw.e && this.f == c6437nw.f && this.g == c6437nw.g;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallPeer(device=");
        sb.append(this.a);
        sb.append(", voice=");
        sb.append(this.b);
        sb.append(", speaker=");
        sb.append(this.c);
        sb.append(", brain=");
        sb.append(this.d);
        sb.append(", proto=");
        sb.append(this.e);
        sb.append(", hbSec=");
        sb.append(this.f);
        sb.append(", linePartial=");
        return PU1.e(sb, this.g, ")");
    }

    public /* synthetic */ C6437nw(Object obj, String str, String str2, String str3, int i, int i2, boolean z, int i3) {
        this((i3 & 1) != 0 ? null : obj, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) == 0 ? str3 : "", (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) == 0 ? z : false);
    }
}
