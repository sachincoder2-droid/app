package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: j03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5118j03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5118j03> CREATOR = new GZ2(15);
    public final C8065u03 O;
    public final String P;
    public final String Q;
    public final C8601w03[] R;
    public final C6994q03[] S;
    public final String[] T;
    public final C2978b03[] U;

    public C5118j03(C8065u03 c8065u03, String str, String str2, C8601w03[] c8601w03Arr, C6994q03[] c6994q03Arr, String[] strArr, C2978b03[] c2978b03Arr) {
        this.O = c8065u03;
        this.P = str;
        this.Q = str2;
        this.R = c8601w03Arr;
        this.S = c6994q03Arr;
        this.T = strArr;
        this.U = c2978b03Arr;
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
