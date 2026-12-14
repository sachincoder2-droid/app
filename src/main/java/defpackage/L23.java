package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class L23 extends CY2 {
    public a b;
    public final int c;

    public L23(a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.b = aVar;
        this.c = i;
    }

    @Override // defpackage.CY2
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) M13.a(parcel, Bundle.CREATOR);
            M13.b(parcel);
            Je3.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.b;
            aVar.getClass();
            B43 b43 = new B43(aVar, i2, strongBinder, bundle);
            L03 l03 = aVar.e;
            l03.sendMessage(l03.obtainMessage(1, this.c, -1, b43));
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            M13.b(parcel);
            new Exception();
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            Ha3 ha3 = (Ha3) M13.a(parcel, Ha3.CREATOR);
            M13.b(parcel);
            a aVar2 = this.b;
            Je3.i(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Je3.h(ha3);
            aVar2.u = ha3;
            if (aVar2 instanceof C5803lZ2) {
                C2824aR c2824aR = ha3.R;
                LW1 lw1B = LW1.B();
                MW1 mw1 = c2824aR == null ? null : c2824aR.O;
                synchronized (lw1B) {
                    try {
                        if (mw1 == null) {
                            mw1 = LW1.R;
                        } else {
                            MW1 mw2 = (MW1) lw1B.P;
                            if (mw2 == null || mw2.O < mw1.O) {
                            }
                        }
                        lw1B.P = mw1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = ha3.O;
            Je3.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.b;
            aVar3.getClass();
            B43 b44 = new B43(aVar3, i3, strongBinder2, bundle2);
            L03 l04 = aVar3.e;
            l04.sendMessage(l04.obtainMessage(1, this.c, -1, b44));
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
