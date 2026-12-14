package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class Y63 extends AbstractC5573kh1 implements InterfaceC2033To {
    public static final C2137Uo U = new C2137Uo();
    public final boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y63(Mb3 mb3, Executor executor, Ei3 ei3) {
        super(mb3, executor);
        C2137Uo c2137Uo = U;
        boolean zC = I03.c();
        this.T = zC;
        C8890x5 c8890x5 = new C8890x5(19, false);
        c8890x5.c = I03.a(c2137Uo);
        C4768hg3 c4768hg3 = new C4768hg3(c8890x5);
        C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.c = zC ? Tf3.TYPE_THICK : Tf3.TYPE_THIN;
        c4561gv1.d = c4768hg3;
        X63.O.execute(new UC(ei3, new C0991Jn0(c4561gv1, 1), Vf3.ON_DEVICE_BARCODE_CREATE, ei3.c()));
    }

    @Override // defpackage.InterfaceC6167mv1
    public final C7958tc0[] c() {
        return this.T ? AbstractC6435nv1.a : new C7958tc0[]{AbstractC6435nv1.b};
    }

    @Override // defpackage.AbstractC5573kh1, java.io.Closeable, java.lang.AutoCloseable, defpackage.InterfaceC2033To
    public final synchronized void close() {
        super.close();
    }
}
