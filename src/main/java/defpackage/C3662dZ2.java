package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: dZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3662dZ2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C3662dZ2> CREATOR = new F2(19);
    public final int O;
    public final VQ P;
    public final C5535kZ2 Q;

    public C3662dZ2(int i, VQ vq, C5535kZ2 c5535kZ2) {
        this.O = i;
        this.P = vq;
        this.Q = c5535kZ2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.d(parcel, 2, this.P, i);
        AbstractC3167bh3.d(parcel, 3, this.Q, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
