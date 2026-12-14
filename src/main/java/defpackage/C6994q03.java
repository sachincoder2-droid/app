package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: q03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6994q03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C6994q03> CREATOR = new GZ2(17);
    public final int O;
    public final String P;
    public final String Q;
    public final String R;

    public C6994q03(int i, String str, String str2, String str3) {
        this.O = i;
        this.P = str;
        this.Q = str2;
        this.R = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.k(parcel, i2);
    }
}
