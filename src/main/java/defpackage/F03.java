package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class F03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<F03> CREATOR = new GZ2(6);
    public final int O;
    public final String P;
    public final String Q;
    public final byte[] R;
    public final Point[] S;
    public final int T;
    public final C6994q03 U;
    public final C8601w03 V;
    public final C8869x03 W;
    public final C03 X;
    public final B03 Y;
    public final C7261r03 Z;
    public final C4316g03 a0;
    public final C5118j03 b0;
    public final C5922m03 c0;

    public F03(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, C6994q03 c6994q03, C8601w03 c8601w03, C8869x03 c8869x03, C03 c03, B03 b03, C7261r03 c7261r03, C4316g03 c4316g03, C5118j03 c5118j03, C5922m03 c5922m03) {
        this.O = i;
        this.P = str;
        this.Q = str2;
        this.R = bArr;
        this.S = pointArr;
        this.T = i2;
        this.U = c6994q03;
        this.V = c8601w03;
        this.W = c8869x03;
        this.X = c03;
        this.Y = b03;
        this.Z = c7261r03;
        this.a0 = c4316g03;
        this.b0 = c5118j03;
        this.c0 = c5922m03;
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
