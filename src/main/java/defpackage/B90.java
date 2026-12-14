package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class B90 implements InterfaceC7258r00 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C7843tA b;
    public final /* synthetic */ C6232n90 c;

    public B90(boolean z, C7843tA c7843tA, C6232n90 c6232n90) {
        this.a = z;
        this.b = c7843tA;
        this.c = c6232n90;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        C2544Yl2 c2544Yl2 = AbstractC6500o90.a;
        AbstractC6500o90.b = false;
        if (!this.a || ((CA) this.b.h.getValue()).f == EnumC2063Tv1.O) {
            return;
        }
        C2544Yl2 c2544Yl3 = AbstractC6500o90.c;
        EnumC5964m90 enumC5964m90 = EnumC5964m90.R;
        C6232n90 c6232n90 = this.c;
        C5696l90 c5696l90 = new C5696l90(enumC5964m90, c6232n90.b, c6232n90.c, SystemClock.elapsedRealtime());
        c2544Yl3.getClass();
        c2544Yl3.j(null, c5696l90);
    }
}
