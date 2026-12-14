package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DV2 implements InterfaceC5485kN0 {
    public final /* synthetic */ WU O;
    public final /* synthetic */ C0322Dc P;
    public final /* synthetic */ HO1 Q;
    public final /* synthetic */ C5766lQ1 R;
    public final /* synthetic */ View S;

    public DV2(C3639dU c3639dU, C0322Dc c0322Dc, HO1 ho1, C5766lQ1 c5766lQ1, View view) {
        this.O = c3639dU;
        this.P = c0322Dc;
        this.Q = ho1;
        this.R = c5766lQ1;
        this.S = view;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        boolean z;
        int i = AV2.a[enumC3077bN0.ordinal()];
        InterfaceC2077Tz interfaceC2077TzU = null;
        if (i == 1) {
            AbstractC5030if3.f(this.O, null, 4, new CV2(this.R, this.Q, interfaceC6289nN0, this, this.S, null), 1);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.Q.t();
                return;
            } else {
                HO1 ho1 = this.Q;
                synchronized (ho1.b) {
                    ho1.q = true;
                }
                return;
            }
        }
        C0322Dc c0322Dc = this.P;
        if (c0322Dc != null) {
            C2881ae0 c2881ae0 = (C2881ae0) c0322Dc.Q;
            synchronized (c2881ae0.b) {
                try {
                    synchronized (c2881ae0.b) {
                        z = c2881ae0.a;
                    }
                    if (!z) {
                        List list = (List) c2881ae0.c;
                        c2881ae0.c = (List) c2881ae0.d;
                        c2881ae0.d = list;
                        c2881ae0.a = true;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((InterfaceC4174fU) list.get(i2)).l(UG2.a);
                        }
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        HO1 ho2 = this.Q;
        synchronized (ho2.b) {
            if (ho2.q) {
                ho2.q = false;
                interfaceC2077TzU = ho2.u();
            }
        }
        if (interfaceC2077TzU != null) {
            interfaceC2077TzU.l(UG2.a);
        }
    }
}
