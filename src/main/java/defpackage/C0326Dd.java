package defpackage;

/* JADX INFO: renamed from: Dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0326Dd extends AbstractC0430Ed {
    public float a;
    public float b;
    public float c;
    public float d;

    public C0326Dd(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.AbstractC0430Ed
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.AbstractC0430Ed
    public final int b() {
        return 4;
    }

    @Override // defpackage.AbstractC0430Ed
    public final AbstractC0430Ed c() {
        return new C0326Dd(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC0430Ed
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0326Dd) {
            C0326Dd c0326Dd = (C0326Dd) obj;
            if (c0326Dd.a == this.a && c0326Dd.b == this.b && c0326Dd.c == this.c && c0326Dd.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c + ", v4 = " + this.d;
    }
}
