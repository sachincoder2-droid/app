package defpackage;

/* JADX INFO: renamed from: cB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3296cB0 implements InterfaceC1967Sx1 {
    public final UU2 a;
    public final GY b;

    public C3296cB0(UU2 uu2, GY gy) {
        this.a = uu2;
        this.b = gy;
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float a(EnumC8144uI0 enumC8144uI0) {
        UU2 uu2 = this.a;
        GY gy = this.b;
        return gy.z0(uu2.d(gy, enumC8144uI0));
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float b(EnumC8144uI0 enumC8144uI0) {
        UU2 uu2 = this.a;
        GY gy = this.b;
        return gy.z0(uu2.c(gy, enumC8144uI0));
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float c() {
        UU2 uu2 = this.a;
        GY gy = this.b;
        return gy.z0(uu2.a(gy));
    }

    @Override // defpackage.InterfaceC1967Sx1
    public final float d() {
        UU2 uu2 = this.a;
        GY gy = this.b;
        return gy.z0(uu2.b(gy));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3296cB0)) {
            return false;
        }
        C3296cB0 c3296cB0 = (C3296cB0) obj;
        return AbstractC2894ag3.b(this.a, c3296cB0.a) && AbstractC2894ag3.b(this.b, c3296cB0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ')';
    }
}
