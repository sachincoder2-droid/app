package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: u03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8065u03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C8065u03> CREATOR = new GZ2(22);
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;
    public final String U;

    public C8065u03(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = str4;
        this.S = str5;
        this.T = str6;
        this.U = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 1, this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.e(parcel, 5, this.S);
        AbstractC3167bh3.e(parcel, 6, this.T);
        AbstractC3167bh3.e(parcel, 7, this.U);
        AbstractC3167bh3.k(parcel, i2);
    }
}
