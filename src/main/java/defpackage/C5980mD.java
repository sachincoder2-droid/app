package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: mD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5980mD implements InterfaceC8401vF1 {
    public final /* synthetic */ InterfaceC8401vF1 O;
    public final /* synthetic */ InterfaceC8401vF1 P;
    public final /* synthetic */ AtomicReference Q;
    public final /* synthetic */ C6516oD R;

    public C5980mD(InterfaceC8401vF1 interfaceC8401vF1, AtomicReference atomicReference, C6516oD c6516oD) {
        this.P = interfaceC8401vF1;
        this.Q = atomicReference;
        this.R = c6516oD;
        this.O = interfaceC8401vF1;
    }

    @Override // defpackage.WU
    public final PU i() {
        return this.O.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC8401vF1
    public final void j(InterfaceC7062qF1 interfaceC7062qF1, InterfaceC4174fU interfaceC4174fU) {
        C5176jD c5176jD;
        if (interfaceC4174fU instanceof C5176jD) {
            c5176jD = (C5176jD) interfaceC4174fU;
            int i = c5176jD.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5176jD.T = i - Integer.MIN_VALUE;
            } else {
                c5176jD = new C5176jD(this, interfaceC4174fU);
            }
        } else {
            c5176jD = new C5176jD(this, interfaceC4174fU);
        }
        Object obj = c5176jD.R;
        XU xu = XU.O;
        int i2 = c5176jD.T;
        if (i2 == 0) {
            Gg3.i(obj);
            C9616zn c9616zn = C9616zn.n0;
            C5712lD c5712lD = new C5712lD(this.R, interfaceC7062qF1, this.P, null);
            c5176jD.T = 1;
            if (AbstractC8746wY2.h(new C8357v52(c9616zn, this.Q, c5712lD, null), c5176jD) == xu) {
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
        return this.O.p();
    }
}
