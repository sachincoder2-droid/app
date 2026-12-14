package defpackage;

/* JADX INFO: renamed from: pz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6986pz0 {
    public static final C6718oz0 k = new C6718oz0();
    public static int l;
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final YJ2 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public C6986pz0(String str, float f, float f2, float f3, float f4, YJ2 yj2, long j, int i, boolean z) {
        int i2;
        synchronized (k) {
            i2 = l;
            l = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = yj2;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6986pz0)) {
            return false;
        }
        C6986pz0 c6986pz0 = (C6986pz0) obj;
        return AbstractC2894ag3.b(this.a, c6986pz0.a) && K10.a(this.b, c6986pz0.b) && K10.a(this.c, c6986pz0.c) && this.d == c6986pz0.d && this.e == c6986pz0.e && AbstractC2894ag3.b(this.f, c6986pz0.f) && C8427vM.c(this.g, c6986pz0.g) && We3.h(this.h, c6986pz0.h) && this.i == c6986pz0.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = C8427vM.i;
        return Boolean.hashCode(this.i) + AbstractC0707Gu0.q(this.h, PU1.b(this.g, iHashCode, 31), 31);
    }
}
