package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ji1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5310ji1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5310ji1> CREATOR = new F2(12);
    public final PendingIntent O;

    public C5310ji1(PendingIntent pendingIntent) {
        this.O = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
