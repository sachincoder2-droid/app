package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Oi3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Oi3> CREATOR = new Jb3(11);
    public final Si3 O;
    public final String P;
    public final String Q;
    public final Ti3[] R;
    public final Qi3[] S;
    public final String[] T;
    public final Li3[] U;

    public Oi3(Si3 si3, String str, String str2, Ti3[] ti3Arr, Qi3[] qi3Arr, String[] strArr, Li3[] li3Arr) {
        this.O = si3;
        this.P = str;
        this.Q = str2;
        this.R = ti3Arr;
        this.S = qi3Arr;
        this.T = strArr;
        this.U = li3Arr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.g(parcel, 4, this.R, i);
        AbstractC3167bh3.g(parcel, 5, this.S, i);
        AbstractC3167bh3.f(parcel, 6, this.T);
        AbstractC3167bh3.g(parcel, 7, this.U, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
