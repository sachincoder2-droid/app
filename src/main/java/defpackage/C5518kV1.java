package defpackage;

import com.getmaya.android.ring.RingActivity;

/* JADX INFO: renamed from: kV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5518kV1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ RingActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5518kV1(RingActivity ringActivity, int i) {
        super(2);
        this.P = i;
        this.Q = ringActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1B = T03.b(BV1.c, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(BV1.e, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1B3 = T03.b(BV1.g, c7639sQ);
                    AbstractC9537zV1 abstractC9537zV1 = (AbstractC9537zV1) interfaceC6123mk1B.getValue();
                    RingActivity ringActivity = this.Q;
                    A03.e(c7639sQ, new C4716hV1(ringActivity, interfaceC6123mk1B, null), abstractC9537zV1);
                    AbstractC9537zV1 abstractC9537zV2 = (AbstractC9537zV1) interfaceC6123mk1B.getValue();
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk1B2.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1B3.getValue()).booleanValue();
                    C4984iV1 c4984iV1 = new C4984iV1(ringActivity, 0);
                    C5250jV1 c5250jV1 = new C5250jV1(ringActivity, interfaceC6123mk1B, 0);
                    C5250jV1 c5250jV2 = new C5250jV1(ringActivity, interfaceC6123mk1B, 1);
                    c7639sQ.b0(-1337274763);
                    boolean zG = c7639sQ.g(interfaceC6123mk1B2);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C3480ct(interfaceC6123mk1B2, 6);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    Jg3.e(abstractC9537zV2, zBooleanValue, zBooleanValue2, c4984iV1, c5250jV1, c5250jV2, (InterfaceC0035Ai0) objQ, new C5250jV1(ringActivity, interfaceC6123mk1B3, 2), new C4984iV1(ringActivity, 1), c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(1411870092, c7639sQ2, new C5518kV1(this.Q, 0)), c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}
