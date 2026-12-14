package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: r03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7261r03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C7261r03> CREATOR = new GZ2(18);
    public final double O;
    public final double P;

    public C7261r03(double d, double d2) {
        this.O = d;
        this.P = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 8);
        parcel.writeDouble(this.O);
        AbstractC3167bh3.m(parcel, 2, 8);
        parcel.writeDouble(this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
