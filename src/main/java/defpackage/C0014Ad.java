package defpackage;

/* JADX INFO: renamed from: Ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0014Ad extends AbstractC0430Ed {
    public float a;

    public C0014Ad(float f) {
        this.a = f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final int b() {
        return 1;
    }

    @Override // defpackage.AbstractC0430Ed
    public final AbstractC0430Ed c() {
        return new C0014Ad(0.0f);
    }

    @Override // defpackage.AbstractC0430Ed
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.AbstractC0430Ed
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0014Ad) && ((C0014Ad) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
