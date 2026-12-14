package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RI0 implements InterfaceC2877ad1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ InterfaceC0139Bi0 d = null;
    public final /* synthetic */ SI0 e;
    public final /* synthetic */ XI0 f;
    public final /* synthetic */ InterfaceC0139Bi0 g;

    public RI0(int i, int i2, Map map, SI0 si0, XI0 xi0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.e = si0;
        this.f = xi0;
        this.g = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final Map c() {
        return this.c;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final void d() {
        HR0 hr0;
        boolean zU = this.e.u();
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.g;
        XI0 xi0 = this.f;
        if (!zU || (hr0 = ((IA0) xi0.O.k0.c).A0) == null) {
            interfaceC0139Bi0.k(((IA0) xi0.O.k0.c).W);
        } else {
            interfaceC0139Bi0.k(hr0.W);
        }
    }

    @Override // defpackage.InterfaceC2877ad1
    public final InterfaceC0139Bi0 e() {
        return this.d;
    }
}
