package defpackage;

/* JADX INFO: renamed from: El2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0465El2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5597kn Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0465El2(C5597kn c5597kn, int i) {
        super(0);
        this.P = i;
        this.Q = c5597kn;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = true;
        C5597kn c5597kn = this.Q;
        switch (this.P) {
            case 0:
                C0673Gl2 c0673Gl2 = C0673Gl2.a;
                boolean zI = C0673Gl2.i();
                if (C0673Gl2.d()) {
                    c5597kn.getClass();
                } else if (!c5597kn.a || zI) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                C0673Gl2 c0673Gl3 = C0673Gl2.a;
                boolean zI2 = C0673Gl2.i();
                if (C0673Gl2.d()) {
                    c5597kn.getClass();
                } else if (!c5597kn.a || zI2) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
