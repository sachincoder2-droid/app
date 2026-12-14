package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Ed3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Ed3> CREATOR = new F2(25);
    public int O;
    public String P;
    public String Q;
    public String R;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.e(parcel, 4, this.Q);
        AbstractC3167bh3.e(parcel, 5, this.R);
        AbstractC3167bh3.k(parcel, i2);
    }
}
