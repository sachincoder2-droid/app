package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class B13 extends AbstractC8329v0 {
    public static final Parcelable.Creator<B13> CREATOR = new GZ2(21);
    public final float[] O;

    public B13(float[] fArr) {
        this.O = fArr;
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
        AbstractC3167bh3.k(parcel, i2);
    }
}
