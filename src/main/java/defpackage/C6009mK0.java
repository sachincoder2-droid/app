package defpackage;

/* JADX INFO: renamed from: mK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6009mK0 extends AbstractC4773hh3 {
    public final C0991Jn0 a = new C0991Jn0(5, (byte) 0);

    public C6009mK0(InterfaceC0139Bi0 interfaceC0139Bi0) {
        interfaceC0139Bi0.k(this);
    }

    public static void i(C6009mK0 c6009mK0, String str, InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        c6009mK0.getClass();
        c6009mK0.a.a(1, new C5741lK0(str != null ? new C3678dd(str, 2) : null, new C3678dd(null, 3), new JN(new C4935iJ0(interfaceC0659Gi0, 1), true, -1010194746)));
    }

    public static /* synthetic */ void k(C6009mK0 c6009mK0, int i, InterfaceC0139Bi0 interfaceC0139Bi0, JN jn, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC0139Bi0 = null;
        }
        c6009mK0.j(i, interfaceC0139Bi0, C7872tH0.a0, jn);
    }

    @Override // defpackage.AbstractC4773hh3
    public final C0991Jn0 c() {
        return this.a;
    }

    public final void j(int i, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, JN jn) {
        this.a.a(i, new C5741lK0(interfaceC0139Bi0, interfaceC0139Bi1, jn));
    }
}
