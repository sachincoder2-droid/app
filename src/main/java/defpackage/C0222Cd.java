package defpackage;

/* JADX INFO: renamed from: Cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0222Cd extends AbstractC0430Ed {
    public float a;
    public float b;
    public float c;

    public C0222Cd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.AbstractC0430Ed
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.AbstractC0430Ed
    public final int b() {
        return 3;
    }

    @Override // defpackage.AbstractC0430Ed
    public final AbstractC0430Ed c() {
        return new C0222Cd(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC0430Ed
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0222Cd) {
            C0222Cd c0222Cd = (C0222Cd) obj;
            if (c0222Cd.a == this.a && c0222Cd.b == this.b && c0222Cd.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c;
    }
}
