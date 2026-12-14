package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class MW1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<MW1> CREATOR = new GZ2(3);
    public final int O;
    public final boolean P;
    public final boolean Q;
    public final int R;
    public final int S;

    public MW1(int i, boolean z, boolean z2, int i2, int i3) {
        this.O = i;
        this.P = z;
        this.Q = z2;
        this.R = i2;
        this.S = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.R);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.S);
        AbstractC3167bh3.k(parcel, i2);
    }
}
