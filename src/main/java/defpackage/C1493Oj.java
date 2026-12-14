package defpackage;

/* JADX INFO: renamed from: Oj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1493Oj implements InterfaceC8554vp1 {
    public static final C1493Oj a = new C1493Oj();
    public static final C8494vc0 b = C8494vc0.c("eventTimeMs");
    public static final C8494vc0 c = C8494vc0.c("eventCode");
    public static final C8494vc0 d = C8494vc0.c("eventUptimeMs");
    public static final C8494vc0 e = C8494vc0.c("sourceExtension");
    public static final C8494vc0 f = C8494vc0.c("sourceExtensionJsonProto3");
    public static final C8494vc0 g = C8494vc0.c("timezoneOffsetSeconds");
    public static final C8494vc0 h = C8494vc0.c("networkConnectionInfo");

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        C2333Wl c2333Wl = (C2333Wl) ((AbstractC4431gR0) obj);
        interfaceC8822wp1.e(b, c2333Wl.a);
        interfaceC8822wp1.a(c, c2333Wl.b);
        interfaceC8822wp1.e(d, c2333Wl.c);
        interfaceC8822wp1.a(e, c2333Wl.d);
        interfaceC8822wp1.a(f, c2333Wl.e);
        interfaceC8822wp1.e(g, c2333Wl.f);
        interfaceC8822wp1.a(h, c2333Wl.g);
    }
}
