package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RC0 implements InterfaceC3145bd1, JC0 {
    public final EnumC8144uI0 O;
    public final /* synthetic */ JC0 P;

    public RC0(JC0 jc0, EnumC8144uI0 enumC8144uI0) {
        this.O = enumC8144uI0;
        this.P = jc0;
    }

    @Override // defpackage.GY
    public final float B0(float f) {
        return this.P.B0(f);
    }

    @Override // defpackage.GY
    public final float C(float f) {
        return this.P.C(f);
    }

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 D0(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new QC0(i, i2, map);
        }
        Cf3.d("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.GY
    public final int K(long j) {
        return this.P.K(j);
    }

    @Override // defpackage.GY
    public final float M(long j) {
        return this.P.M(j);
    }

    @Override // defpackage.GY
    public final int V(float f) {
        return this.P.V(f);
    }

    @Override // defpackage.GY
    public final float a() {
        return this.P.a();
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O;
    }

    @Override // defpackage.GY
    public final long h0(long j) {
        return this.P.h0(j);
    }

    @Override // defpackage.GY
    public final float l0(long j) {
        return this.P.l0(j);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.P.p();
    }

    @Override // defpackage.GY
    public final long r0(float f) {
        return this.P.r0(f);
    }

    @Override // defpackage.JC0
    public final boolean u() {
        return this.P.u();
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return this.P.w(f);
    }

    @Override // defpackage.GY
    public final long x(long j) {
        return this.P.x(j);
    }

    @Override // defpackage.GY
    public final float z0(int i) {
        return this.P.z0(i);
    }
}
