package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: renamed from: ln1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5867ln1 extends AbstractC4434gS {
    public final ConnectivityManager f;
    public final C8747wZ g;

    public C5867ln1(Context context, C6595oW2 c6595oW2) {
        super(context, c6595oW2);
        this.f = (ConnectivityManager) this.b.getSystemService("connectivity");
        this.g = new C8747wZ(this, 2);
    }

    @Override // defpackage.AbstractC4434gS
    public final Object a() {
        return AbstractC6135mn1.a(this.f);
    }

    @Override // defpackage.AbstractC4434gS
    public final void c() {
        try {
            Ki3 ki3W = Ki3.w();
            int i = AbstractC6135mn1.a;
            ki3W.getClass();
            AbstractC3993en1.a(this.f, this.g);
        } catch (IllegalArgumentException unused) {
            Ki3 ki3W2 = Ki3.w();
            int i2 = AbstractC6135mn1.a;
            ki3W2.getClass();
        } catch (SecurityException unused2) {
            Ki3 ki3W3 = Ki3.w();
            int i3 = AbstractC6135mn1.a;
            ki3W3.getClass();
        }
    }

    @Override // defpackage.AbstractC4434gS
    public final void d() {
        try {
            Ki3 ki3W = Ki3.w();
            int i = AbstractC6135mn1.a;
            ki3W.getClass();
            AbstractC3458cn1.c(this.f, this.g);
        } catch (IllegalArgumentException unused) {
            Ki3 ki3W2 = Ki3.w();
            int i2 = AbstractC6135mn1.a;
            ki3W2.getClass();
        } catch (SecurityException unused2) {
            Ki3 ki3W3 = Ki3.w();
            int i3 = AbstractC6135mn1.a;
            ki3W3.getClass();
        }
    }
}
