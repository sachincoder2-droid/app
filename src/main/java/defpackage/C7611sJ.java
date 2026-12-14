package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: sJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7611sJ extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7611sJ(InterfaceC6123mk1 interfaceC6123mk1, long j, String str, InterfaceC6123mk1 interfaceC6123mk2, C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.R = interfaceC6123mk1;
        this.Q = j;
        this.V = str;
        this.S = interfaceC6123mk2;
        this.W = c5468kJ;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        InterfaceC2990b30 interfaceC2990b30;
        long jI;
        float fH;
        long jA;
        int i = 6;
        UG2 ug2 = UG2.a;
        Object obj2 = this.W;
        Object obj3 = this.V;
        Object obj4 = this.T;
        long j = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        Object obj5 = this.S;
        switch (this.P) {
            case 0:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                if (((List) interfaceC6123mk2.getValue()).isEmpty()) {
                    C6009mK0.i(c6009mK0, null, AbstractC4954iO.b, 3);
                }
                C6009mK0.k(c6009mK0, ((List) interfaceC6123mk2.getValue()).size(), null, new JN(new C7343rJ(this.Q, this.R, (String) obj3, (InterfaceC6123mk1) obj5, (C5468kJ) obj2, (InterfaceC6123mk1) obj4), true, 1389128405), 6);
                if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    F0 f0 = new F0(2, j);
                    z = true;
                    C6009mK0.i(c6009mK0, null, new JN(f0, true, 1457109868), 3);
                } else {
                    z = true;
                }
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj5;
                if (AbstractC8011tn2.o((String) interfaceC6123mk3.getValue()) ^ z) {
                    C6009mK0.i(c6009mK0, null, new JN(new C3698dh(interfaceC6123mk3, i), z, -1126579061), 3);
                }
                break;
            default:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                float fD = C2088Ub2.d(interfaceC2990b31.d()) / 10.0f;
                C7739sm2 c7739sm2 = (C7739sm2) obj5;
                boolean z2 = (((C1935Sp1) interfaceC6123mk2.getValue()) == null && (c7739sm2 == null || j == ((C8590vy1) interfaceC6123mk1).h())) ? false : true;
                C4499gg2 c4499gg2 = (C4499gg2) obj4;
                ZB0 zb0O = AbstractC9316yf3.o(0, c4499gg2.a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                YB0 it = zb0O.iterator();
                while (true) {
                    boolean z3 = it.Q;
                    List list = c4499gg2.b;
                    if (!z3) {
                        int i2 = 0;
                        while (i2 < c4499gg2.a) {
                            float f = 0.3f;
                            if (z2 && c7739sm2 != null && i2 == c7739sm2.a) {
                                C1935Sp1 c1935Sp1 = (C1935Sp1) interfaceC6123mk2.getValue();
                                if (c1935Sp1 != null) {
                                    interfaceC2990b30 = interfaceC2990b31;
                                    jA = c1935Sp1.a;
                                } else {
                                    interfaceC2990b30 = interfaceC2990b31;
                                    C1892Se2 c1892Se2 = C1892Se2.c;
                                    C5911ly1 c5911ly1G = AbstractC8746wY2.g(c7739sm2.c);
                                    jA = c5911ly1G == null ? R73.a((i2 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G.P).intValue()) + 0.5f);
                                }
                                fH = ((C8054ty1) obj3).h() * 0.3f;
                                jI = jA;
                            } else {
                                interfaceC2990b30 = interfaceC2990b31;
                                int iIntValue = ((Number) list.get(i2)).intValue();
                                List list2 = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
                                if (list2 == null) {
                                    list2 = Q50.O;
                                }
                                long j2 = (iIntValue == 0 || list2.size() < 2) ? 0L : ((C1935Sp1) ((List) AbstractC3156bf2.a.get(list2.size() - 2)).get(list2.indexOf(Integer.valueOf(i2)))).a;
                                C1892Se2 c1892Se3 = C1892Se2.c;
                                C5911ly1 c5911ly1G2 = AbstractC8746wY2.g(iIntValue);
                                jI = C1935Sp1.i(c5911ly1G2 == null ? R73.a((i2 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G2.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G2.P).intValue()) + 0.5f), j2);
                                fH = 0.0f;
                            }
                            float fFloatValue = (z2 || c4499gg2.b() || i2 != c4499gg2.c) ? 1.0f : ((Number) ((InterfaceC2232Vl2) obj2).getValue()).floatValue();
                            long jA2 = R73.a(C1935Sp1.e(jI) * fD, (C1935Sp1.f(jI) - fH) * fD);
                            float f2 = 0.27f * fD * fFloatValue;
                            boolean z4 = fH > 0.01f;
                            int i3 = i2 % 4;
                            C4499gg2 c4499gg3 = c4499gg2;
                            boolean z5 = z2;
                            long j3 = ((C8427vM) AbstractC8779wf2.a.get(i3)).a;
                            long j4 = ((C8427vM) AbstractC8779wf2.b.get(i3)).a;
                            long jB = Qh3.b(1426063360);
                            float f3 = (z4 ? 0.8f : 1.0f) * f2;
                            LinkedHashMap linkedHashMap2 = linkedHashMap;
                            float f4 = f2 * 0.15f;
                            if (z4) {
                                f = 0.9f;
                            }
                            C7739sm2 c7739sm3 = c7739sm2;
                            InterfaceC2990b30 interfaceC2990b32 = interfaceC2990b30;
                            interfaceC2990b32.G(jB, f3, (120 & 4) != 0 ? interfaceC2990b32.b0() : C1935Sp1.i(jA2, R73.a(f4, f2 * f)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                            long j5 = C8427vM.d;
                            InterfaceC2990b30 interfaceC2990b33 = interfaceC2990b30;
                            interfaceC2990b33.G(j5, f2 * 1.08f, (120 & 4) != 0 ? interfaceC2990b33.b0() : jA2, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                            List listI = AbstractC6820pM.i(new C8427vM(C8427vM.b(1.0f, j3)), new C8427vM(j4));
                            float f5 = 0.35f * f2;
                            InterfaceC2990b30.W(interfaceC2990b30, C0675Gm0.Q(listI, C1935Sp1.h(jA2, R73.a(f5, f5)), 1.6f * f2, 8), f2, jA2, 120);
                            InterfaceC2990b30 interfaceC2990b34 = interfaceC2990b30;
                            interfaceC2990b34.G(C8427vM.b(0.55f, j5), f2 * 0.28f, (120 & 4) != 0 ? interfaceC2990b34.b0() : C1935Sp1.h(jA2, R73.a(f5, f5)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                            i2++;
                            ug2 = ug2;
                            interfaceC2990b31 = interfaceC2990b30;
                            z2 = z5;
                            c4499gg2 = c4499gg3;
                            linkedHashMap = linkedHashMap2;
                            c7739sm2 = c7739sm3;
                            list = list;
                        }
                    } else {
                        Object next = it.next();
                        Integer numValueOf = Integer.valueOf(((Number) list.get(((Number) next).intValue())).intValue());
                        Object arrayList = linkedHashMap.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(numValueOf, arrayList);
                        }
                        ((List) arrayList).add(next);
                    }
                    break;
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7611sJ(C7739sm2 c7739sm2, long j, C4499gg2 c4499gg2, InterfaceC6123mk1 interfaceC6123mk1, C8590vy1 c8590vy1, C8054ty1 c8054ty1, C9184yA0 c9184yA0) {
        super(1);
        this.S = c7739sm2;
        this.Q = j;
        this.T = c4499gg2;
        this.R = interfaceC6123mk1;
        this.U = c8590vy1;
        this.V = c8054ty1;
        this.W = c9184yA0;
    }
}
