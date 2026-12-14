package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: e03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3780e03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C3780e03> CREATOR = new GZ2(13);
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final boolean U;
    public final String V;

    public C3780e03(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = i4;
        this.S = i5;
        this.T = i6;
        this.U = z;
        this.V = str;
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
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.R);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.S);
        AbstractC3167bh3.m(parcel, 6, 4);
        parcel.writeInt(this.T);
        AbstractC3167bh3.m(parcel, 7, 4);
        parcel.writeInt(this.U ? 1 : 0);
        AbstractC3167bh3.e(parcel, 8, this.V);
        AbstractC3167bh3.k(parcel, i2);
    }
}
