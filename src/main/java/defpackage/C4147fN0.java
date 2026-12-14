package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: fN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4147fN0 implements InterfaceC6021mN0 {
    public final C8890x5 O;
    public final InterfaceC6289nN0 P;

    public C4147fN0(InterfaceC6289nN0 interfaceC6289nN0, C8890x5 c8890x5) {
        this.P = interfaceC6289nN0;
        this.O = c8890x5;
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_DESTROY)
    public void onDestroy(InterfaceC6289nN0 interfaceC6289nN0) {
        C8890x5 c8890x5 = this.O;
        synchronized (c8890x5.b) {
            try {
                C4147fN0 c4147fN0V = c8890x5.v(interfaceC6289nN0);
                if (c4147fN0V == null) {
                    return;
                }
                c8890x5.I(interfaceC6289nN0);
                Iterator it = ((Set) ((HashMap) c8890x5.d).get(c4147fN0V)).iterator();
                while (it.hasNext()) {
                    ((HashMap) c8890x5.c).remove((C2229Vl) it.next());
                }
                ((HashMap) c8890x5.d).remove(c4147fN0V);
                c4147fN0V.P.f().f(c4147fN0V);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_START)
    public void onStart(InterfaceC6289nN0 interfaceC6289nN0) {
        this.O.H(interfaceC6289nN0);
    }

    @InterfaceC2675Zs1(EnumC3077bN0.ON_STOP)
    public void onStop(InterfaceC6289nN0 interfaceC6289nN0) {
        this.O.I(interfaceC6289nN0);
    }
}
