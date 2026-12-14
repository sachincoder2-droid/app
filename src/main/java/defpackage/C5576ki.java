package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5576ki implements InterfaceC3145bd1, JC0 {
    public final DI0 O;

    public C5576ki(DI0 di0) {
        this.O = di0;
    }

    @Override // defpackage.GY
    public final float B0(float f) {
        return f / this.O.a();
    }

    @Override // defpackage.GY
    public final float C(float f) {
        return this.O.a() * f;
    }

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 D0(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C5308ji(i, i2, map, interfaceC0139Bi0, this, 0);
        }
        Cf3.d("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.GY
    public final int K(long j) {
        return this.O.K(j);
    }

    @Override // defpackage.GY
    public final float M(long j) {
        return this.O.M(j);
    }

    @Override // defpackage.GY
    public final int V(float f) {
        return this.O.V(f);
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O.a();
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O.Z.g0;
    }

    @Override // defpackage.GY
    public final long h0(long j) {
        return this.O.h0(j);
    }

    @Override // defpackage.GY
    public final float l0(long j) {
        return this.O.l0(j);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.O.p();
    }

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 q(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return this.O.D0(i, i2, map, interfaceC0139Bi0);
    }

    @Override // defpackage.GY
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.JC0
    public final boolean u() {
        return false;
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return this.O.w(f);
    }

    @Override // defpackage.GY
    public final long x(long j) {
        return this.O.x(j);
    }

    @Override // defpackage.GY
    public final float z0(int i) {
        return this.O.z0(i);
    }
}
