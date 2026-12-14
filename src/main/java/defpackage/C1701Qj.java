package defpackage;

/* JADX INFO: renamed from: Qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1701Qj implements InterfaceC8554vp1 {
    public static final C1701Qj a = new C1701Qj();
    public static final C8494vc0 b = C8494vc0.c("networkType");
    public static final C8494vc0 c = C8494vc0.c("mobileSubtype");

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
        C3185bm c3185bm = (C3185bm) ((AbstractC4797hn1) obj);
        interfaceC8822wp1.a(b, c3185bm.a);
        interfaceC8822wp1.a(c, c3185bm.b);
    }
}
