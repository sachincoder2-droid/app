package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: wV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8731wV extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8731wV(InterfaceC2232Vl2 interfaceC2232Vl2, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC2232Vl2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        C7398rW2 c7398rW2;
        long j;
        switch (this.P) {
            case 0:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 1:
                ((InterfaceC0139Bi0) this.Q.getValue()).k(((G2) obj).O == -1 ? EnumC7943tZ.O : EnumC7943tZ.P);
                return UG2.a;
            case 2:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                long jA = R73.a(C2088Ub2.d(interfaceC2990b30.d()) / 2.0f, C2088Ub2.b(interfaceC2990b30.d()) / 2.0f);
                float fC = interfaceC2990b30.C(AbstractC0039Aj0.c0);
                float fC2 = C2088Ub2.c(interfaceC2990b30.d()) / 2.0f;
                interfaceC2990b30.G(C0247Cj0.d, fC2, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                long j2 = C0247Cj0.g;
                float f = fC / 2.0f;
                interfaceC2990b30.G(j2, fC2 - f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fC, 0.0f, 0, 0, null, 30), null, 3);
                interfaceC2990b30.G(j2, (fC2 - interfaceC2990b30.C(AbstractC0039Aj0.d0)) - f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fC, 0.0f, 0, 0, null, 30), null, 3);
                interfaceC2990b30.G(j2, (fC2 - interfaceC2990b30.C(AbstractC0039Aj0.e0)) - f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fC, 0.0f, 0, 0, null, 30), null, 3);
                float fC3 = interfaceC2990b30.C(AbstractC0039Aj0.f0);
                long j3 = C0247Cj0.e;
                float f2 = fC3 / 2.0f;
                InterfaceC2990b30.e0(interfaceC2990b30, j3, R73.a(C1935Sp1.e(jA) - f2, 0.0f), AbstractC4986iW.a(fC3, C2088Ub2.b(interfaceC2990b30.d())), 0.0f, null, 120);
                InterfaceC2990b30.e0(interfaceC2990b30, j3, R73.a(0.0f, C1935Sp1.f(jA) - f2), AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()), fC3), 0.0f, null, 120);
                long jFloatValue = (long) ((Number) this.Q.getValue()).floatValue();
                float fFloorMod = ((Math.floorMod(jFloatValue, 2400) / 2400) * 360.0f) - 90.0f;
                C7398rW2 c7398rW2H = interfaceC2990b30.H();
                long jC = c7398rW2H.C();
                c7398rW2H.t().o();
                try {
                    ((LW1) c7398rW2H.P).I(fFloorMod, jA);
                    Float fValueOf = Float.valueOf(0.0f);
                    long j4 = C8427vM.g;
                    try {
                        C5911ly1[] c5911ly1Arr = {new C5911ly1(fValueOf, new C8427vM(j4)), new C5911ly1(Float.valueOf(0.8055556f), new C8427vM(j4)), new C5911ly1(Float.valueOf(1.0f), new C8427vM(C8427vM.b(0.45f, C0247Cj0.q)))};
                        ArrayList arrayList = new ArrayList(3);
                        int i = 0;
                        while (i < 3) {
                            arrayList.add(new C8427vM(((C8427vM) c5911ly1Arr[i].P).a));
                            i++;
                            jA = jA;
                        }
                        long j5 = jA;
                        ArrayList arrayList2 = new ArrayList(3);
                        for (int i2 = 0; i2 < 3; i2++) {
                            arrayList2.add(Float.valueOf(((Number) c5911ly1Arr[i2].O).floatValue()));
                        }
                        C4006eq2 c4006eq2 = new C4006eq2(j5, arrayList, arrayList2);
                        j = jC;
                        try {
                            InterfaceC2990b30.W(interfaceC2990b30, c4006eq2, fC2, j5, 120);
                            AbstractC3708dj.p(c7398rW2H, j);
                            for (C2654Zn0 c2654Zn0 : AbstractC1618Po0.a) {
                                float fFloorMod2 = Math.floorMod(jFloatValue - ((long) c2654Zn0.e), 1600) / 1600;
                                float fC4 = fFloorMod2 < 0.5f ? AbstractC9028xb3.c(0.42f, 0.0f, 0.58f, 1.0f, fFloorMod2 / 0.5f) : 1.0f - AbstractC9028xb3.c(0.42f, 0.0f, 0.58f, 1.0f, (fFloorMod2 - 0.5f) / 0.5f);
                                float f3 = (0.75f * fC4) + 0.25f;
                                float f4 = (0.34999996f * fC4) + 0.8f;
                                float fC5 = interfaceC2990b30.C(c2654Zn0.c) / 2.0f;
                                interfaceC2990b30.G(C8427vM.b(f3, c2654Zn0.d), f4 * fC5, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(interfaceC2990b30.C(c2654Zn0.a) + fC5, interfaceC2990b30.C(c2654Zn0.b) + fC5), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                            }
                            return UG2.a;
                        } catch (Throwable th) {
                            th = th;
                            c7398rW2 = c7398rW2H;
                            AbstractC3708dj.p(c7398rW2, j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jC;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c7398rW2 = c7398rW2H;
                    j = jC;
                }
                break;
            case 3:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 4:
                return (Float) ((InterfaceC0139Bi0) this.Q.getValue()).k(Float.valueOf(((Number) obj).floatValue()));
            case 5:
                return (Boolean) ((InterfaceC0139Bi0) this.Q.getValue()).k((EnumC0080At1) obj);
            case 6:
                return new WB0(Kf3.a(((GY) obj).V(((K10) this.Q.getValue()).O), 0));
            case 7:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 8:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 9:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 10:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 11:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            case 12:
                ((QU1) obj).b(((Number) this.Q.getValue()).floatValue());
                return UG2.a;
            default:
                ((InterfaceC0139Bi0) this.Q.getValue()).k(new C1935Sp1(((C1935Sp1) obj).a));
                return UG2.a;
        }
    }
}
