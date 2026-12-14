package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: m03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5922m03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5922m03> CREATOR = new GZ2(16);
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;
    public final String a0;
    public final String b0;

    public C5922m03(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = str4;
        this.S = str5;
        this.T = str6;
        this.U = str7;
        this.V = str8;
        this.W = str9;
        this.X = str10;
        this.Y = str11;
        this.Z = str12;
        this.a0 = str13;
        this.b0 = str14;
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
        AbstractC3167bh3.e(parcel, 8, this.V);
        AbstractC3167bh3.e(parcel, 9, this.W);
        AbstractC3167bh3.e(parcel, 10, this.X);
        AbstractC3167bh3.e(parcel, 11, this.Y);
        AbstractC3167bh3.e(parcel, 12, this.Z);
        AbstractC3167bh3.e(parcel, 13, this.a0);
        AbstractC3167bh3.e(parcel, 14, this.b0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
