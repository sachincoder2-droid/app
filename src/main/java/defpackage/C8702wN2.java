package defpackage;

/* JADX INFO: renamed from: wN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8702wN2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final float e;
    public final boolean f;

    public C8702wN2(String str, String str2, String str3, String str4, float f, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = f;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8702wN2)) {
            return false;
        }
        C8702wN2 c8702wN2 = (C8702wN2) obj;
        return AbstractC2894ag3.b(this.a, c8702wN2.a) && AbstractC2894ag3.b(this.b, c8702wN2.b) && AbstractC2894ag3.b(this.c, c8702wN2.c) && AbstractC2894ag3.b(this.d, c8702wN2.d) && Float.compare(this.e, c8702wN2.e) == 0 && this.f == c8702wN2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC1258Mc0.g(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TwinPair(upperName=");
        sb.append(this.a);
        sb.append(", upperRole=");
        sb.append(this.b);
        sb.append(", lowerName=");
        sb.append(this.c);
        sb.append(", lowerRole=");
        sb.append(this.d);
        sb.append(", share=");
        sb.append(this.e);
        sb.append(", kept=");
        return PU1.e(sb, this.f, ")");
    }
}
