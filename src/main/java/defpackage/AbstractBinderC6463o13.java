package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: o13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6463o13 extends O03 implements InterfaceC7266r13 {
    public static InterfaceC7266r13 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return iInterfaceQueryLocalInterface instanceof InterfaceC7266r13 ? (InterfaceC7266r13) iInterfaceQueryLocalInterface : new C6195n13(iBinder);
    }

    @Override // defpackage.O03
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcel.readStrongBinder());
        Q03 q03 = (Q03) O13.a(parcel, Q03.CREATOR);
        O13.b(parcel);
        IInterface iInterfaceNewBarcodeScanner = newBarcodeScanner(interfaceC2270Vv0H, q03);
        parcel2.writeNoException();
        if (iInterfaceNewBarcodeScanner == null) {
            parcel2.writeStrongBinder(null);
        } else {
            parcel2.writeStrongBinder(((O03) iInterfaceNewBarcodeScanner).asBinder());
        }
        return true;
    }
}
