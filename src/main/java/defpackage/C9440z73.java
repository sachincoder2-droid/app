package defpackage;

/* JADX INFO: renamed from: z73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9440z73 implements InterfaceC8554vp1 {
    public static final C9440z73 a = new C9440z73();
    public static final C8494vc0 b = new C8494vc0("logEventKey", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(1))));
    public static final C8494vc0 c = new C8494vc0("eventCount", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(2))));
    public static final C8494vc0 d = new C8494vc0("inferenceDurationStats", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(3))));

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        C8358v53 c8358v53 = (C8358v53) obj;
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        interfaceC8822wp1.a(b, c8358v53.a);
        interfaceC8822wp1.a(c, c8358v53.b);
        interfaceC8822wp1.a(d, c8358v53.c);
    }
}
