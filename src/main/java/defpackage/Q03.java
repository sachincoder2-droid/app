package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Q03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Q03> CREATOR = new GZ2(10);
    public final int O;
    public final boolean P;

    public Q03(int i, boolean z) {
        this.O = i;
        this.P = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
