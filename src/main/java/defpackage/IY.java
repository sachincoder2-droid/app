package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IY implements GY {
    public final float O;
    public final float P;
    public final InterfaceC1067Kg0 Q;

    public IY(float f, float f2, InterfaceC1067Kg0 interfaceC1067Kg0) {
        this.O = f;
        this.P = f2;
        this.Q = interfaceC1067Kg0;
    }

    @Override // defpackage.GY
    public final float M(long j) {
        if (C3566dB2.a(C3298cB2.b(j), 4294967296L)) {
            return this.Q.b(C3298cB2.c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IY)) {
            return false;
        }
        IY iy = (IY) obj;
        return Float.compare(this.O, iy.O) == 0 && Float.compare(this.P, iy.P) == 0 && AbstractC2894ag3.b(this.Q, iy.Q);
    }

    public final int hashCode() {
        return this.Q.hashCode() + AbstractC1258Mc0.g(this.P, Float.hashCode(this.O) * 31, 31);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.P;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.O + ", fontScale=" + this.P + ", converter=" + this.Q + ')';
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return Xa3.p(this.Q.a(f), 4294967296L);
    }
}
