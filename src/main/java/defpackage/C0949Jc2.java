package defpackage;

/* JADX INFO: renamed from: Jc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0949Jc2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1572Pc2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0949Jc2(C1572Pc2 c1572Pc2, int i) {
        super(1);
        this.P = i;
        this.Q = c1572Pc2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        switch (this.P) {
            case 0:
                this.Q.X.i((int) (((C3568dC0) obj).a >> 32));
                return UG2.a;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                C1572Pc2 c1572Pc2 = this.Q;
                C7875tI c7875tI = c1572Pc2.Q;
                float fH = AbstractC9316yf3.h(fFloatValue, c7875tI.a, c7875tI.b);
                boolean z = true;
                int i2 = c1572Pc2.O;
                if (i2 > 0 && (i = i2 + 1) >= 0) {
                    float fAbs = fH;
                    float f = fAbs;
                    int i3 = 0;
                    while (true) {
                        float fJ = ZF2.j(c7875tI.a, c7875tI.b, i3 / i);
                        float f2 = fJ - fH;
                        if (Math.abs(f2) <= fAbs) {
                            fAbs = Math.abs(f2);
                            f = fJ;
                        }
                        if (i3 != i) {
                            i3++;
                        } else {
                            fH = f;
                        }
                    }
                }
                C8054ty1 c8054ty1 = c1572Pc2.R;
                if (fH == c8054ty1.h()) {
                    z = false;
                } else {
                    if (fH != c8054ty1.h()) {
                        InterfaceC0139Bi0 interfaceC0139Bi0 = c1572Pc2.S;
                        if (interfaceC0139Bi0 != null) {
                            interfaceC0139Bi0.k(Float.valueOf(fH));
                        } else {
                            c1572Pc2.d(fH);
                        }
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = c1572Pc2.P;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                }
                return Boolean.valueOf(z);
            default:
                long j = ((C1935Sp1) obj).a;
                C1572Pc2 c1572Pc3 = this.Q;
                c1572Pc3.b(0.0f);
                c1572Pc3.Z.a();
                return UG2.a;
        }
    }
}
