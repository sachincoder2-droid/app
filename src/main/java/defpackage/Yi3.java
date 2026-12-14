package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Yi3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Yi3> CREATOR = new Jb3(8);
    public final int O;
    public final String P;
    public final String Q;
    public final byte[] R;
    public final Point[] S;
    public final int T;
    public final Qi3 U;
    public final Ti3 V;
    public final Ui3 W;
    public final Xi3 X;
    public final Vi3 Y;
    public final Ri3 Z;
    public final Ni3 a0;
    public final Oi3 b0;
    public final Pi3 c0;

    public Yi3(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, Qi3 qi3, Ti3 ti3, Ui3 ui3, Xi3 xi3, Vi3 vi3, Ri3 ri3, Ni3 ni3, Oi3 oi3, Pi3 pi3) {
        this.O = i;
        this.P = str;
        this.Q = str2;
        this.R = bArr;
        this.S = pointArr;
        this.T = i2;
        this.U = qi3;
        this.V = ti3;
        this.W = ui3;
        this.X = xi3;
        this.Y = vi3;
        this.Z = ri3;
        this.a0 = ni3;
        this.b0 = oi3;
        this.c0 = pi3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.c(parcel, 4, this.R);
        AbstractC3167bh3.g(parcel, 5, this.S, i);
        AbstractC3167bh3.m(parcel, 6, 4);
        parcel.writeInt(this.T);
        AbstractC3167bh3.d(parcel, 7, this.U, i);
        AbstractC3167bh3.d(parcel, 8, this.V, i);
        AbstractC3167bh3.d(parcel, 9, this.W, i);
        AbstractC3167bh3.d(parcel, 10, this.X, i);
        AbstractC3167bh3.d(parcel, 11, this.Y, i);
        AbstractC3167bh3.d(parcel, 12, this.Z, i);
        AbstractC3167bh3.d(parcel, 13, this.a0, i);
        AbstractC3167bh3.d(parcel, 14, this.b0, i);
        AbstractC3167bh3.d(parcel, 15, this.c0, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
