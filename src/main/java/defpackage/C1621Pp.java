package defpackage;

/* JADX INFO: renamed from: Pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1621Pp extends AbstractC5375jy1 {
    public final C6613ob e;
    public final long f;
    public final long g;
    public int h = 1;
    public final long i;
    public float j;
    public C0482Eq k;

    public C1621Pp(C6613ob c6613ob, long j, long j2) {
        int i;
        int i2;
        this.e = c6613ob;
        this.f = j;
        this.g = j2;
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i = (int) (j2 >> 32)) < 0 || (i2 = (int) (j2 & 4294967295L)) < 0 || i > c6613ob.a.getWidth() || i2 > c6613ob.a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.i = j2;
        this.j = 1.0f;
    }

    @Override // defpackage.AbstractC5375jy1
    public final void a(float f) {
        this.j = f;
    }

    @Override // defpackage.AbstractC5375jy1
    public final void b(C0482Eq c0482Eq) {
        this.k = c0482Eq;
    }

    @Override // defpackage.AbstractC5375jy1
    public final long d() {
        return Mf3.d(this.i);
    }

    @Override // defpackage.AbstractC5375jy1
    public final void e(InterfaceC2990b30 interfaceC2990b30) {
        long jA = Mf3.a(Math.round(C2088Ub2.d(interfaceC2990b30.d())), Math.round(C2088Ub2.b(interfaceC2990b30.d())));
        float f = this.j;
        C0482Eq c0482Eq = this.k;
        int i = this.h;
        InterfaceC2990b30.j(interfaceC2990b30, this.e, this.f, this.g, 0L, jA, f, c0482Eq, i, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1621Pp)) {
            return false;
        }
        C1621Pp c1621Pp = (C1621Pp) obj;
        return AbstractC2894ag3.b(this.e, c1621Pp.e) && WB0.a(this.f, c1621Pp.f) && C3568dC0.a(this.g, c1621Pp.g) && AbstractC3018b83.b(this.h, c1621Pp.h);
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + PU1.b(this.g, PU1.b(this.f, this.e.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.e);
        sb.append(", srcOffset=");
        sb.append((Object) WB0.d(this.f));
        sb.append(", srcSize=");
        sb.append((Object) C3568dC0.d(this.g));
        sb.append(", filterQuality=");
        int i = this.h;
        if (AbstractC3018b83.b(i, 0)) {
            str = "None";
        } else if (AbstractC3018b83.b(i, 1)) {
            str = "Low";
        } else if (AbstractC3018b83.b(i, 2)) {
            str = "Medium";
        } else {
            str = AbstractC3018b83.b(i, 3) ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
