package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class U03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<U03> CREATOR = new GZ2(11);
    public final C9410z13 O;
    public final B13 P;
    public final boolean Q;

    public U03(C9410z13 c9410z13, B13 b13, boolean z) {
        this.O = c9410z13;
        this.P = b13;
        this.Q = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.d(parcel, 2, this.P, i);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(1);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
