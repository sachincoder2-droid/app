package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JO0 {
    public final InterfaceC0272Cp1 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ KO0 d;

    public JO0(KO0 ko0, InterfaceC0272Cp1 interfaceC0272Cp1) {
        this.d = ko0;
        this.a = interfaceC0272Cp1;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        KO0 ko0 = this.d;
        int i2 = ko0.c;
        ko0.c = i + i2;
        if (!ko0.d) {
            ko0.d = true;
            while (true) {
                try {
                    int i3 = ko0.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        ko0.e();
                    } else if (z3) {
                        ko0.f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    ko0.d = false;
                    throw th;
                }
            }
            ko0.d = false;
        }
        if (this.b) {
            ko0.b(this);
        }
    }
}
