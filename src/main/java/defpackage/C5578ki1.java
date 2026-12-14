package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ki1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5578ki1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5578ki1> CREATOR = new F2(16);
    public final int O;
    public final boolean P;

    public C5578ki1(int i, boolean z) {
        this.O = i;
        this.P = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
