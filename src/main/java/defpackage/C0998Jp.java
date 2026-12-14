package defpackage;

/* JADX INFO: renamed from: Jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0998Jp implements W8 {
    public final float a;

    public C0998Jp(float f) {
        this.a = f;
    }

    @Override // defpackage.W8
    public final int a(int i, int i2, EnumC8144uI0 enumC8144uI0) {
        return Math.round((1 + this.a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0998Jp) && Float.compare(this.a, ((C0998Jp) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
