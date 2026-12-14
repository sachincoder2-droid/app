package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class UZ2 extends AbstractC9282yY2 implements InterfaceC2710a03 {
    public final SZ2 h(BinderC9626zp1 binderC9626zp1, MZ2 mz2) {
        SZ2 sz2;
        Parcel parcelC = c();
        int i = N13.a;
        parcelC.writeStrongBinder(binderC9626zp1);
        parcelC.writeInt(1);
        mz2.writeToParcel(parcelC, 0);
        Parcel parcelF = f(parcelC, 1);
        IBinder strongBinder = parcelF.readStrongBinder();
        if (strongBinder == null) {
            sz2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            sz2 = iInterfaceQueryLocalInterface instanceof SZ2 ? (SZ2) iInterfaceQueryLocalInterface : new SZ2(strongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 2);
        }
        parcelF.recycle();
        return sz2;
    }
}
