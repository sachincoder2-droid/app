package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class SZ2 extends AbstractC9282yY2 {
    public final C9326yh3[] h(BinderC9626zp1 binderC9626zp1, C3513d03 c3513d03) {
        Parcel parcelC = c();
        int i = N13.a;
        parcelC.writeStrongBinder(binderC9626zp1);
        parcelC.writeInt(1);
        c3513d03.writeToParcel(parcelC, 0);
        Parcel parcelF = f(parcelC, 1);
        C9326yh3[] c9326yh3Arr = (C9326yh3[]) parcelF.createTypedArray(C9326yh3.CREATOR);
        parcelF.recycle();
        return c9326yh3Arr;
    }
}
