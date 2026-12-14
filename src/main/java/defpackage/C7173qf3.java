package defpackage;

import android.os.Parcel;

/* JADX INFO: renamed from: qf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7173qf3 extends AbstractC9282yY2 {
    public final InterfaceC2270Vv0 h(BinderC9626zp1 binderC9626zp1, String str, int i) {
        Parcel parcelC = c();
        M13.c(parcelC, binderC9626zp1);
        parcelC.writeString(str);
        parcelC.writeInt(i);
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
        Parcel parcelB = b(parcelC, 8);
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return interfaceC2270Vv0H;
    }

    public final InterfaceC2270Vv0 j(BinderC9626zp1 binderC9626zp1, String str, int i) {
        Parcel parcelC = c();
        M13.c(parcelC, binderC9626zp1);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        Parcel parcelB = b(parcelC, 4);
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return interfaceC2270Vv0H;
    }

    public final InterfaceC2270Vv0 k(BinderC9626zp1 binderC9626zp1, String str, boolean z, long j) {
        Parcel parcelC = c();
        M13.c(parcelC, binderC9626zp1);
        parcelC.writeString(str);
        parcelC.writeInt(z ? 1 : 0);
        parcelC.writeLong(j);
        Parcel parcelB = b(parcelC, 7);
        InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return interfaceC2270Vv0H;
    }
}
