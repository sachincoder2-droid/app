package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class F22 {
    public final Object a;
    public final InterfaceC0659Gi0 b;
    public final InterfaceC0659Gi0 c;
    public final Object d;
    public final Object e;
    public final InterfaceC0659Gi0 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ H22 i;

    public F22(H22 h22, Object obj, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, Object obj2, AbstractC2352Wp2 abstractC2352Wp2, InterfaceC0659Gi0 interfaceC0659Gi2) {
        this.i = h22;
        this.a = obj;
        this.b = interfaceC0659Gi0;
        this.c = interfaceC0659Gi1;
        this.d = obj2;
        this.e = abstractC2352Wp2;
        this.f = interfaceC0659Gi2;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof B22) {
            ((B22) obj).h(this.h, this.i.O);
            return;
        }
        InterfaceC8062u00 interfaceC8062u00 = obj instanceof InterfaceC8062u00 ? (InterfaceC8062u00) obj : null;
        if (interfaceC8062u00 != null) {
            interfaceC8062u00.a();
        }
    }
}
