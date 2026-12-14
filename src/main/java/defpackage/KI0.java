package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class KI0 {
    public static final HY a = Y03.a();

    public static final InterfaceC1443Nw1 a(HI0 hi0) {
        InterfaceC1443Nw1 interfaceC1443Nw1 = hi0.W;
        if (interfaceC1443Nw1 != null) {
            return interfaceC1443Nw1;
        }
        Cf3.e("LayoutNode should be attached to an owner");
        throw null;
    }
}
