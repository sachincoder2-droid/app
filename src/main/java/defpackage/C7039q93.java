package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: q93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7039q93 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C7039q93> CREATOR = new Jb3(4);
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public String V;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.R);
        AbstractC3167bh3.m(parcel, 6, 4);
        parcel.writeInt(this.S);
        AbstractC3167bh3.m(parcel, 7, 4);
        parcel.writeInt(this.T);
        AbstractC3167bh3.m(parcel, 8, 4);
        parcel.writeInt(this.U ? 1 : 0);
        AbstractC3167bh3.e(parcel, 9, this.V);
        AbstractC3167bh3.k(parcel, i2);
    }
}
