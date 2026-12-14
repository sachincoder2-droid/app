package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Zo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2658Zo0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 3;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2658Zo0(float f, long j, C6343na2 c6343na2) {
        super(1);
        this.Q = f;
        this.R = j;
        this.S = c6343na2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C1826Ro0 c1826Ro0;
        switch (this.P) {
            case 0:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fC = C2088Ub2.c(interfaceC2990b30.d()) / 2.0f;
                float fH = AbstractC9316yf3.h(((Number) ((InterfaceC2232Vl2) this.S).getValue()).floatValue(), 0.0f, 1.0f);
                if (fH >= 0.7f) {
                    c1826Ro0 = new C1826Ro0(1.0f, 0.0f);
                } else {
                    float fC2 = AbstractC9028xb3.c(0.0f, 0.0f, 0.58f, 1.0f, fH / 0.7f);
                    c1826Ro0 = new C1826Ro0(fC2, (1.0f - fC2) * 0.7f);
                }
                float f = c1826Ro0.b;
                if (f > 0.0f) {
                    interfaceC2990b30.G(C8427vM.b(f, this.R), (interfaceC2990b30.C(this.Q) * c1826Ro0.a) + fC, (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                }
                interfaceC2990b30.G(this.R, fC, (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return UG2.a;
            case 1:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                AbstractC2959aw1 abstractC2959aw1 = (AbstractC2959aw1) this.S;
                long j = this.R;
                LW1 lw1 = (LW1) interfaceC2990b31.H().P;
                float f2 = this.Q;
                lw1.M(0.0f, f2);
                try {
                    AbstractC3934ea3.b(interfaceC2990b31, abstractC2959aw1, j);
                    return UG2.a;
                } finally {
                    ((LW1) interfaceC2990b31.H().P).M(-0.0f, -f2);
                }
            case 2:
                C2369Wu c2369Wu = (C2369Wu) obj;
                return c2369Wu.b(new C2265Vu(0, new C2658Zo0(c2369Wu.a() * this.Q, ((E92) this.S).n(c2369Wu.O.d(), c2369Wu.O.getLayoutDirection(), c2369Wu), this.R)));
            default:
                L20 l20 = (L20) obj;
                EnumC6611oa2 enumC6611oa2 = EnumC6611oa2.O;
                float f3 = this.Q;
                l20.a.put(enumC6611oa2, Float.valueOf(f3));
                int i = (int) (this.R & 4294967295L);
                float f4 = i;
                float f5 = f3 / 2;
                LinkedHashMap linkedHashMap = l20.a;
                if (f4 > f5 && !((C6343na2) this.S).a) {
                    linkedHashMap.put(EnumC6611oa2.Q, Float.valueOf(f3 / 2.0f));
                }
                if (i != 0) {
                    linkedHashMap.put(EnumC6611oa2.P, Float.valueOf(Math.max(0.0f, f3 - f4)));
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2658Zo0(float f, AbstractC2959aw1 abstractC2959aw1, long j) {
        super(1);
        this.Q = f;
        this.S = abstractC2959aw1;
        this.R = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2658Zo0(C9184yA0 c9184yA0, long j, float f) {
        super(1);
        this.S = c9184yA0;
        this.R = j;
        this.Q = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2658Zo0(E92 e92, float f, long j) {
        super(1);
        this.S = e92;
        this.Q = f;
        this.R = j;
    }
}
