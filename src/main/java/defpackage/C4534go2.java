package defpackage;

/* JADX INFO: renamed from: go2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4534go2 {
    public final InterfaceC5336jo2 a;
    public XI0 b;
    public final C4266fo2 c = new C4266fo2(this, 2);
    public final C4266fo2 d = new C4266fo2(this, 0);
    public final C4266fo2 e = new C4266fo2(this, 1);

    public C4534go2(InterfaceC5336jo2 interfaceC5336jo2) {
        this.a = interfaceC5336jo2;
    }

    public final XI0 a() {
        XI0 xi0 = this.b;
        if (xi0 != null) {
            return xi0;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
