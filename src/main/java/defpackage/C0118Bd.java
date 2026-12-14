package defpackage;

/* JADX INFO: renamed from: Bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0118Bd extends AbstractC0430Ed {
    public float a;
    public float b;

    public C0118Bd(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.AbstractC0430Ed
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // defpackage.AbstractC0430Ed
    public final int b() {
        return 2;
    }

    @Override // defpackage.AbstractC0430Ed
    public final AbstractC0430Ed c() {
        return new C0118Bd(0.0f, 0.0f);
    }

    @Override // defpackage.AbstractC0430Ed
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0118Bd) {
            C0118Bd c0118Bd = (C0118Bd) obj;
            if (c0118Bd.a == this.a && c0118Bd.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
