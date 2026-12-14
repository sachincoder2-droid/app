package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Ia3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Ia3> CREATOR = new Jb3(5);
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public C7039q93 T;
    public C7039q93 U;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 2, this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.e(parcel, 4, this.Q);
        AbstractC3167bh3.e(parcel, 5, this.R);
        AbstractC3167bh3.e(parcel, 6, this.S);
        AbstractC3167bh3.d(parcel, 7, this.T, i);
        AbstractC3167bh3.d(parcel, 8, this.U, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
