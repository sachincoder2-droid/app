package defpackage;

/* JADX INFO: renamed from: oU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6586oU1 {
    public final int a;
    public final C1794Rg0 b;
    public final int c;
    public final C1690Qg0 d;
    public final int e;

    public C6586oU1(int i, C1794Rg0 c1794Rg0, int i2, C1690Qg0 c1690Qg0, int i3) {
        this.a = i;
        this.b = c1794Rg0;
        this.c = i2;
        this.d = c1690Qg0;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6586oU1)) {
            return false;
        }
        C6586oU1 c6586oU1 = (C6586oU1) obj;
        if (this.a != c6586oU1.a) {
            return false;
        }
        if (!AbstractC2894ag3.b(this.b, c6586oU1.b)) {
            return false;
        }
        if (C1378Ng0.a(this.c, c6586oU1.c) && AbstractC2894ag3.b(this.d, c6586oU1.d)) {
            return AbstractC6235n93.b(this.e, c6586oU1.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.a.hashCode() + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.c, ((this.a * 31) + this.b.O) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=" + ((Object) C1378Ng0.b(this.c)) + ", loadingStrategy=" + ((Object) AbstractC6235n93.f(this.e)) + ')';
    }
}
