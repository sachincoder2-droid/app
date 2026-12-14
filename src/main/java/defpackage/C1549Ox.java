package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1549Ox implements InterfaceC1861Rx {
    public final /* synthetic */ C1757Qx a;

    public C1549Ox(C1757Qx c1757Qx) {
        this.a = c1757Qx;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final boolean a() {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1861Rx) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final InterfaceFutureC7364rO0 b(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1861Rx) it.next()).b(totalCaptureResult));
        }
        C4419gO0 c4419gO0B = Z03.b(arrayList);
        C8548vo c8548vo = new C8548vo(2);
        return Z03.n(c4419gO0B, new C6666om0(c8548vo, 21), AbstractC3162bg3.b());
    }

    @Override // defpackage.InterfaceC1861Rx
    public final void c() {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((InterfaceC1861Rx) it.next()).c();
        }
    }
}
