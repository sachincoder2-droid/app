package defpackage;

/* JADX INFO: renamed from: ek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3979ek implements InterfaceC8554vp1 {
    public static final C3979ek a = new C3979ek();
    public static final C8494vc0 b = new C8494vc0("currentCacheSizeBytes", AbstractC3708dj.o(AbstractC3708dj.n(InterfaceC9501zM1.class, new C2905aj(1))));
    public static final C8494vc0 c = new C8494vc0("maxCacheSizeBytes", AbstractC3708dj.o(AbstractC3708dj.n(InterfaceC9501zM1.class, new C2905aj(2))));

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        C0469Em2 c0469Em2 = (C0469Em2) obj;
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        interfaceC8822wp1.e(b, c0469Em2.a);
        interfaceC8822wp1.e(c, c0469Em2.b);
    }
}
