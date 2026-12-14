package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: cZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3394cZ2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C3394cZ2> CREATOR = new F2(18);
    public final int O;
    public final C5001iZ2 P;

    public C3394cZ2(int i, C5001iZ2 c5001iZ2) {
        this.O = i;
        this.P = c5001iZ2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.d(parcel, 2, this.P, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
