package defpackage;

/* JADX INFO: renamed from: uA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8111uA implements InterfaceC3496cx {
    public final /* synthetic */ C9183yA O;

    public /* synthetic */ C8111uA(C9183yA c9183yA) {
        this.O = c9183yA;
    }

    public void a() {
        C9183yA c9183yA = this.O;
        synchronized (c9183yA.a) {
            try {
                if (c9183yA.l == 5) {
                    c9183yA.g(c9183yA.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        String str;
        C9183yA c9183yA = this.O;
        synchronized (c9183yA.a) {
            Re3.f("Release completer expected to be null", c9183yA.n == null);
            c9183yA.n = c3229bx;
            str = "Release[session=" + c9183yA + "]";
        }
        return str;
    }
}
