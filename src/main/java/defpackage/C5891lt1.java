package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: lt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5891lt1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5891lt1(int i, Object obj, Object obj2) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    private final Object c(Object obj) {
        C8289uq0 c8289uq0;
        int i;
        float f;
        InterfaceC2990b30 interfaceC2990b30;
        InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b31.d()) / 10.0f;
        InterfaceC2990b30.e0(interfaceC2990b31, AbstractC8779wf2.e, 0L, 0L, 0.0f, null, 126);
        for (int i2 = 1; i2 < 101; i2++) {
            C1892Se2 c1892Se2 = C1892Se2.c;
            C5911ly1 c5911ly1G = AbstractC8746wY2.g(i2);
            int iIntValue = ((Number) c5911ly1G.O).intValue();
            int iIntValue2 = ((Number) c5911ly1G.P).intValue();
            long jA = R73.a(iIntValue * fD, (9 - iIntValue2) * fD);
            int i3 = (iIntValue2 * 3) + iIntValue;
            List list = AbstractC8779wf2.c;
            float f2 = fD - 2.0f;
            InterfaceC2990b30.e0(interfaceC2990b31, ((C8427vM) list.get(i3 % list.size())).a, C1935Sp1.i(jA, R73.a(1.0f, 1.0f)), AbstractC4986iW.a(f2, f2), 0.0f, null, 120);
            GA2 ga2 = (GA2) ((List) this.Q).get(i2 - 1);
            long jI = C1935Sp1.i(jA, R73.a(0.07f * fD, 0.04f * fD));
            long jC = C8427vM.h;
            C7192qj2 c7192qj2 = ga2.a.b.a;
            B92 b92 = c7192qj2.n;
            C7398rW2 c7398rW2H = interfaceC2990b31.H();
            long jC2 = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                LW1 lw1 = (LW1) c7398rW2H.P;
                lw1.M(C1935Sp1.e(jI), C1935Sp1.f(jI));
                C9550zY2.e(lw1, ga2);
                FA2 fa2 = ga2.a;
                AbstractC8032tt abstractC8032ttB = fa2.b.a.a.b();
                C0521Ez2 c0521Ez2 = c7192qj2.m;
                AbstractC3525d30 abstractC3525d30 = c7192qj2.p;
                ZA2 za2 = fa2.b;
                if (abstractC8032ttB == null || jC != 16) {
                    C7994tj1 c7994tj1 = ga2.b;
                    InterfaceC3024bA interfaceC3024bAT = interfaceC2990b31.H().t();
                    if (jC == 16) {
                        jC = za2.c();
                    }
                    c7994tj1.g(interfaceC3024bAT, AbstractC3399ca3.f(Float.NaN, jC), b92, c0521Ez2, abstractC3525d30, 3);
                } else {
                    ga2.b.i(interfaceC2990b31.H().t(), abstractC8032ttB, !Float.isNaN(Float.NaN) ? Float.NaN : za2.a.a.c(), b92, c0521Ez2, abstractC3525d30, 3);
                }
                c7398rW2H.t().k();
                c7398rW2H.W(jC2);
            } catch (Throwable th) {
                AbstractC3708dj.p(c7398rW2H, jC2);
                throw th;
            }
        }
        float f3 = 10 * fD;
        InterfaceC2990b30.e0(interfaceC2990b31, Qh3.d(4293913577L), R73.a(0.0f, f3 + 2.0f), AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b31.d()), (C2088Ub2.b(interfaceC2990b31.d()) - f3) - 2.0f), 0.0f, null, 120);
        C1892Se2 c1892Se3 = (C1892Se2) this.R;
        Iterator it = c1892Se3.a.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c8289uq0 = C8289uq0.n0;
            i = 0;
            f = 4.0f;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue3 = ((Number) entry.getKey()).intValue();
            int iIntValue4 = ((Number) entry.getValue()).intValue();
            C1892Se2 c1892Se4 = C1892Se2.c;
            C5911ly1 c5911ly1G2 = AbstractC8746wY2.g(iIntValue3);
            long j = C1935Sp1.j(fD, c5911ly1G2 == null ? R73.a((0 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G2.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G2.P).intValue()) + 0.5f));
            C5911ly1 c5911ly1G3 = AbstractC8746wY2.g(iIntValue4);
            long j2 = C1935Sp1.j(fD, c5911ly1G3 == null ? R73.a((0 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G3.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G3.P).intValue()) + 0.5f));
            long jH = C1935Sp1.h(j2, j);
            float fSqrt = (float) Math.sqrt((C1935Sp1.f(jH) * C1935Sp1.f(jH)) + (C1935Sp1.e(jH) * C1935Sp1.e(jH)));
            if (fSqrt < 1.0f) {
                interfaceC2990b30 = interfaceC2990b31;
            } else {
                long j3 = C1935Sp1.j(fD * 0.2f, R73.a((-C1935Sp1.f(jH)) / fSqrt, C1935Sp1.e(jH) / fSqrt));
                float f4 = 0.09f * fD;
                InterfaceC2990b30 interfaceC2990b32 = interfaceC2990b31;
                long j4 = jH;
                interfaceC2990b32.y(Qh3.b(855638016), C1935Sp1.i(C1935Sp1.i(j, j3), R73.a(3.0f, 4.0f)), C1935Sp1.i(C1935Sp1.i(j2, j3), R73.a(3.0f, 4.0f)), f4, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                long j5 = j;
                interfaceC2990b32.y(Qh3.b(855638016), C1935Sp1.i(C1935Sp1.h(j, j3), R73.a(3.0f, 4.0f)), C1935Sp1.i(C1935Sp1.h(j2, j3), R73.a(3.0f, 4.0f)), f4, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                int i4 = (int) (fSqrt / (0.38f * fD));
                int i5 = i4 < 2 ? 2 : i4;
                int i6 = 1;
                while (i6 < i5) {
                    long j6 = j4;
                    long j7 = j5;
                    long jI2 = C1935Sp1.i(j7, C1935Sp1.j(i6 / i5, j6));
                    interfaceC2990b31.y(AbstractC8779wf2.g, C1935Sp1.i(jI2, j3), C1935Sp1.h(jI2, j3), f4 * 0.75f, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    i6++;
                    j4 = j6;
                    j5 = j7;
                }
                long j8 = j5;
                long j9 = AbstractC8779wf2.f;
                interfaceC2990b30 = interfaceC2990b31;
                interfaceC2990b31.y(j9, C1935Sp1.i(j8, j3), C1935Sp1.i(j2, j3), f4, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                interfaceC2990b30.y(j9, C1935Sp1.h(j8, j3), C1935Sp1.h(j2, j3), f4, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            }
            interfaceC2990b31 = interfaceC2990b30;
            fD = fD;
            c1892Se3 = c1892Se3;
        }
        InterfaceC2990b30 interfaceC2990b33 = interfaceC2990b31;
        float f5 = fD;
        float f6 = 3.0f;
        Iterator it2 = c1892Se3.b.entrySet().iterator();
        int i7 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            Map.Entry entry2 = (Map.Entry) next;
            int iIntValue5 = ((Number) entry2.getKey()).intValue();
            int iIntValue6 = ((Number) entry2.getValue()).intValue();
            List list2 = AbstractC8779wf2.h;
            C5911ly1 c5911ly1 = (C5911ly1) list2.get(i7 % list2.size());
            long j10 = ((C8427vM) c5911ly1.O).a;
            long j11 = ((C8427vM) c5911ly1.P).a;
            List listC = c8289uq0.C(iIntValue5, iIntValue6);
            ZB0 zb0 = new ZB0(i, 28, 1);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
            YB0 it3 = zb0.iterator();
            while (it3.Q) {
                C8289uq0 c8289uq1 = c8289uq0;
                float f7 = f5;
                arrayList.add(new C1935Sp1(C1935Sp1.j(f7, C8289uq0.e(it3.a() / 28, listC))));
                f5 = f7;
                c8289uq0 = c8289uq1;
            }
            C8289uq0 c8289uq2 = c8289uq0;
            float f8 = f5;
            int i9 = 0;
            while (i9 < 28) {
                float f9 = (0.3f - ((i9 / 28) * 0.22f)) * f8;
                long jB = Qh3.b(855638016);
                long j12 = j11;
                long jI3 = C1935Sp1.i(((C1935Sp1) arrayList.get(i9)).a, R73.a(f6, f));
                int i10 = i9 + 1;
                interfaceC2990b33.y(jB, jI3, C1935Sp1.i(((C1935Sp1) arrayList.get(i10)).a, R73.a(f6, f)), f9, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                arrayList = arrayList;
                f8 = f8;
                c8289uq2 = c8289uq2;
                i9 = i10;
                j11 = j12;
                j10 = j10;
                it2 = it2;
                f = f;
                f6 = 3.0f;
            }
            Iterator it4 = it2;
            long j13 = j11;
            long j14 = j10;
            float f10 = f;
            ArrayList arrayList2 = arrayList;
            C8289uq0 c8289uq3 = c8289uq2;
            float f11 = f8;
            int i11 = 0;
            while (i11 < 28) {
                int i12 = i11 + 1;
                interfaceC2990b33.y((i11 / 3) % 2 == 0 ? j14 : j13, ((C1935Sp1) arrayList2.get(i11)).a, ((C1935Sp1) arrayList2.get(i12)).a, (0.3f - ((i11 / 28) * 0.22f)) * f11, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                i11 = i12;
            }
            long j15 = ((C1935Sp1) arrayList2.get(0)).a;
            long jH2 = C1935Sp1.h(((C1935Sp1) arrayList2.get(0)).a, ((C1935Sp1) arrayList2.get(2)).a);
            long jB2 = C1935Sp1.b(AbstractC9316yf3.b((float) Math.sqrt((C1935Sp1.f(jH2) * C1935Sp1.f(jH2)) + (C1935Sp1.e(jH2) * C1935Sp1.e(jH2))), 0.01f), jH2);
            long jA2 = R73.a(-C1935Sp1.f(jB2), C1935Sp1.e(jB2));
            long jI4 = C1935Sp1.i(j15, C1935Sp1.j(f11 * 0.2f, jB2));
            float f12 = 0.14f * f11;
            float f13 = f11 * 0.05f;
            float f14 = 0.03f * f11;
            long j16 = j15;
            interfaceC2990b33.y(Qh3.d(4292149248L), jI4, C1935Sp1.i(C1935Sp1.i(jI4, C1935Sp1.j(f12, jB2)), C1935Sp1.j(f13, jA2)), f14, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            long j17 = jA2;
            long j18 = jB2;
            interfaceC2990b33.y(Qh3.d(4292149248L), jI4, C1935Sp1.h(C1935Sp1.i(jI4, C1935Sp1.j(f12, jB2)), C1935Sp1.j(f13, jA2)), f14, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2990b33.G(j14, f11 * 0.21f, (120 & 4) != 0 ? interfaceC2990b33.b0() : j16, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
            Iterator it5 = AbstractC6820pM.i(Float.valueOf(1.0f), Float.valueOf(-1.0f)).iterator();
            while (it5.hasNext()) {
                long j19 = j18;
                long j20 = j16;
                long j21 = j17;
                long jI5 = C1935Sp1.i(C1935Sp1.i(j20, C1935Sp1.j(f11 * 0.07f, j19)), C1935Sp1.j(f11 * 0.09f * ((Number) it5.next()).floatValue(), j21));
                interfaceC2990b33.G(C8427vM.d, f11 * 0.055f, (120 & 4) != 0 ? interfaceC2990b33.b0() : jI5, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                interfaceC2990b33.G(C8427vM.b, f11 * 0.028f, (120 & 4) != 0 ? interfaceC2990b33.b0() : C1935Sp1.i(jI5, C1935Sp1.j(f11 * 0.012f, j19)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                j18 = j19;
                j17 = j21;
                j16 = j20;
            }
            i7 = i8;
            i = 0;
            f5 = f11;
            c8289uq0 = c8289uq3;
            it2 = it4;
            f = f10;
            f6 = 3.0f;
        }
        return UG2.a;
    }

    private final Object e(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        ((InterfaceC6123mk1) this.Q).setValue(bool);
        ((S72) this.R).l().edit().putBoolean("subagent_use_custom", zBooleanValue).apply();
        return UG2.a;
    }

    private final Object f(Object obj) {
        HashMap map = C0789Ho2.d;
        String str = (String) this.Q;
        SD0 sd0 = (SD0) this.R;
        synchronized (map) {
            if (map.get(str) == sd0) {
                map.remove(str);
            }
        }
        return UG2.a;
    }

    private final Object h(Object obj) {
        C9034xd c9034xd = (C9034xd) obj;
        ((InterfaceC0555Fi0) this.Q).j(c9034xd.e.getValue(), ((UF2) this.R).b.k(c9034xd.f));
        return UG2.a;
    }

    private final Object l(Object obj) {
        ((C8590vy1) this.R).i(((Number) obj).longValue());
        ((InterfaceC6123mk1) this.Q).setValue(EnumC4305fy1.Q);
        return UG2.a;
    }

    private final Object m(Object obj) {
        C9138y1 c9138y1 = new C9138y1((Context) this.R, 6);
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.Q;
        interfaceC6289nN0.f().a(c9138y1);
        return new C4317g1(interfaceC6289nN0, c9138y1, 14);
    }

    /* JADX WARN: Code duplicated, block: B:349:0x084c  */
    /* JADX WARN: Code duplicated, block: B:391:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0202  */
    /* JADX WARN: Code duplicated, block: B:91:0x020b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v21 java.lang.Object, still in use, count: 2, list:
          (r12v21 java.lang.Object) from 0x01fe: PHI (r12 I:??) = (r12v15 java.lang.Object), (r12v21 java.lang.Object) binds: [B:86:0x01fd, B:394:0x01fe] A[DONT_GENERATE, DONT_INLINE]
          (r12v21 java.lang.Object) from 0x01f4: CHECK_CAST (Xq0) (r12v21 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.InterfaceC0139Bi0
    public final java.lang.Object k(java.lang.Object r41) {
        /*
            Method dump skipped, instruction units count: 2462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5891lt1.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5891lt1(InterfaceC0555Fi0 interfaceC0555Fi0) {
        super(1);
        this.P = 26;
        UF2 uf2 = VJ2.a;
        this.Q = interfaceC0555Fi0;
        this.R = uf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5891lt1(Object obj, InterfaceC2232Vl2 interfaceC2232Vl2, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = interfaceC2232Vl2;
    }
}
