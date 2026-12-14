package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2189Vb implements InterfaceC8401vF1, WU {
    public final View O;
    public final C8382vA2 P;
    public final WU Q;
    public final AtomicReference R = new AtomicReference(null);

    public C2189Vb(View view, C8382vA2 c8382vA2, WU wu) {
        this.O = view;
        this.P = c8382vA2;
        this.Q = wu;
    }

    @Override // defpackage.WU
    public final PU i() {
        return this.Q.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC8401vF1
    public final void j(InterfaceC7062qF1 interfaceC7062qF1, InterfaceC4174fU interfaceC4174fU) {
        C1981Tb c1981Tb;
        if (interfaceC4174fU instanceof C1981Tb) {
            c1981Tb = (C1981Tb) interfaceC4174fU;
            int i = c1981Tb.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1981Tb.T = i - Integer.MIN_VALUE;
            } else {
                c1981Tb = new C1981Tb(this, interfaceC4174fU);
            }
        } else {
            c1981Tb = new C1981Tb(this, interfaceC4174fU);
        }
        Object obj = c1981Tb.R;
        XU xu = XU.O;
        int i2 = c1981Tb.T;
        if (i2 == 0) {
            Gg3.i(obj);
            AtomicReference atomicReference = this.R;
            C1 c1 = new C1(6, interfaceC7062qF1, this);
            C2085Ub c2085Ub = new C2085Ub(this, null);
            c1981Tb.T = 1;
            if (AbstractC8746wY2.h(new C8357v52(c1, atomicReference, c2085Ub, null), c1981Tb) == xu) {
                return;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }

    @Override // defpackage.InterfaceC8401vF1
    public final View p() {
        return this.O;
    }
}
