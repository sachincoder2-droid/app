package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class AY2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<AY2> CREATOR = new F2(13);
    public final int O;
    public final int P;
    public final Intent Q;

    public AY2(int i, int i2, Intent intent) {
        this.O = i;
        this.P = i2;
        this.Q = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.d(parcel, 3, this.Q, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
