package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class Fi3 implements Ai3 {
    public final C3061bJ0 a;
    public final C3061bJ0 b;
    public final C9599zi3 c;

    public Fi3(Context context, C9599zi3 c9599zi3) {
        this.c = c9599zi3;
        C1953Su c1953Su = C1953Su.e;
        ZE2.b(context);
        XE2 xe2C = ZE2.a().c(c1953Su);
        if (C1953Su.d.contains(new B60("json"))) {
            this.a = new C3061bJ0(new C4753hd3(xe2C, 2));
        }
        this.b = new C3061bJ0(new C4753hd3(xe2C, 3));
    }

    @Override // defpackage.Ai3
    public final void a(C0991Jn0 c0991Jn0) {
        C9599zi3 c9599zi3 = this.c;
        int i = c9599zi3.c;
        EnumC3337cL1 enumC3337cL1 = EnumC3337cL1.P;
        EnumC3337cL1 enumC3337cL2 = EnumC3337cL1.O;
        int i2 = c9599zi3.c;
        if (i != 0) {
            ((YE2) this.b.get()).a(c0991Jn0.P != 0 ? new C0982Jl(c0991Jn0.s(i2), enumC3337cL2, null) : new C0982Jl(c0991Jn0.s(i2), enumC3337cL1, null));
            return;
        }
        C3061bJ0 c3061bJ0 = this.a;
        if (c3061bJ0 != null) {
            ((YE2) c3061bJ0.get()).a(c0991Jn0.P != 0 ? new C0982Jl(c0991Jn0.s(i2), enumC3337cL2, null) : new C0982Jl(c0991Jn0.s(i2), enumC3337cL1, null));
        }
    }
}
