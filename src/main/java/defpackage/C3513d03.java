package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: d03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3513d03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C3513d03> CREATOR = new GZ2(5);
    public int O;
    public final int P;
    public final int Q;
    public final long R;
    public final int S;

    public C3513d03(int i, int i2, int i3, int i4, long j) {
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = j;
        this.S = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        int i3 = this.O;
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(i3);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.m(parcel, 5, 8);
        parcel.writeLong(this.R);
        AbstractC3167bh3.m(parcel, 6, 4);
        parcel.writeInt(this.S);
        AbstractC3167bh3.k(parcel, i2);
    }
}
