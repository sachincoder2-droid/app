package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Zb3 implements InterfaceC8554vp1 {
    public static final Zb3 a = new Zb3();
    public static final C8494vc0 b = new C8494vc0("inferenceCommonLogEvent", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(1))));
    public static final C8494vc0 c = new C8494vc0("options", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(2))));
    public static final C8494vc0 d = new C8494vc0("detectedBarcodeFormats", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(3))));
    public static final C8494vc0 e = new C8494vc0("detectedBarcodeValueTypes", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(4))));
    public static final C8494vc0 f = new C8494vc0("imageInfo", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(5))));

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        C4768hg3 c4768hg3 = (C4768hg3) obj;
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        interfaceC8822wp1.a(b, c4768hg3.a);
        interfaceC8822wp1.a(c, c4768hg3.b);
        interfaceC8822wp1.a(d, c4768hg3.c);
        interfaceC8822wp1.a(e, c4768hg3.d);
        interfaceC8822wp1.a(f, c4768hg3.e);
    }
}
