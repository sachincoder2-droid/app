package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class QI0 implements InterfaceC4802ho2, InterfaceC3145bd1 {
    public final /* synthetic */ SI0 O;
    public final /* synthetic */ XI0 P;

    public QI0(XI0 xi0) {
        this.P = xi0;
        this.O = xi0.V;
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
        return this.O.D0(i, i2, map, interfaceC0139Bi0);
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
        return this.O.P;
    }

    @Override // defpackage.InterfaceC4802ho2
    public final List f0(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        XI0 xi0 = this.P;
        HI0 hi0 = (HI0) xi0.U.get(obj);
        List listM = hi0 != null ? hi0.m() : null;
        if (listM != null) {
            return listM;
        }
        C8266uk1 c8266uk1 = xi0.a0;
        int i = c8266uk1.Q;
        int i2 = xi0.S;
        if (i < i2) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        if (i == i2) {
            c8266uk1.c(obj);
        } else {
            Object[] objArr = c8266uk1.O;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        xi0.S++;
        HashMap map = xi0.X;
        if (!map.containsKey(obj)) {
            xi0.Z.put(obj, xi0.g(obj, interfaceC0555Fi0));
            HI0 hi1 = xi0.O;
            if (hi1.l0.c == 3) {
                hi1.R(true);
            } else {
                HI0.S(hi1, true, 6);
            }
        }
        HI0 hi2 = (HI0) map.get(obj);
        if (hi2 == null) {
            return Q50.O;
        }
        List listT0 = hi2.l0.r.t0();
        C7462rk1 c7462rk1 = (C7462rk1) listT0;
        int i3 = c7462rk1.O.Q;
        for (int i4 = 0; i4 < i3; i4++) {
            ((NI0) c7462rk1.get(i4)).v0.b = true;
        }
        return listT0;
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O.O;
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
        return this.O.Q;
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
        return this.O.u();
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
