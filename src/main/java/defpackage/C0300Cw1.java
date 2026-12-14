package defpackage;

import java.io.File;

/* JADX INFO: renamed from: Cw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300Cw1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0508Ew1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0300Cw1(C0508Ew1 c0508Ew1, int i) {
        super(0);
        this.P = i;
        this.Q = c0508Ew1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        C0508Ew1 c0508Ew1 = this.Q;
        switch (this.P) {
            case 0:
                C5732lI c5732lI = c0508Ew1.f;
                c5732lI.j = false;
                c5732lI.k = false;
                c5732lI.o = true;
                break;
            default:
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("AVATAR overlay videoFailed -> orb char=" + c0508Ew1.b.a);
                c0508Ew1.b();
                break;
        }
        return ug2;
    }
}
