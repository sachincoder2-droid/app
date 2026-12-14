package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X6 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8359v6 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X6(C8359v6 c8359v6, int i) {
        super(1);
        this.P = i;
        this.Q = c8359v6;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.d.g(null);
                return UG2.a;
            case 1:
                this.Q.l = true;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q.m;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                return UG2.a;
            default:
                String str = (String) obj;
                C2328Wj2 c2328Wj2 = this.Q.f;
                boolean z = false;
                if (c2328Wj2.a.get() != 2) {
                    synchronized (c2328Wj2) {
                        if (c2328Wj2.a.get() != 2 && !c2328Wj2.d) {
                            InterfaceC0139Bi0 interfaceC0139Bi0 = c2328Wj2.c;
                            if (interfaceC0139Bi0 == null) {
                                c2328Wj2.b.add(str);
                                c2328Wj2.g += str.length();
                            } else {
                                c2328Wj2.f++;
                                if (!((Boolean) interfaceC0139Bi0.k(str)).booleanValue()) {
                                    c2328Wj2.d = true;
                                }
                            }
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
