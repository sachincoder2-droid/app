package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: eg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3962eg1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C3962eg1> CREATOR = new F2(20);
    public final int O;
    public final int P;
    public final int Q;
    public final long R;
    public final long S;
    public final String T;
    public final String U;
    public final int V;
    public final int W;

    public C3962eg1(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = j;
        this.S = j2;
        this.T = str;
        this.U = str2;
        this.V = i4;
        this.W = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.m(parcel, 4, 8);
        parcel.writeLong(this.R);
        AbstractC3167bh3.m(parcel, 5, 8);
        parcel.writeLong(this.S);
        AbstractC3167bh3.e(parcel, 6, this.T);
        AbstractC3167bh3.e(parcel, 7, this.U);
        AbstractC3167bh3.m(parcel, 8, 4);
        parcel.writeInt(this.V);
        AbstractC3167bh3.m(parcel, 9, 4);
        parcel.writeInt(this.W);
        AbstractC3167bh3.k(parcel, i2);
    }
}
