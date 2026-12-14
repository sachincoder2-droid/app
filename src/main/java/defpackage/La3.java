package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class La3 implements InterfaceC8554vp1 {
    public static final La3 a = new La3();
    public static final C8494vc0 b = new C8494vc0("maxMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(1))));
    public static final C8494vc0 c = new C8494vc0("minMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(2))));
    public static final C8494vc0 d = new C8494vc0("avgMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(3))));
    public static final C8494vc0 e = new C8494vc0("firstQuartileMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(4))));
    public static final C8494vc0 f = new C8494vc0("medianMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(5))));
    public static final C8494vc0 g = new C8494vc0("thirdQuartileMs", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(6))));

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        C8512vf3 c8512vf3 = (C8512vf3) obj;
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        interfaceC8822wp1.a(b, c8512vf3.a);
        interfaceC8822wp1.a(c, c8512vf3.b);
        interfaceC8822wp1.a(d, c8512vf3.c);
        interfaceC8822wp1.a(e, c8512vf3.d);
        interfaceC8822wp1.a(f, c8512vf3.e);
        interfaceC8822wp1.a(g, c8512vf3.f);
    }
}
