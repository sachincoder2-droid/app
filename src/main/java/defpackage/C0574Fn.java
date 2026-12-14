package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0574Fn extends AbstractC2773aE0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(C0574Fn.class, Object.class, "_disposer$volatile");
    public final InterfaceC2077Tz S;
    public InterfaceC8062u00 T;
    public final /* synthetic */ C0782Hn U;
    private volatile /* synthetic */ Object _disposer$volatile;

    public C0574Fn(C0782Hn c0782Hn, C2181Uz c2181Uz) {
        this.U = c0782Hn;
        this.S = c2181Uz;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        InterfaceC2077Tz interfaceC2077Tz = this.S;
        if (th != null) {
            C2659Zo1 c2659Zo1D = interfaceC2077Tz.D(th);
            if (c2659Zo1D != null) {
                interfaceC2077Tz.J(c2659Zo1D);
                C0678Gn c0678Gn = (C0678Gn) V.get(this);
                if (c0678Gn != null) {
                    c0678Gn.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0782Hn.b;
        C0782Hn c0782Hn = this.U;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0782Hn) == 0) {
            VX[] vxArr = c0782Hn.a;
            ArrayList arrayList = new ArrayList(vxArr.length);
            for (VX vx : vxArr) {
                arrayList.add(vx.m());
            }
            interfaceC2077Tz.l(arrayList);
        }
    }
}
