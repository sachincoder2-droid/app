package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: aR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2824aR extends AbstractC8329v0 {
    public static final Parcelable.Creator<C2824aR> CREATOR = new Jb3(1);
    public final MW1 O;
    public final boolean P;
    public final boolean Q;
    public final int[] R;
    public final int S;
    public final int[] T;

    public C2824aR(MW1 mw1, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.O = mw1;
        this.P = z;
        this.Q = z2;
        this.R = iArr;
        this.S = i;
        this.T = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        int[] iArr = this.R;
        if (iArr != null) {
            int i3 = AbstractC3167bh3.i(parcel, 4);
            parcel.writeIntArray(iArr);
            AbstractC3167bh3.k(parcel, i3);
        }
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.S);
        int[] iArr2 = this.T;
        if (iArr2 != null) {
            int i4 = AbstractC3167bh3.i(parcel, 6);
            parcel.writeIntArray(iArr2);
            AbstractC3167bh3.k(parcel, i4);
        }
        AbstractC3167bh3.k(parcel, i2);
    }
}
