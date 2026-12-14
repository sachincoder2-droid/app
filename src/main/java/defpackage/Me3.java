package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Me3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Me3> CREATOR = new F2(27);
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 2, this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.e(parcel, 4, this.Q);
        AbstractC3167bh3.e(parcel, 5, this.R);
        AbstractC3167bh3.e(parcel, 6, this.S);
        AbstractC3167bh3.e(parcel, 7, this.T);
        AbstractC3167bh3.e(parcel, 8, this.U);
        AbstractC3167bh3.k(parcel, i2);
    }
}
