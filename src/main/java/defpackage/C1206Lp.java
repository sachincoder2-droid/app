package defpackage;

/* JADX INFO: renamed from: Lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1206Lp implements W8 {
    public final float a;

    public C1206Lp(float f) {
        this.a = f;
    }

    @Override // defpackage.W8
    public final int a(int i, int i2, EnumC8144uI0 enumC8144uI0) {
        float f = (i2 - i) / 2.0f;
        EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
        float f2 = this.a;
        if (enumC8144uI0 != enumC8144uI1) {
            f2 *= -1;
        }
        return Math.round((1 + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1206Lp) && Float.compare(this.a, ((C1206Lp) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
