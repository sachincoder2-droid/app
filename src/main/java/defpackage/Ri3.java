package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Ri3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Ri3> CREATOR = new Jb3(14);
    public final double O;
    public final double P;

    public Ri3(double d, double d2) {
        this.O = d;
        this.P = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 8);
        parcel.writeDouble(this.O);
        AbstractC3167bh3.m(parcel, 2, 8);
        parcel.writeDouble(this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
