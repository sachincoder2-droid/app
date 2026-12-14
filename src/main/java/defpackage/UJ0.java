package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class UJ0 implements InterfaceC3145bd1 {
    public final RJ0 O;
    public final InterfaceC4802ho2 P;
    public final SJ0 Q;
    public final HashMap R = new HashMap();

    public UJ0(RJ0 rj0, InterfaceC4802ho2 interfaceC4802ho2) {
        this.O = rj0;
        this.P = interfaceC4802ho2;
        this.Q = (SJ0) rj0.b.a();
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
        return this.P.D0(i, i2, map, interfaceC0139Bi0);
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

    public final List b(int i, long j) {
        HashMap map = this.R;
        List list = (List) map.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        SJ0 sj0 = this.Q;
        Object key = sj0.getKey(i);
        List listF0 = this.P.f0(key, this.O.a(i, key, sj0.d(i)));
        int size = listF0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((InterfaceC2299Wc1) listF0.get(i2)).b(j));
        }
        map.put(Integer.valueOf(i), arrayList);
        return arrayList;
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.P.getLayoutDirection();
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

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 q(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return this.P.q(i, i2, map, interfaceC0139Bi0);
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
