package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Wg3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Wg3> CREATOR = new GZ2(1);
    public String O;
    public String P;
    public int Q;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 2, this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.k(parcel, i2);
    }
}
