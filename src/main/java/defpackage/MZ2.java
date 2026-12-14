package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class MZ2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<MZ2> CREATOR = new GZ2(2);
    public int O;
    public boolean P;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MZ2)) {
            return false;
        }
        MZ2 mz2 = (MZ2) obj;
        return this.O == mz2.O && I73.c(Boolean.valueOf(this.P), Boolean.valueOf(mz2.P));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.O), Boolean.valueOf(this.P)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        int i3 = this.O;
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(i3);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
