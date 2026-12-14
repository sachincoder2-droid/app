package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class U13 extends AbstractC8329v0 {
    public static final Parcelable.Creator<U13> CREATOR = new GZ2(28);
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final long S;

    public U13(int i, int i2, int i3, int i4, long j) {
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = i4;
        this.S = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.R);
        AbstractC3167bh3.m(parcel, 5, 8);
        parcel.writeLong(this.S);
        AbstractC3167bh3.k(parcel, i2);
    }
}
