package defpackage;

/* JADX INFO: renamed from: uY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8207uY extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8475vY Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8207uY(C8475vY c8475vY, int i) {
        super(0);
        this.P = i;
        this.Q = c8475vY;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        OV1 ov1;
        int i = 0;
        C8475vY c8475vY = this.Q;
        switch (this.P) {
            case 0:
                YV1 yv1 = (YV1) AbstractC3974ei3.a(c8475vY, AbstractC3649dW1.b);
                return (yv1 == null || (ov1 = yv1.b) == null) ? AbstractC6136mn2.a : ov1;
            default:
                if (((YV1) AbstractC3974ei3.a(c8475vY, AbstractC3649dW1.b)) == null) {
                    AbstractC4452gW1 abstractC4452gW1 = c8475vY.h0;
                    if (abstractC4452gW1 != null) {
                        c8475vY.R0(abstractC4452gW1);
                    }
                } else if (c8475vY.h0 == null) {
                    C7939tY c7939tY = new C7939tY(c8475vY, 0);
                    C8207uY c8207uY = new C8207uY(c8475vY, i);
                    RF2 rf2 = AbstractC3916eW1.a;
                    boolean z = AbstractC5522kW1.a;
                    C1703Qj1 c1703Qj1 = c8475vY.d0;
                    boolean z2 = c8475vY.e0;
                    float f = c8475vY.f0;
                    AbstractC4452gW1 c3076bN = z ? new C3076bN(c1703Qj1, z2, f, c7939tY, c8207uY) : new C5278jc(c1703Qj1, z2, f, c7939tY, c8207uY);
                    c8475vY.Q0(c3076bN);
                    c8475vY.h0 = c3076bN;
                }
                return UG2.a;
        }
    }
}
