package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: yh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9326yh3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C9326yh3> CREATOR = new Jb3(3);
    public int O;
    public String P;
    public String Q;
    public int R;
    public Point[] S;
    public Ed3 T;
    public C7440rf3 U;
    public Pf3 V;
    public Wg3 W;
    public C7178qg3 X;
    public C4758he3 Y;
    public Ia3 Z;
    public Kb3 a0;
    public Mc3 b0;
    public byte[] c0;
    public boolean d0;
    public double e0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.e(parcel, 4, this.Q);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.R);
        AbstractC3167bh3.g(parcel, 6, this.S, i);
        AbstractC3167bh3.d(parcel, 7, this.T, i);
        AbstractC3167bh3.d(parcel, 8, this.U, i);
        AbstractC3167bh3.d(parcel, 9, this.V, i);
        AbstractC3167bh3.d(parcel, 10, this.W, i);
        AbstractC3167bh3.d(parcel, 11, this.X, i);
        AbstractC3167bh3.d(parcel, 12, this.Y, i);
        AbstractC3167bh3.d(parcel, 13, this.Z, i);
        AbstractC3167bh3.d(parcel, 14, this.a0, i);
        AbstractC3167bh3.d(parcel, 15, this.b0, i);
        AbstractC3167bh3.c(parcel, 16, this.c0);
        AbstractC3167bh3.m(parcel, 17, 4);
        parcel.writeInt(this.d0 ? 1 : 0);
        AbstractC3167bh3.m(parcel, 18, 8);
        parcel.writeDouble(this.e0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
