package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class Of3 extends AbstractC9282yY2 {
    public final InterfaceC2270Vv0 h(BinderC9626zp1 binderC9626zp1, String str, int i, BinderC9626zp1 binderC9626zp2) {
        Parcel parcelC = c();
        M13.c(parcelC, binderC9626zp1);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        M13.c(parcelC, binderC9626zp2);
        Parcel parcelB = b(parcelC, 2);
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return interfaceC2270Vv0H;
    }

    public final InterfaceC2270Vv0 i(BinderC9626zp1 binderC9626zp1, String str, int i, BinderC9626zp1 binderC9626zp2) {
        Parcel parcelC = c();
        M13.c(parcelC, binderC9626zp1);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        M13.c(parcelC, binderC9626zp2);
        Parcel parcelB = b(parcelC, 3);
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return interfaceC2270Vv0H;
    }
}
