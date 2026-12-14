package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class B43 extends AbstractC6875pZ2 {
    public final IBinder g;
    public final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B43(a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // defpackage.AbstractC6875pZ2
    public final void b(VQ vq) {
        RF0 rf0 = this.h.o;
        if (rf0 != null) {
            ((InterfaceC0363Dm0) rf0.P).b(vq);
        }
        System.currentTimeMillis();
    }

    @Override // defpackage.AbstractC6875pZ2
    public final boolean c() {
        IInterface iInterfaceN;
        IBinder iBinder = this.g;
        try {
            Je3.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.h;
            if (aVar.r().equals(interfaceDescriptor) && (iInterfaceN = aVar.n(iBinder)) != null && (a.u(aVar, 2, 4, iInterfaceN) || a.u(aVar, 3, 4, iInterfaceN))) {
                aVar.s = null;
                C2659Zo1 c2659Zo1 = aVar.n;
                if (c2659Zo1 == null) {
                    return true;
                }
                ((InterfaceC0259Cm0) c2659Zo1.P).c();
                return true;
            }
        } catch (RemoteException unused) {
        }
        return false;
    }
}
