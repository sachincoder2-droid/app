package defpackage;

/* JADX INFO: renamed from: Ux1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2175Ux1 implements InterfaceC1967Sx1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C2175Ux1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative".toString());
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative".toString());
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative".toString());
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative".toString());
        }
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float a(EnumC8144uI0 enumC8144uI0) {
        return enumC8144uI0 == EnumC8144uI0.O ? this.a : this.c;
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float b(EnumC8144uI0 enumC8144uI0) {
        return enumC8144uI0 == EnumC8144uI0.O ? this.c : this.a;
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2175Ux1)) {
            return false;
        }
        C2175Ux1 c2175Ux1 = (C2175Ux1) obj;
        return K10.a(this.a, c2175Ux1.a) && K10.a(this.b, c2175Ux1.b) && K10.a(this.c, c2175Ux1.c) && K10.a(this.d, c2175Ux1.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) K10.b(this.a)) + ", top=" + ((Object) K10.b(this.b)) + ", end=" + ((Object) K10.b(this.c)) + ", bottom=" + ((Object) K10.b(this.d)) + ')';
    }
}
