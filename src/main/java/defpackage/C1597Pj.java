package defpackage;

/* JADX INFO: renamed from: Pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1597Pj implements InterfaceC8554vp1 {
    public static final C1597Pj a = new C1597Pj();
    public static final C8494vc0 b = C8494vc0.c("requestTimeMs");
    public static final C8494vc0 c = C8494vc0.c("requestUptimeMs");
    public static final C8494vc0 d = C8494vc0.c("clientInfo");
    public static final C8494vc0 e = C8494vc0.c("logSource");
    public static final C8494vc0 f = C8494vc0.c("logSourceName");
    public static final C8494vc0 g = C8494vc0.c("logEvent");
    public static final C8494vc0 h = C8494vc0.c("qosTier");

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        C2437Xl c2437Xl = (C2437Xl) ((AbstractC5233jR0) obj);
        interfaceC8822wp1.e(b, c2437Xl.a);
        interfaceC8822wp1.e(c, c2437Xl.b);
        interfaceC8822wp1.a(d, c2437Xl.c);
        interfaceC8822wp1.a(e, c2437Xl.d);
        interfaceC8822wp1.a(f, c2437Xl.e);
        interfaceC8822wp1.a(g, c2437Xl.f);
        interfaceC8822wp1.a(h, c2437Xl.g);
    }
}
