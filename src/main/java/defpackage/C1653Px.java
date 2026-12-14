package defpackage;

/* JADX INFO: renamed from: Px, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1653Px extends AbstractC4839hy {
    public final /* synthetic */ int a;
    public final /* synthetic */ C3229bx b;

    public C1653Px() {
        this.a = 1;
        this.b = null;
    }

    @Override // defpackage.AbstractC4839hy
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.c(new C0195Bw0(3, "Capture request is cancelled because camera is closed", null));
                break;
            case 1:
                C3229bx c3229bx = this.b;
                if (c3229bx != null) {
                    c3229bx.c(new C0098Ay("Camera is closed"));
                }
                break;
            default:
                C3229bx c3229bx2 = this.b;
                if (c3229bx2 != null) {
                    c3229bx2.c(new C0098Ay("Camera is closed"));
                }
                break;
        }
    }

    @Override // defpackage.AbstractC4839hy
    public final void b(InterfaceC5909ly interfaceC5909ly) {
        switch (this.a) {
            case 0:
                this.b.b(null);
                break;
            case 1:
                C3229bx c3229bx = this.b;
                if (c3229bx != null) {
                    c3229bx.b(interfaceC5909ly);
                }
                break;
            default:
                C3229bx c3229bx2 = this.b;
                if (c3229bx2 != null) {
                    c3229bx2.b(null);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC4839hy
    public final void c(Ki3 ki3) {
        switch (this.a) {
            case 0:
                this.b.c(new C0195Bw0(2, "Capture request failed with reason ".concat("ERROR"), null));
                break;
            case 1:
                C3229bx c3229bx = this.b;
                if (c3229bx != null) {
                    c3229bx.c(new C0098Ay());
                }
                break;
            default:
                C3229bx c3229bx2 = this.b;
                if (c3229bx2 != null) {
                    c3229bx2.c(new C0098Ay());
                }
                break;
        }
    }

    public /* synthetic */ C1653Px(C3229bx c3229bx, int i) {
        this.a = i;
        this.b = c3229bx;
    }
}
