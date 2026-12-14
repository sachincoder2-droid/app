package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: z13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9410z13 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C9410z13> CREATOR = new GZ2(20);
    public final float[] O;
    public final int P;
    public final boolean Q;

    public C9410z13(float[] fArr, int i, boolean z) {
        this.O = fArr;
        this.P = i;
        this.Q = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        float[] fArr = this.O;
        if (fArr != null) {
            int i3 = AbstractC3167bh3.i(parcel, 1);
            parcel.writeFloatArray(fArr);
            AbstractC3167bh3.k(parcel, i3);
        }
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
