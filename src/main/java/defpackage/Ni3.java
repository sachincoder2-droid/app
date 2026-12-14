package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Ni3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Ni3> CREATOR = new Jb3(10);
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final Mi3 T;
    public final Mi3 U;

    public Ni3(String str, String str2, String str3, String str4, String str5, Mi3 mi3, Mi3 mi4) {
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = str4;
        this.S = str5;
        this.T = mi3;
        this.U = mi4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 1, this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.e(parcel, 5, this.S);
        AbstractC3167bh3.d(parcel, 6, this.T, i);
        AbstractC3167bh3.d(parcel, 7, this.U, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
