package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class KC2 extends AbstractC8596w {
    public static final Parcelable.Creator<KC2> CREATOR = new C8858wy1(3);
    public int Q;
    public boolean R;

    public KC2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.Q = parcel.readInt();
        this.R = parcel.readInt() != 0;
    }

    @Override // defpackage.AbstractC8596w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.R ? 1 : 0);
    }
}
